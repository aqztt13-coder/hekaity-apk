package com.example.ai

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.util.Log
import com.example.data.AgeGroup
import com.example.data.MakerHeroOption
import com.example.data.MakerMoralOption
import com.example.data.MakerSettingOption
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryCategory
import com.example.data.StoryPage
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import java.util.UUID

private const val TAG = "StoryGeneratorService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

class StoryGeneratorService {

    private val storyResponseSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Arabic children's story title with clear vowels/tashkeel"),
            "subtitle" to Schema.string(description = "Short warm Arabic subtitle (6-10 words)"),
            "pages" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "caption" to Schema.string(description = "Short Arabic page scene title (3-5 words)"),
                        "text" to Schema.string(description = "Engaging Arabic story paragraph for children (2-3 clear sentences with light tashkeel)")
                    )
                ),
                description = "Exactly 5 sequential illustrated story pages"
            ),
            "quiz" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "question" to Schema.string(description = "Short Arabic comprehension question for children"),
                        "options" to Schema.array(
                            items = Schema.string(),
                            description = "3 short Arabic answer options with the first option being the correct answer"
                        )
                    )
                ),
                description = "2 simple comprehension quiz questions about the story"
            )
        ),
        optionalProperties = listOf("quiz")
    )

    private fun storyGenConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = storyResponseSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = storyGenConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = storyGenConfig(ThinkingLevel.MINIMAL)
        )
    }

    fun isNetworkAvailable(context: Context): Boolean {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            ?: return false
        val activeNetwork = cm.activeNetwork ?: return false
        val capabilities = cm.getNetworkCapabilities(activeNetwork) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    suspend fun generateStoryWithGemini(
        childName: String,
        childAge: Int,
        hero: MakerHeroOption,
        setting: MakerSettingOption,
        moral: MakerMoralOption
    ): Story {
        val cleanName = childName.trim().ifBlank { "بطلنا الصغير" }
        val prompt = """
            أنت مؤلف قصص أطفال عربية محترف وودود.
            اكتب قصة أطفال عربية جميلة، آمنة، وممتعة ومناسبة لعمر $childAge سنوات.
            - اسم الطفل المشارك في القصة: $cleanName
            - البطل الصديق: ${hero.title} (${hero.trait})
            - المكان: ${setting.title} (${setting.subtitle})
            - الدرس المستفاد: ${moral.title} (${moral.description})

            المتطلبات:
            1. اكتب القصة باللغة العربية الفصحى البسيطة والدافئة مع تشكيل خفيف واضح لسهولة القراءة للأطفال.
            2. اجعل اسم الطفل "$cleanName" يظهر بشكل إيجابي ومرح كصديق للبطل في القصة.
            3. قسّم القصة إلى 5 صفحات بالضبط.
            4. أضف سؤالين بسيطين للفهم (quiz) حول القصة مع 3 خيارات لكل سؤال، بحيث يكون الخيار الأول هو الإجابة الصحيحة.
        """.trimIndent()

        val jsonString = runWithFallback { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("لم يتم استلام نص القصة من الخدمة.")
        }

        val root = JSONObject(jsonString)
        val title = root.optString("title").ifBlank {
            "مُغَامَرَةُ $cleanName وَ${hero.title}"
        }
        val subtitle = root.optString("subtitle").ifBlank {
            "رحلة ساحرة في ${setting.title} حول ${moral.title}"
        }
        val pagesArray = root.getJSONArray("pages")
        val sceneSequence = scenesForSetting(setting.sceneType)
        val pages = (0 until pagesArray.length()).map { idx ->
            val obj = pagesArray.getJSONObject(idx)
            StoryPage(
                pageNumber = idx + 1,
                caption = obj.optString("caption", "الصفحة ${idx + 1}"),
                text = obj.optString("text", ""),
                sceneType = sceneSequence[idx % sceneSequence.size]
            )
        }.filter { it.text.isNotBlank() }

        if (pages.isEmpty()) {
            throw IllegalStateException("القصة المستلمة غير مكتملة.")
        }

        val quizList = mutableListOf<QuizQuestion>()
        val quizArray = root.optJSONArray("quiz")
        if (quizArray != null) {
            for (i in 0 until quizArray.length()) {
                val qObj = quizArray.optJSONObject(i) ?: continue
                val question = qObj.optString("question")
                val optsArr = qObj.optJSONArray("options") ?: continue
                val opts = (0 until optsArr.length()).map { optsArr.optString(it) }.filter { it.isNotBlank() }
                if (question.isNotBlank() && opts.size >= 2) {
                    quizList.add(QuizQuestion(question = question, options = opts, correctIndex = 0))
                }
            }
        }
        if (quizList.isEmpty()) {
            quizList.addAll(defaultQuizFor(cleanName, hero, setting, moral))
        }

        return Story(
            id = "custom_${UUID.randomUUID()}",
            title = title,
            subtitle = subtitle,
            ageGroup = ageGroupForChildAge(childAge),
            category = categoryForSetting(setting.id),
            accent = hero.accent,
            mascot = hero.mascot,
            readingMinutes = 5,
            isFeatured = false,
            isCustom = true,
            moral = moral.description,
            pages = pages,
            quiz = quizList
        )
    }

    fun buildOfflineTemplateStory(
        childName: String,
        childAge: Int,
        hero: MakerHeroOption,
        setting: MakerSettingOption,
        moral: MakerMoralOption
    ): Story {
        val name = childName.trim().ifBlank { "بطلنا الصغير" }
        val scenes = scenesForSetting(setting.sceneType)
        val title = "حِكَايَةُ $name وَ${hero.title}"
        val subtitle = "مغامرة جميلة في ${setting.title} لتعلم قيمة ${moral.title}"

        val pages = listOf(
            StoryPage(
                pageNumber = 1,
                sceneType = scenes[0],
                caption = "بِدَايَةُ الرِّحلَةِ السَّعِيدَة",
                text = "فِي صَبَاحٍ مُشرِقٍ جَمِيلٍ، انطَلَقَ $name مَعَ صَدِيقِهِ ${hero.title} فِي رِحلَةٍ مُمَيَّزَةٍ إِلَى ${setting.title}. كَانَ المَكَانُ مَلِيئًا بِالأَلوَانِ البَاهِيَةِ وَالأَصوَاتِ اللَّطِيفَةِ."
            ),
            StoryPage(
                pageNumber = 2,
                sceneType = scenes[1],
                caption = "اكتِشَافٌ عَجِيب",
                text = "بَينَمَا كَانَ $name يَستَكشِفُ أَرجَاءَ ${setting.title}، لَاحَظَ صَدِيقًا صَغِيرًا يَحتَاجُ إِلَى المُسَاعَدَةِ. نَظَرَ ${hero.title} بِابتِسَامَةٍ وَقَالَ: «هَذِهِ فُرصَتُنَا لِنُظهِرَ قِيمَةَ ${moral.title}!»."
            ),
            StoryPage(
                pageNumber = 3,
                sceneType = scenes[2],
                caption = "مَوقِفُ ${moral.title}",
                text = "بِقَلبٍ كَبِيرٍ وَحَمَاسٍ جَمِيلٍ، تَعَاوَنَ $name وَ${hero.title} مَعًا، وَطَبَّقَا دَرسَ ${moral.title} بِأَروَعِ صُورَةٍ حَتَّى حَلَّا التَّحَدِّي بِنَجَاحٍ."
            ),
            StoryPage(
                pageNumber = 4,
                sceneType = scenes[3],
                caption = "فَرحَةُ الأَصدِقَاء",
                text = "صَفَّقَ جَمِيعُ الأَصدِقَاءِ فِي ${setting.title} لِشَجَاعَةِ $name وَطِيبَتِهِ، وَأَهدَوهُ نَجمَةً ذَهَبِيَّةً لَامِعَةً تَقدِيرًا لَهُ."
            ),
            StoryPage(
                pageNumber = 5,
                sceneType = scenes[0],
                caption = "احتِفَالٌ وَدَرسٌ جَمِيل",
                text = "فِي نِهَايَةِ اليَومِ، أَضَاءَتِ النُّجُومُ سَمَاءَ ${setting.title} احتِفَالًا بِبُطُولَةِ $name وَ${hero.title}. وَعَادَ الجَمِيعُ بِفَرَحٍ بَعدَ أَن تَعَلَّمُوا أَنَّ ${moral.description}."
            )
        )

        return Story(
            id = "custom_${UUID.randomUUID()}",
            title = title,
            subtitle = subtitle,
            ageGroup = ageGroupForChildAge(childAge),
            category = categoryForSetting(setting.id),
            accent = setting.accent,
            mascot = hero.mascot,
            readingMinutes = 5,
            isFeatured = false,
            isCustom = true,
            moral = moral.description,
            pages = pages,
            quiz = defaultQuizFor(name, hero, setting, moral)
        )
    }

    private fun defaultQuizFor(
        childName: String,
        hero: MakerHeroOption,
        setting: MakerSettingOption,
        moral: MakerMoralOption
    ): List<QuizQuestion> = listOf(
        QuizQuestion(
            question = "أَينَ ذَهَبَ $childName وَ${hero.title} فِي هَذِهِ الحِكَايَةِ؟",
            options = listOf(setting.title, "مَحَطَّةِ القِطَارِ القَدِيمَة", "مَحلِّ الأَلعَاب"),
            correctIndex = 0
        ),
        QuizQuestion(
            question = "مَا القِيمَةُ الجَمِيلَةُ الَّتِي تَعَلَّمنَاهَا مِنَ القِصَّةِ؟",
            options = listOf(moral.title, "الكَسَلُ وَالتَّأَجِيل", "الِاستِعجَالُ دُونَ تَفكِير"),
            correctIndex = 0
        )
    )

    private fun scenesForSetting(primary: SceneType): List<SceneType> = when (primary) {
        SceneType.MAGIC_FOREST -> listOf(
            SceneType.FOREST_MORNING,
            SceneType.FOREST_GLOW_MUSHROOMS,
            SceneType.FOREST_CRYSTAL_CAVE,
            SceneType.FOREST_PICNIC_CELEBRATION
        )
        SceneType.SPACE_NEBULA_STARS -> listOf(
            SceneType.SPACE_LAUNCHPAD,
            SceneType.SPACE_ROCKET_FLIGHT,
            SceneType.SPACE_NEBULA_STARS,
            SceneType.SPACE_PLANET_GARDEN
        )
        SceneType.SEA_CORAL_PALACE -> listOf(
            SceneType.SEA_SUBMARINE_DIVE,
            SceneType.SEA_CORAL_PALACE,
            SceneType.SEA_PEARL_CAVE,
            SceneType.SEA_WHALE_SONG
        )
        SceneType.ISLAND_RAINBOW_PARTY -> listOf(
            SceneType.ISLAND_BOAT,
            SceneType.ISLAND_COLOR_FLOWERS,
            SceneType.ISLAND_WATERFALL,
            SceneType.ISLAND_RAINBOW_PARTY
        )
        SceneType.DESERT_CONSTELLATIONS -> listOf(
            SceneType.DESERT_TENT,
            SceneType.DESERT_COMPASS_GLOW,
            SceneType.DESERT_OBSERVATORY,
            SceneType.DESERT_CONSTELLATIONS
        )
        else -> listOf(
            SceneType.STAR_CASTLE,
            SceneType.BEDTIME_STAR_COUNTING,
            SceneType.LANTERN_FESTIVAL_GLOW,
            SceneType.BEDTIME_SWEET_DREAMS
        )
    }

    private fun ageGroupForChildAge(age: Int): AgeGroup = when {
        age <= 4 -> AgeGroup.AGE_3_4
        age <= 6 -> AgeGroup.AGE_5_6
        age <= 8 -> AgeGroup.AGE_7_8
        else -> AgeGroup.AGE_9_10
    }

    private fun categoryForSetting(settingId: String): StoryCategory = when (settingId) {
        "space" -> StoryCategory.SPACE
        "sea" -> StoryCategory.DEEP_SEA
        "forest" -> StoryCategory.MYSTERY_FOREST
        "castle" -> StoryCategory.BEDTIME
        else -> StoryCategory.HEROES_VALUES
    }
}
