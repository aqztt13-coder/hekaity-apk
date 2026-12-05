package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

class HekayatiRepository(private val db: AppDatabase) {

    private val profileDao = db.childProfileDao()
    private val stateDao = db.storyStateDao()
    private val customStoryDao = db.customStoryDao()

    val customStoriesFlow: Flow<List<Story>> =
        customStoryDao.observeAllCustomStories().map { entities ->
            entities.map { it.toDomain() }
        }

    val allStoriesFlow: Flow<List<Story>> = customStoriesFlow.map { custom ->
        custom + PreloadedStories.all
    }

    val storyStatesFlow: Flow<Map<String, StoryStateEntity>> =
        stateDao.observeAllStates().map { list -> list.associateBy { it.storyId } }

    val childProfileFlow: Flow<ChildProfile> = combine(
        profileDao.observeProfile(),
        stateDao.observeAllStates()
    ) { profileEntity, states ->
        val entity = profileEntity ?: ChildProfileEntity()
        val completedStories = states.count { it.isCompleted }
        ChildProfile(
            name = entity.childName,
            age = entity.childAge,
            storiesCompleted = completedStories,
            totalMinutes = entity.totalMinutes,
            starsEarned = entity.totalStars,
            streakDays = entity.streakDays,
            soundEffectsEnabled = entity.soundEffectsEnabled,
            bedtimeModeEnabled = entity.bedtimeModeEnabled,
            quizzesPassedCount = entity.quizzesPassedCount
        )
    }

    suspend fun ensureDefaultProfile() {
        if (profileDao.getProfileOnce() == null) {
            profileDao.upsertProfile(ChildProfileEntity())
        }
    }

    suspend fun updateChildProfile(name: String, age: Int) {
        val current = profileDao.getProfileOnce() ?: ChildProfileEntity()
        profileDao.upsertProfile(
            current.copy(
                childName = name.trim().ifBlank { "سارة" },
                childAge = age.coerceIn(2, 12)
            )
        )
    }

    suspend fun toggleSoundEffects() {
        val current = profileDao.getProfileOnce() ?: ChildProfileEntity()
        profileDao.upsertProfile(current.copy(soundEffectsEnabled = !current.soundEffectsEnabled))
    }

    suspend fun toggleBedtimeMode() {
        val current = profileDao.getProfileOnce() ?: ChildProfileEntity()
        profileDao.upsertProfile(current.copy(bedtimeModeEnabled = !current.bedtimeModeEnabled))
    }

    suspend fun toggleBookmark(storyId: String) {
        val current = stateDao.getStateOnce(storyId) ?: StoryStateEntity(storyId = storyId)
        stateDao.upsertState(current.copy(isBookmarked = !current.isBookmarked))
    }

    suspend fun markStoryCompleted(story: Story) {
        val now = System.currentTimeMillis()
        val currentState = stateDao.getStateOnce(story.id) ?: StoryStateEntity(storyId = story.id)
        val firstCompletion = !currentState.isCompleted
        stateDao.upsertState(
            currentState.copy(
                isCompleted = true,
                completedCount = currentState.completedCount + 1,
                lastReadAt = now
            )
        )

        val currentProfile = profileDao.getProfileOnce() ?: ChildProfileEntity()
        val todayEpochDay = now / 86_400_000L
        val nextStreak = when {
            currentProfile.lastReadDayEpoch == 0L -> 1
            currentProfile.lastReadDayEpoch == todayEpochDay -> currentProfile.streakDays.coerceAtLeast(1)
            currentProfile.lastReadDayEpoch == todayEpochDay - 1 -> currentProfile.streakDays + 1
            else -> 1
        }
        val starsBonus = if (firstCompletion) 15 else 5
        profileDao.upsertProfile(
            currentProfile.copy(
                totalStars = currentProfile.totalStars + starsBonus,
                totalMinutes = currentProfile.totalMinutes + story.readingMinutes,
                streakDays = nextStreak,
                lastReadDayEpoch = todayEpochDay
            )
        )
    }

    suspend fun submitQuizResult(storyId: String, correctCount: Int): Int {
        val currentState = stateDao.getStateOnce(storyId) ?: StoryStateEntity(storyId = storyId)
        val firstQuizPass = !currentState.quizCompleted && correctCount > 0
        val earnedBonus = when {
            correctCount <= 0 -> 0
            firstQuizPass -> 10
            correctCount > currentState.bestQuizScore -> 5
            else -> 2
        }

        stateDao.upsertState(
            currentState.copy(
                quizCompleted = currentState.quizCompleted || correctCount > 0,
                bestQuizScore = maxOf(currentState.bestQuizScore, correctCount)
            )
        )

        val currentProfile = profileDao.getProfileOnce() ?: ChildProfileEntity()
        profileDao.upsertProfile(
            currentProfile.copy(
                totalStars = currentProfile.totalStars + earnedBonus,
                quizzesPassedCount = currentProfile.quizzesPassedCount + if (firstQuizPass) 1 else 0
            )
        )
        return earnedBonus
    }

    suspend fun saveCustomStory(story: Story) {
        customStoryDao.insertCustomStory(story.toEntity())
    }

    suspend fun deleteCustomStory(storyId: String) {
        customStoryDao.deleteCustomStoryById(storyId)
    }

    fun computeBadges(
        stories: List<Story>,
        states: Map<String, StoryStateEntity>,
        profile: ChildProfile
    ): List<BadgeItem> {
        val completedStories = stories.filter { states[it.id]?.isCompleted == true }
        val customCount = stories.count { it.isCustom }
        val bedtimeDone = completedStories.any { it.category == StoryCategory.BEDTIME }
        val spaceOrSeaDone = completedStories.any {
            it.category == StoryCategory.SPACE || it.category == StoryCategory.DEEP_SEA
        }
        val interactiveDone = completedStories.any { it.isInteractive }
        val valuesDone = completedStories.any { it.category == StoryCategory.HEROES_VALUES }
        val quizzesPassed = states.values.count { it.quizCompleted }

        return listOf(
            BadgeItem(
                id = "badge_first_reader",
                title = "القارئ الصغير",
                description = "أكمل قراءة أول قصة كاملة",
                isUnlocked = completedStories.isNotEmpty(),
                accent = StoryAccent.SKY_BLUE,
                iconType = BadgeIconType.BOOK
            ),
            BadgeItem(
                id = "badge_explorer",
                title = "مستكشف الحكايات",
                description = "أكمل قراءة 3 قصص مختلفة",
                isUnlocked = completedStories.size >= 3,
                accent = StoryAccent.WARM_ORANGE,
                iconType = BadgeIconType.COMPASS
            ),
            BadgeItem(
                id = "badge_interactive",
                title = "صانع المغامرات",
                description = "أكمل قصة من المغامرات التفاعلية",
                isUnlocked = interactiveDone,
                accent = StoryAccent.FRESH_GREEN,
                iconType = BadgeIconType.BRANCH
            ),
            BadgeItem(
                id = "badge_quiz_hero",
                title = "عبقري التحدي",
                description = "أجب بنجاح عن تحدي نهاية القصة",
                isUnlocked = quizzesPassed >= 1 || profile.quizzesPassedCount >= 1,
                accent = StoryAccent.SUNNY_YELLOW,
                iconType = BadgeIconType.QUIZ
            ),
            BadgeItem(
                id = "badge_space_sea",
                title = "رائد الفضاء والبحار",
                description = "أكمل قصة من الفضاء أو أعماق البحار",
                isUnlocked = spaceOrSeaDone,
                accent = StoryAccent.SKY_BLUE,
                iconType = BadgeIconType.ROCKET
            ),
            BadgeItem(
                id = "badge_bedtime_star",
                title = "نجم قبل النوم",
                description = "استمتع بقصة هادئة من حكايات قبل النوم",
                isUnlocked = bedtimeDone,
                accent = StoryAccent.DEEP_PURPLE,
                iconType = BadgeIconType.MOON
            ),
            BadgeItem(
                id = "badge_story_author",
                title = "مؤلف القصص",
                description = "ابتكر واحفظ قصة خاصة باسمك",
                isUnlocked = customCount >= 1,
                accent = StoryAccent.CORAL_PINK,
                iconType = BadgeIconType.MAGIC_WAND
            ),
            BadgeItem(
                id = "badge_values_hero",
                title = "بطل القيم",
                description = "أكمل قصة أبطال وقيم أو اجمع 50 نجمة",
                isUnlocked = valuesDone || profile.starsEarned >= 50,
                accent = StoryAccent.WARM_ORANGE,
                iconType = BadgeIconType.HEART
            )
        )
    }

    private fun Story.toEntity(): CustomStoryEntity {
        val pagesArray = JSONArray()
        pages.forEach { page ->
            val obj = JSONObject()
            obj.put("pageNumber", page.pageNumber)
            obj.put("text", page.text)
            obj.put("sceneType", page.sceneType.name)
            obj.put("caption", page.caption)
            pagesArray.put(obj)
        }
        val quizArray = JSONArray()
        quiz.forEach { q ->
            val obj = JSONObject()
            obj.put("question", q.question)
            obj.put("correctIndex", q.correctIndex)
            val opts = JSONArray()
            q.options.forEach { opts.put(it) }
            obj.put("options", opts)
            quizArray.put(obj)
        }
        return CustomStoryEntity(
            id = id,
            title = title,
            subtitle = subtitle,
            ageGroupName = ageGroup.name,
            categoryName = category.name,
            accentName = accent.name,
            mascotName = mascot.name,
            readingMinutes = readingMinutes,
            moral = moral,
            pagesJson = pagesArray.toString(),
            quizJson = quizArray.toString()
        )
    }

    private fun CustomStoryEntity.toDomain(): Story {
        val parsedPages = mutableListOf<StoryPage>()
        try {
            val arr = JSONArray(pagesJson)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val scene = runCatching { SceneType.valueOf(obj.getString("sceneType")) }
                    .getOrDefault(SceneType.MAGIC_FOREST)
                parsedPages.add(
                    StoryPage(
                        pageNumber = obj.optInt("pageNumber", i + 1),
                        text = obj.optString("text", ""),
                        sceneType = scene,
                        caption = obj.optString("caption", "")
                    )
                )
            }
        } catch (_: Exception) {
        }

        val parsedQuiz = mutableListOf<QuizQuestion>()
        try {
            val arr = JSONArray(quizJson)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val optsArr = obj.getJSONArray("options")
                val opts = (0 until optsArr.length()).map { optsArr.getString(it) }
                if (opts.isNotEmpty()) {
                    parsedQuiz.add(
                        QuizQuestion(
                            question = obj.getString("question"),
                            options = opts,
                            correctIndex = obj.optInt("correctIndex", 0)
                        )
                    )
                }
            }
        } catch (_: Exception) {
        }

        return Story(
            id = id,
            title = title,
            subtitle = subtitle,
            ageGroup = runCatching { AgeGroup.valueOf(ageGroupName) }.getOrDefault(AgeGroup.AGE_5_6),
            category = runCatching { StoryCategory.valueOf(categoryName) }.getOrDefault(StoryCategory.HEROES_VALUES),
            accent = runCatching { StoryAccent.valueOf(accentName) }.getOrDefault(StoryAccent.DEEP_PURPLE),
            mascot = runCatching { MascotType.valueOf(mascotName) }.getOrDefault(MascotType.RABBIT),
            readingMinutes = readingMinutes,
            isFeatured = false,
            isCustom = true,
            moral = moral,
            pages = parsedPages,
            quiz = parsedQuiz
        )
    }
}
