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

object InteractiveAdventuresPackA {

    val all: List<Story> = listOf(
        // 1. جزيرة الكنز المفقود (7-8 سنوات)
        Story(
            id = "interactive_lost_treasure_island",
            title = "جَزِيرَةُ الكَنزِ المَفقُود",
            subtitle = "مغامرة بحرية تفاعلية — قد القارب مع الأرنب لؤي واختر طريق الكنز!",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.DEEP_SEA,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.RABBIT,
            readingMinutes = 5,
            isInteractive = true,
            moral = "التعاون وحب الطبيعة يكشفان أروع الكنوز الحقيقية",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    pageId = "start",
                    sceneType = SceneType.ISLAND_BOAT,
                    caption = "رِحلَةٌ نَحوَ الأُفُقِ الأَزرَق",
                    text = "أَبحَرَ الأَرنَبُ لُؤَيّ فِي قَارِبٍ شِرَاعِيٍّ صَغِيرٍ بَعدَ أَن عَثَرَ عَلَى نِصفِ خَرِيطَةٍ قَدِيمَةٍ. ظَهَرَت أَمَامَهُ جَزِيرَةٌ خَضرَاءُ تَلمَعُ شَوَاطِئُهَا تَحتَ الشَّمسِ!",
                    nextPageId = "choice1"
                ),
                StoryPage(
                    pageNumber = 2,
                    pageId = "choice1",
                    sceneType = SceneType.FOREST_TREASURE_MAP,
                    caption = "مُفتَرَقُ الشَّاطِئ",
                    text = "عِندَ رَسوِ القَارِبِ، وَجَدَ لُؤَيّ مَسَارَينِ مَرسُومَينِ عَلَى الخَرِيطَةِ: شَلَّالٌ مَائِيٌّ عَذبٌ يَتَلَألَأُ بَينَ التِّلَالِ، وَخَلِيجٌ هَادِئٌ يَضُمُّ سَفِينَةً خَشَبِيَّةً قَدِيمَةً. أَيَّ طَرِيقٍ تَختَارُ؟",
                    choices = listOf(
                        StoryChoice("اتَّجِه نَحوَ الشَّلَّالِ السَّاحِر", "waterfall_path", StoryAccent.FRESH_GREEN),
                        StoryChoice("استَكشِفِ السَّفِينَةَ فِي الخَلِيج", "ship_path", StoryAccent.WARM_ORANGE)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "waterfall_path",
                    sceneType = SceneType.ISLAND_WATERFALL,
                    caption = "شَلَّالُ اللُّؤلُؤِ الصَّافِي",
                    text = "خَلفَ رَذَاذِ الشَّلَّالِ البَارِدِ، رَأَى لُؤَيّ مَمرًّا مُضِيئًا وَنُقُوشًا حَجَرِيَّةً. سَمِعَ صَوتَ أَموَاجٍ هَادِئَةٍ تُشِيرُ إِلَى كَهفِ الجَزِيرَةِ الدَّافِئِ!",
                    choices = listOf(
                        StoryChoice("افْتَح بَوَّابَةَ الحَدِيقَةِ البَحرِيَّة", "end_garden", StoryAccent.FRESH_GREEN),
                        StoryChoice("اتَّبِع أَصدَافَ الحَفلِ المُلَوَّنَة", "end_rainbow", StoryAccent.CORAL_PINK)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "ship_path",
                    sceneType = SceneType.SEA_SUNKEN_SHIP,
                    caption = "مَفْتَاحُ السَّفِينَةِ القَدِيمَة",
                    text = "بِجَانِبِ السَّفِينَةِ، سَاعَدَ لُؤَيّ دَلفِينًا لَطِيفًا فِي العُثُورِ عَلَى صُندُوقٍ نُحَاسِيٍّ يَحوِي النِّصفَ الثَّانِيَ مِن خَرِيطَةِ الكَنزِ!",
                    choices = listOf(
                        StoryChoice("ازرَع بُذُورَ الكَنزِ فِي الجَزِيرَة", "end_garden", StoryAccent.FRESH_GREEN),
                        StoryChoice("أَقِمِ احتِفَالَ النَّجَاحِ مَعَ الأَصدِقَاء", "end_rainbow", StoryAccent.SKY_BLUE)
                    )
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_garden",
                    sceneType = SceneType.SEA_TREASURE_GARDEN,
                    caption = "النِّهَايَةُ الأُولَى: حَدِيقَةُ الكَنزِ الحَيّ",
                    text = "اكتَشَفَ لُؤَيّ أَنَّ الكَنزَ الحَقِيقِيَّ كَانَ بُذُورَ مَرجَانٍ وَنَبَاتَاتٍ نَادِرَةً تَحمِي الشَّاطِئَ! غَرَسَهَا بِفَرحٍ وَصَارَتِ الجَزِيرَةُ مَحمِيَّةً سَاحِرَةً!",
                    isEnding = true
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_rainbow",
                    sceneType = SceneType.ISLAND_RAINBOW_PARTY,
                    caption = "النِّهَايَةُ الثَّانِيَة: مِهرَجَانُ جَزِيرَةِ الأَلوَان",
                    text = "جَمَعَ لُؤَيّ أَصدِقَاءَ البَحرِ وَالطُّيُورَ عِندَ الشَّاطِئِ، وَعَزَفَتِ الأَصدَافُ أَلحَانًا مَرِحَةً تَحتَ قَوسِ قُزَحٍ زَاهٍ يَتَوِّجُ أَجمَلَ مُغَامَرَةٍ!",
                    isEnding = true
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "بِمَاذَا أَبحَرَ الأَرنَبُ لُؤَيّ إِلَى جَزِيرَةِ الكَنزِ؟",
                    options = listOf("قَارِبٌ شِرَاعِيٌّ صَغِيرٌ", "قِطَارٌ بُخَارِيٌّ", "مِنطَادٌ جَلِيدِيّ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الكَنزُ الَّذِي تَعَلَّمَ لُؤَيّ أَنَّهُ الأَغلَى؟",
                    options = listOf("حِمَايَةُ الطَّبِيعَةِ وَفَرحَةُ المُشَارَكَة", "إِخفَاءُ الخَرِيطَةِ عَنِ الجَمِيع", "تَركُ الشَّاطِئِ دُونَ تَنظِيف"),
                    correctIndex = 0
                )
            )
        ),

        // 2. مركبة الزمن العجيبة (9-10 سنوات)
        Story(
            id = "interactive_wonder_time_machine",
            title = "مَركَبَةُ الزَّمَنِ العَجِيبَة",
            subtitle = "مغامرة علمية تفاعلية — سافر مع الثعلب زيد بين مراصد الماضي ومدن المستقبل!",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.SPACE,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            isInteractive = true,
            moral = "الجمع بين حكمة الماضي وابتكار المستقبل يصنع غداً مشرقاً",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    pageId = "start",
                    sceneType = SceneType.TIME_MACHINE_PORTAL,
                    caption = "بَوَّابَةُ السَّاعَةِ الذَّهَبِيَّة",
                    text = "أَنهَى الثَّعلَبُ المُختَرِعُ زَيد تَركِيبَ بَوَّابَةِ الزَّمَنِ المُرَصَّعَةِ بِالنُّحَاسِ وَالبَلُّورِ. وَمَضَتِ الشَّاشَةُ بِأَلوَانٍ دَافِئَةٍ مُستَعِدَّةً لِلِانطِلَاقِ!",
                    nextPageId = "choice1"
                ),
                StoryPage(
                    pageNumber = 2,
                    pageId = "choice1",
                    sceneType = SceneType.SPACE_STAR_STATION,
                    caption = "ضَبطُ بُوصَلَةِ الزَّمَن",
                    text = "أَمَامَ زَيد زِرَّانِ مُضِيئَانِ عَلَى لَوحَةِ التَّحَكُّمِ: السَّفَرُ إِلَى مَرصَدِ النُّجُومِ فِي المَاضِي البَعِيدِ، أَوِ الِانطِلَاقُ إِلَى مَدِينَةِ السَّحَابِ فِي المُستَقبَلِ. مَاذَا يَختَارُ زَيد؟",
                    choices = listOf(
                        StoryChoice("سَافِر إِلَى مَرصَدِ العُلَمَاءِ القَدِيم", "past_path", StoryAccent.DEEP_PURPLE),
                        StoryChoice("انطَلِق إِلَى مَدِينَةِ المُستَقبَلِ الخَضرَاء", "future_path", StoryAccent.SKY_BLUE)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "past_path",
                    sceneType = SceneType.DESERT_OBSERVATORY,
                    caption = "تِلِيسكُوبُ الحِكمَةِ العَتِيق",
                    text = "وَجَدَ زَيد نَفسَهُ فِي مَرصَدٍ حَجَرِيٍّ هَادِئٍ حَيثُ يَرسُمُ العُلَمَاءُ مَدَارَاتِ النُّجُومِ بِالدِّقَّةِ وَالصَّبرِ. أَهدَاهُ أَحَدُهُم رِقَّةً مَكتُوبَةً لِخَرَائِطِ السَّمَاءِ!",
                    choices = listOf(
                        StoryChoice("أَكمِل رَسمَ كَوكَبَةِ النُّجُوم", "end_constellations", StoryAccent.SUNNY_YELLOW),
                        StoryChoice("استَلهِم أَفكَارَ الحَدَائِقِ الكَونِيَّة", "end_eco_planet", StoryAccent.FRESH_GREEN)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "future_path",
                    sceneType = SceneType.CLOUD_CITY,
                    caption = "مَدِينَةُ الطَّاقَةِ النَّظِيفَة",
                    text = "هَبَطَ زَيد فِي مَدِينَةٍ مُعَلَّقَةٍ بَينَ الغُيُومِ تَعمَلُ كُلُّ مَرَاكِبِهَا بِأَشِعَّةِ الشَّمسِ وَالرِّيَاحِ الهَادِئَةِ، وَالتَقَى بِأَطفَالٍ يَبتَكِرُونَ مَزَارِعَ فَضَائِيَّةً!",
                    choices = listOf(
                        StoryChoice("شَارِك فِي بِنَاءِ حَدِيقَةِ المُستَقبَل", "end_eco_planet", StoryAccent.FRESH_GREEN),
                        StoryChoice("سَجِّل نِظَامَ النُّجُومِ المَلَاحِيّ", "end_constellations", StoryAccent.WARM_ORANGE)
                    )
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_constellations",
                    sceneType = SceneType.DESERT_CONSTELLATIONS,
                    caption = "النِّهَايَةُ الأُولَى: أَطلَسُ الزَّمَنِ المُنِير",
                    text = "عَادَ زَيد إِلَى الحَاضِرِ وَمَعَهُ أَطلَسٌ مُتَكَامِلٌ يَجمَعُ دِقَّةَ القُدَمَاءِ وَأَدَوَاتِ المُستَقبَلِ، فَنَالَ إِعجَابَ كُلِّ أَصدِقَاءِ نَادِي العُلُومِ!",
                    isEnding = true
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_eco_planet",
                    sceneType = SceneType.SPACE_PLANET_GARDEN,
                    caption = "النِّهَايَةُ الثَّانِيَة: حَدِيقَةُ الغَدِ المُزهِرَة",
                    text = "نَقَلَ زَيد بُذُورَ الِابتِكَارِ وَالطَّاقَةِ النَّظِيفَةِ إِلَى قَريَتِهِ، فَاخضَرَّتِ التِّلَالُ وَعَاشَ الجَمِيعُ فِي بِيئَةٍ نَقِيَّةٍ تَنبِضُ بِالحَيَاةِ!",
                    isEnding = true
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "بِمَاذَا تَعمَلُ مَرَاكِبُ مَدِينَةِ المُستَقبَلِ الَّتِي زَارَهَا زَيد؟",
                    options = listOf("بِأَشِعَّةِ الشَّمسِ وَالرِّيَاحِ النَّظِيفَةِ", "بِالدُّخَانِ الكَثِيف", "بِالأَحجَارِ الثَّقِيلَة"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الحِكمَةُ الَّتِي تَعَلَّمَهَا زَيد مِن رِحلَتِهِ العَبرَزَمَنِيَّةِ؟",
                    options = listOf("الجَمعُ بَينَ عِلمِ المَاضِي وَابتِكَارِ المُستَقبَل", "نِسيَانُ التَّعلُّمِ", "تَركُ الأَصدِقَاءِ وَحدَهُم"),
                    correctIndex = 0
                )
            )
        ),

        // 3. مغامرة في قلعة الغيوم (5-6 سنوات)
        Story(
            id = "interactive_cloud_castle_adventure",
            title = "مُغَامَرَةٌ فِي قَلعَةِ الغُيُوم",
            subtitle = "مغامرة تفاعلية حالمة — رافق الدب كوكو بين أبراج السحاب المضيئة!",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.HEROES_VALUES,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.BEAR,
            readingMinutes = 5,
            isInteractive = true,
            moral = "اللطف والمساعدة يفتحان أبواب السعادة في كل مكان",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    pageId = "start",
                    sceneType = SceneType.BALLOON_TAKEOFF,
                    caption = "صُعُودٌ نَحوَ السَّحَاب",
                    text = "حَمَلَ الدُّبُّ اللَّطِيفُ كُوكُو مِظَلَّةً قُزَحِيَّةً خَفِيفَةً، فَرَفَعَتهُ نَسَمَةٌ رَبِيعِيَّةٌ بِلُطفٍ نَحوَ قَلعَةٍ بَيضَاءَ مَبنِيَّةٍ مِنَ الغُيُومِ النَّاعِمَةِ!",
                    nextPageId = "choice1"
                ),
                StoryPage(
                    pageNumber = 2,
                    pageId = "choice1",
                    sceneType = SceneType.CLOUD_CITY,
                    caption = "بَوَّابَاتُ القَلعَةِ النَّاعِمَة",
                    text = "فِي سَاحَةِ القَلعَةِ القُطنِيَّةِ، رَأَى كُوكُو بُرجَ النُّجُومِ المُضِيءَ وَقُبَّةَ الأَمطَارِ اللَّطِيفَةَ الَّتِي تَسقِي الزُّهُورَ. أَينَ يَذهَبُ كُوكُو؟",
                    choices = listOf(
                        StoryChoice("ازُر بُرجَ النُّجُومِ الذَّهَبِيّ", "star_tower", StoryAccent.SUNNY_YELLOW),
                        StoryChoice("سَاعِد فِي قُبَّةِ قَوسِ قُزَح", "rain_dome", StoryAccent.CORAL_PINK)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "star_tower",
                    sceneType = SceneType.STAR_CASTLE,
                    caption = "بُرجُ الفَوَانِيسِ السَّمَاوِيَّة",
                    text = "دَاخِلَ البُرجِ، وَجَدَ كُوكُو فَانُوسًا نَجمِيًّا صَغِيرًا خَبَت إِضَاءَتُهُ. نَفَخَ كُوكُو غُبَارَ السَّحَابِ عَنهُ بِلُطفٍ حَتَّى تَلَألَأَ بِبَهَاءٍ!",
                    choices = listOf(
                        StoryChoice("أَنِر مِصبَاحَ السَّمَاءِ كُلَّهُ", "end_stars", StoryAccent.DEEP_PURPLE),
                        StoryChoice("أَرسِل قَطَرَاتِ البَهجَةِ لِلوَادِي", "end_valley", StoryAccent.FRESH_GREEN)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "rain_dome",
                    sceneType = SceneType.BALLOON_RAINBOW_STORM,
                    caption = "نَسَمَةُ قَوسِ القُزَح",
                    text = "عِندَ القُبَّةِ، سَاعَدَ كُوكُو السَّحَابَةَ الصَّغِيرَةَ فِي تَلوِينِ قَوسِ قُزَحٍ بَعدَ أَن تَرَتَّبَت قَطَرَاتُ النَّدَى بِتَنَاغُمٍ جَمِيلٍ!",
                    choices = listOf(
                        StoryChoice("اسقِ وُدْيَانَ الأَرضِ بِالأَزهَار", "end_valley", StoryAccent.FRESH_GREEN),
                        StoryChoice("غَنِّ مَعَ النُّجُومِ قَبلَ المَسَاء", "end_stars", StoryAccent.SKY_BLUE)
                    )
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_stars",
                    sceneType = SceneType.BEDTIME_STAR_COUNTING,
                    caption = "النِّهَايَةُ الأُولَى: حَارِسُ الأَنوَارِ السَّعِيد",
                    text = "أَضَاءَت نُجُومُ القَلعَةِ بِسَعَادَةٍ وَشَكَرَ حَارِسُ السَّحَابِ كُوكُو عَلَى لُطفِهِ، ثُمَّ عَادَ إِلَى الأَرضِ عَلَى وَسَادَةِ غَيمٍ نَاعِمَةٍ!",
                    isEnding = true
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_valley",
                    sceneType = SceneType.BALLOON_VALLEY_RESCUE,
                    caption = "النِّهَايَةُ الثَّانِيَة: وَادِي الأَزهَارِ الضَّاحِك",
                    text = "نَزَلَت قَطَرَاتُ القَلعَةِ النَّقِيَّةُ فِوقَ التِّلَالِ الخَضرَاءِ، فَأَزهَرَتِ الحُقُولُ وَاحتَفَلَ الجَمِيعُ بِصَدَاقَةِ السَّمَاءِ وَالأَرضِ!",
                    isEnding = true
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا حَمَلَ الدُّبُّ كُوكُو لِيَرتَفِعَ إِلَى قَلعَةِ الغُيُومِ؟",
                    options = listOf("مِظَلَّةً قُزَحِيَّةً خَفِيفَةً", "دَرَّاجَةً حَدِيدِيَّةً", "حَقِيبَةَ حِجَارَة"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيفَ سَاعَدَ كُوكُو فِي بُرجِ النُّجُومِ؟",
                    options = listOf("نَظَّفَ الفَانُوسَ النَّجمِيَّ حَتَّى تَلَألَأ", "أَطفَأَ جَمِيعَ الأَضوَاء", "غَادَرَ القَلعَةَ فَوْرًا"),
                    correctIndex = 0
                )
            )
        )
    )
}
