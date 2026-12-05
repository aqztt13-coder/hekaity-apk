package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryChoice
import com.example.data.StoryPage

object CoreForestMysteryStories {

    val all: List<Story> = listOf(
        // 7. INTERACTIVE ADVENTURE #3: Mystery Forest (7-8 years)
        Story(
            id = "interactive_mystery_forest",
            title = "لُغزُ جِسرِ الضَّبَابِ فِي غَابَةِ الأَلغَاز",
            subtitle = "مغامرة تفاعلية شيّقة — ساعد الأرنب لؤي في فك رموز الغابة المضيئة!",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.MYSTERY_FOREST,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.RABBIT,
            readingMinutes = 5,
            isInteractive = true,
            moral = "التفكير الهادئ ومساعدة الآخرين يحلان أصعب الألغاز",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    pageId = "start",
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "بَوَّابَةُ غَابَةِ الأَلغَاز",
                    text = "تَلَقَّى الأَرنَبُ لُؤَيّ رِسَالَةً عَلى وَرَقَةِ شَجَرٍ خَضرَاءَ تَقولُ: «مَفتَاحُ مِهرَجَانِ الرَّبِيعِ مَخبُوءٌ فِي الغَابَةِ». حَمَلَ مِصبَاحَهُ الصَّغِيرَ وَانطَلَقَ بِحَمَاسٍ.",
                    nextPageId = "choice1"
                ),
                StoryPage(
                    pageNumber = 2,
                    pageId = "choice1",
                    sceneType = SceneType.FOREST_FOG_BRIDGE,
                    caption = "قَرَارٌ عِندَ النَّهر",
                    text = "بَينَ الأَشجَارِ العَالِيَةِ، ظَهَرَ أَمَامَ لُؤَيّ طَرِيقَانِ مُثِيرَانِ: جِسرٌ خَشَبِيٌّ مُعَلَّقٌ فَوقَ نَهرٍ صَافٍ، وَكَهفٌ مُضِيءٌ تَتَلَألَأُ فِيهِ الفُطُورُ السِّحرِيَّةُ. مَاذَا يَختَارُ لُؤَيّ؟",
                    choices = listOf(
                        StoryChoice(
                            label = "استَكشِفِ الكَهفَ المُضِيء",
                            targetPageId = "cave_path",
                            accent = StoryAccent.DEEP_PURPLE
                        ),
                        StoryChoice(
                            label = "اعبُرِ الجِسرَ الخَشَبِيّ",
                            targetPageId = "bridge_path",
                            accent = StoryAccent.WARM_ORANGE
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "cave_path",
                    sceneType = SceneType.FOREST_CRYSTAL_CAVE,
                    caption = "كَهفُ البَلُّورِ الصَّافِي",
                    text = "فِي الكَهفِ الدَّافِئِ، التَقَى لُؤَيّ بِبُومَةٍ حَكِيمَةٍ تَقرَأُ لُغزًا مَنقُوشًا: «شَيءٌ كُلَّمَا أَعطَيتَهُ لِصَدِيقٍ، كَبِرَ وَازدَادَ نُورُهُ». ابتَسَمَ لُؤَيّ وَأَجَابَ بِسُرعَةٍ: «إِنَّهُ اللُّطفُ وَالصَّدَاقَة!».",
                    choices = listOf(
                        StoryChoice(
                            label = "اصعَد إِلَى بَيتِ الشَّجَرَةِ السِّحرِيّ",
                            targetPageId = "end_treehouse",
                            accent = StoryAccent.FRESH_GREEN
                        ),
                        StoryChoice(
                            label = "احتَفِل فِي وَادِي الفُطُورِ المُضِيئَة",
                            targetPageId = "end_picnic",
                            accent = StoryAccent.CORAL_PINK
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "bridge_path",
                    sceneType = SceneType.FOREST_GLOW_MUSHROOMS,
                    caption = "طَرِيقُ الفُطُورِ المُتَلَألِئَة",
                    text = "عَبَرَ لُؤَيّ الجِسرَ بِحَذَرٍ وَشُجَاعَةٍ، فَوَجَدَ سِنجَابًا صَغِيرًا يَبحَثُ عَن بُندُقَتِهِ الذَّهَبِيَّةِ. سَاعَدَهُ لُؤَيّ، فَقَدَّمَ لَهُ السِّنجَابُ مَفتَاحًا خَشَبِيًّا لِمِهرَجَانِ الغَابَةِ!",
                    choices = listOf(
                        StoryChoice(
                            label = "افتَح مَكتَبَةَ بَيتِ الشَّجَرَة",
                            targetPageId = "end_treehouse",
                            accent = StoryAccent.SKY_BLUE
                        ),
                        StoryChoice(
                            label = "شَارِك فِي مِهرَجَانِ الغَابَةِ السَّعِيد",
                            targetPageId = "end_picnic",
                            accent = StoryAccent.SUNNY_YELLOW
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_treehouse",
                    sceneType = SceneType.FOREST_TREEHOUSE,
                    caption = "النِّهَايَةُ الأُولَى: مَكتَبَةُ الشَّجَرَةِ الكُبرَى",
                    text = "فَتَحَ لُؤَيّ بَابَ بَيتِ الشَّجَرَةِ وَكَشَفَ عَن أَجمَلِ مَكتَبَةٍ لِقَصَصِ الغَابَةِ! صَفَّقَت لَهُ الحَيَوَانَاتُ وَجَلَسَ الجَمِيعُ يَقرَؤونَ الحِكَايَاتِ بِفَرَحٍ!",
                    isEnding = true
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_picnic",
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "النِّهَايَةُ الثَّانِيَة: نُزهَةُ الرَّبِيعِ السَّعِيدَة",
                    text = "تَحَوَّلَ وَادِي الأَزهَارِ إِلَى مِهرَجَانٍ مَلِيءٍ بِالفَوَاكِهِ وَالأَناشِيدِ. وَتَوَّجَ أَصدِقَاءُ الغَابَةِ الأَرنَبَ لُؤَيّ بِتَاجٍ مِنَ الزُّهُورِ تَقدِيرًا لِذَكَائِهِ وَطِيبَتِهِ!",
                    isEnding = true
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا كَانَ يَحمِلُ الأَرنَبُ لُؤَيّ عِندَمَا دَخَلَ الغَابَةَ؟",
                    options = listOf("مِصبَاحًا صَغِيرًا", "مِظَلَّةً مَعدَنِيَّةً", "كُرَةَ سَلَّةٍ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا السِّلَاحُ الأَفضَلُ لِحَلِّ الأَلغَازِ فِي الغَابَةِ؟",
                    options = listOf("التَّفكِيرُ الهَادِئُ وَاللُّطف", "الغَضَبُ وَالعَجَلَة", "تَجَاهُلُ الأَصدِقَاء"),
                    correctIndex = 0
                )
            )
        ),

        // 8. Mystery Forest (5-6 years, 5 pages)
        Story(
            id = "story_patient_turtle",
            title = "سُلَحفَاةُ الغَابَةِ الصَّبُورَة",
            subtitle = "كيف ساعدت سلمى أصدقاء الغابة بخطواتها الهادئة",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.MYSTERY_FOREST,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.TURTLE,
            readingMinutes = 4,
            moral = "الصبر والتأني يقودان إلى النجاح دائماً",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "صَبَاحُ الغَابَةِ الخَضرَاء",
                    text = "فِي غَابَةِ الصَّنَوبَرِ الجَمِيلَةِ، كَانَتِ السُّلحَفَاةُ سَلمَى تَمشِي بِبُطءٍ وَلَكِن بِثِقَةٍ وَابتِسَامَةٍ. أَخبَرَتهَا السَّنَاجِبُ بِأَنَّ هُنَاكَ مِهرَجَانًا لِلفَوَاكِهِ عَلَى الضِّفَّةِ الأُخرَى."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_GLOW_MUSHROOMS,
                    caption = "إِشَارَاتُ الطَّبِيعَة",
                    text = "بَينَمَا كَانَت سَلمَى تَتَقَدَّمُ بِهُدُوءٍ، لَاحَظَت أَثَرَ الغَزَالِ وَأَزهارَ الفُطُرِ الَّتِي تَدُلُّ عَلَى الطَّرِيقِ الآمِنِ بَينَ الأَشجَارِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_RIVER_STONES,
                    caption = "عِندَ جِسرِ الحِجَارَة",
                    text = "رَكَضَ الجَمِيعُ بِسُرعَةٍ، لَكِنَّهُم تَوَقَّفُوا عِندَ النَّهرِ لِأَنَّ الحِجَارَةَ كَانَت زَلِقَةً! وَصَلَت سَلمَى وَتَأَمَّلَتِ المَاءَ بِهُدُوءٍ وَذَكَاءٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "فِكرَةٌ رَائِعَة",
                    text = "اكتَشَفَت سَلمَى جِذعَ شَجَرَةٍ قَوِيًّا قَرِيبًا مِنَ الضِّفَّةِ. تَعَاوَنَت مَعَ الأَصدِقَاءِ لِوَضعِهِ جِسرًا آمِنًا، فَعَبَرَ الجَمِيعُ بِسَلَامٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "احتِفَالُ الأَصدِقَاء",
                    text = "عِندَ شَجَرَةِ التُّوتِ، صَفَّقَ جَمِيعُ حَيَوَانَاتِ الغَابَةِ لِلسُّلحَفَاةِ سَلمَى. وَأَدرَكُوا أَنَّ الهُدُوءَ وَالتَّفكِيرَ الصَّبُورَ أَجمَلُ مِنَ التَّسَرُّعِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا الَّذِي استَخدَمَتهُ سَلمَى لِعُبُورِ النَّهرِ بِأَمَانٍ؟",
                    options = listOf("جِذعَ شَجَرَةٍ قَوِيًّا", "قَارِبًا مِطَاطِيًّا", "طَائِرَةً وَرقِيَّةً"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الصِّفَةُ الَّتِي سَاعَدَت سَلمَى عَلَى إِيجَادِ الحَلِّ؟",
                    options = listOf("الصَّبرُ وَالتَّأَنِّي", "التَّسَرُّعُ وَالضَّجِيج", "العَودَةُ لِلخَلف"),
                    correctIndex = 0
                )
            )
        ),

        // 9. Mystery Forest (9-10 years, 5 pages)
        Story(
            id = "story_forest_treehouse_secrets",
            title = "سِرُّ بَيتِ الشَّجَرَةِ المَنسِيّ",
            subtitle = "مغامرة استكشاف وذكاء في أعماق الغابة العتيقة",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.MYSTERY_FOREST,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.OWL,
            readingMinutes = 6,
            moral = "الحفاظ على الطبيعة وإحياء الأماكن الجميلة يسعد الجميع",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "رِحلَةُ الاستِكشَاف",
                    text = "أَثنَاءَ جَولَةِ البُومَةِ نُورَةَ وَصَدِيقِهَا الثَّعلَبِ زَيد لِرَسمِ أَشجَارِ الغَابَةِ، شَاهَدَا سُلَّمًا خَشَبِيًّا قَدِيمًا يَلتَفُّ حَولَ شَجَرَةِ بَلُّوطٍ عِملَاقَةٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_TREEHOUSE,
                    caption = "البَيتُ الخَشَبِيُّ العَتِيق",
                    text = "صَعِدَا بِحَذَرٍ فَوَجَدَا كُوخًا صَغِيرًا مَلِيئًا بِالرُّفُوفِ الخَشَبِيَّةِ وَخَرَائِطِ الطُّيُورِ القَدِيمَةِ. كَانَت أَورَاقُ الخَرِيفِ تَملَأُ الشُّرفَةَ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_CRYSTAL_CAVE,
                    caption = "بَحثٌ عَن مَاءٍ نَقِيّ",
                    text = "رَأَى زَيد دَلوًا قَدِيمًا فَأَسرَعَ إِلَى نَبعِ البَلُّورِ الصَّافِي لِإِحضَارِ المَاءِ، بَينَمَا نَظَّفَت نُورَةُ الرُّفُوفَ وَرَتَّبَتِ الكُتُبَ الجَمِيلَةَ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_GLOW_MUSHROOMS,
                    caption = "دَعوَةُ الجِيرَان",
                    text = "مَعَ غُرُوبِ الشَّمسِ، عَلَّقَا فَوَانِيسَ خَشَبِيَّةً صَغِيرَةً تَنشُرُ نُورًا دَافِئًا بَينَ الأَغصَانِ، وَدَعَوَا كُلَّ أَصدِقَاءِ الغَابَةِ لِلزِّيَارَةِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "نَادِي القِرَاءَةِ الجَدِيد",
                    text = "أَصبَحَ بَيتُ الشَّجَرَةِ المَنسِيُّ أَدفَأَ نَادٍ لِلقِرَاءَةِ وَالعِلْمِ فِي الغَابَةِ، وَأَدرَكَ الجَمِيعُ أَنَّ الجُهدَ الصَّغِيرَ يَصنَعُ تَغيِيرًا كَبِيرًا."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "فَوقَ أَيِّ شَجَرَةٍ وَجَدَت نُورَةُ وَزَيد البَيتَ الخَشَبِيَّ؟",
                    options = listOf("شَجَرَةِ بَلُّوطٍ عِملَاقَةٍ", "شَجَرَةِ نَخِيلٍ صَغِيرَةٍ", "زَهرَةِ عَبَّادِ شَمسٍ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "إِلَى مَاذَا حَوَّلَ الصَّدِيقَانِ بَيتَ الشَّجَرَةِ؟",
                    options = listOf("نَادٍ لِلقِرَاءَةِ وَالعِلْم", "مَخزَنٍ لِلصُّخُور", "مَرسًى لِلقَوَارِب"),
                    correctIndex = 0
                )
            )
        )
    )
}
