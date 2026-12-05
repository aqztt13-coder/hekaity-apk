package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object HeritageTalesPack {

    val all: List<Story> = listOf(
        // 1. البساط الطائر الصغير (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_heritage_little_flying_carpet",
            title = "البِسَاطُ الطَّائِرُ الصَّغِير",
            subtitle = "حكاية تراثية دافئة عن بساط ملون يحلق بالخير فوق المدن والصحارى",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.HERITAGE_TALES,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "مساعدة الآخرين تملأ رحلتنا بالسعادة والبركة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.LANTERN_MARKET,
                    caption = "هَدِيَّةُ الجَدِّ فِي السُّوقِ القَدِيم",
                    text = "فِي سُوقِ الحِكَايَاتِ القَدِيمِ، أَهدَى الجَدُّ حَفِيدَهُ «سَامِي» بِسَاطًا صَغِيرًا مُزَخرَفًا بِالأَلوَانِ الزَّاهِيَةِ وَالشَّرَاشِيبِ الذَّهَبِيَّةِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.HERITAGE_FLYING_CARPET,
                    caption = "رَفرَفَةٌ لَطِيفَةٌ نَحوَ الغُيُوم",
                    text = "مَا إِن قَالَ سَامِي بِابتِسَامَةٍ: «بِاسمِ اللهِ نَبدَأُ الرِّحلَةَ!»، حَتَّى اهتَزَّ البِسَاطُ بِلُطفٍ وَارتَفَعَ بِهُدُوءٍ فَوْقَ السُّطُوحِ العَالِيَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.DESERT_DUNES_JOURNEY,
                    caption = "قَافِلَةٌ تَبحَثُ عَنِ المَاء",
                    text = "مَرَّ البِسَاطُ فَوْقَ رِمَالِ الصَّحرَاءِ الذَّهَبِيَّةِ، فَرَأَى سَامِي مُسَافِرًا قَد أَضَاعَ طَرِيقَهُ إِلَى الوَاحَةِ القَرِيبَةِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.DESERT_TENT,
                    caption = "إِرشَادٌ إِلَى خَيمَةِ الضِّيَافَة",
                    text = "هَبَطَ سَامِي عَلَى البِسَاطِ وَأَشَارَ إِلَى نَخلَةِ الوَاحَةِ، ثُمَّ قَدَّمَ لِلمُسَافِرِ مَاءً بَارِدًا وَتَمرًا لَذِيذًا فِي خَيمَةِ الكَرَمِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BALLOON_SUNSET_HOME,
                    caption = "عَودَةٌ مَعَ الغُرُوبِ السَّعِيد",
                    text = "عَادَ البِسَاطُ الصَّغِيرُ إِلَى البَيتِ وَقتَ الغُرُوبِ، وَكَانَ سَامِي سَعِيدًا لِأَنَّ أَوَّلَ رِحلَةٍ لَهُ كَانَت لِمُسَاعَدَةِ الغَيرِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مِن أَينَ حَصَلَ سَامِي عَلَى البِسَاطِ الصَّغِير؟",
                    options = listOf("مِن جَدِّهِ فِي السُّوقِ القَدِيم", "مِن أَعمَاقِ البَحر", "مِن مَحَطَّةِ الفَضَاء"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا فَعَلَ سَامِي عِندَمَا رَأَى المُسَافِرَ فِي الصَّحرَاءِ؟",
                    options = listOf("أَرشَدَهُ إِلَى الوَاحَةِ وَقَدَّمَ لَهُ المَاء", "تَرَكَهُ وَحِيدًا وَطَارَ بَعِيدًا", "طَلَبَ مِنهُ صُندُوقَ جَوَاهِر"),
                    correctIndex = 0
                )
            )
        ),

        // 2. التاجر الأمين (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_heritage_honest_merchant",
            title = "التَّاجِرُ الأَمِينُ وَصُرَّةُ الذَّهَب",
            subtitle = "حكاية تراثية ملهمة عن الأمانة التي تفتح أبواب البركة والثقة",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.HERITAGE_TALES,
            accent = StoryAccent.SUNNY_YELLOW,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            moral = "الأمانة ترفع قدر صاحبها وتجلب له محبة الناس وثقتهم",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.LANTERN_MARKET,
                    caption = "دُكَّانُ العِطرِ وَالتَّوَابِل",
                    text = "كَانَ «مَنصُورٌ» تَاجِرًا شَابًّا يَبِيعُ المِسكَ وَالهَالَ وَالزَّعفَرَانَ فِي دُكَّانٍ مُرَتَّبٍ وَسَطَ السُّوقِ العَتِيقِ، وَيَبتَسِمُ لِكُلِّ زَائِرٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.LANTERN_LOST_POUCH,
                    caption = "صُرَّةٌ مَنسِيَّةٌ بِجَانِبِ المِيزَان",
                    text = "فِي نِهَايَةِ اليَومِ، وَجَدَ مَنصُورٌ صُرَّةً قُمَاشِيَّةً ثَقِيلَةً نَسِيَهَا شَيخٌ مُسَافِرٌ بِجَانِبِ مِيزَانِ النُّحَاسِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.HERITAGE_BRASS_LANTERN,
                    caption = "بَحثٌ تَحتَ ضَوءِ الفَانُوس",
                    text = "لَم يَفتَح مَنصُورٌ الصُّرَّةَ، بَل حَمَلَ فَانُوسَهُ النُّحَاسِيَّ وَخَرَجَ مَعَ البُومَةِ نُورَةَ يَسأَلُ خَانَاتِ المُسَافِرِينَ عَنِ الشَّيخِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.LANTERN_HONEST_RETURN,
                    caption = "لِقَاءٌ وَشُكرٌ كَبِير",
                    text = "عَثَرَ مَنصُورٌ عَلَى الشَّيخِ فِي الخَانِ القَرِيبِ وَسَلَّمَهُ الصُّرَّةَ كَامِلَةً، فَدَعَا لَهُ الشَّيخُ وَأَثنَى عَلَى أَمَانَتِهِ النَّبِيلَةِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "ثِقَةُ الجَمِيعِ بِالتَّاجِرِ الصَّادِق",
                    text = "انتَشَرَ خَبَرُ أَمَانَةِ مَنصُورٍ فِي المَدِينَةِ كُلِّهَا، فَأَصبَحَ النَّاسُ يَقصِدُونَ دُكَّانَهُ وَيَئتَمِنُونَهُ عَلَى أَغلَى بَضَائِعِهِم."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا وَجَدَ مَنصُورٌ بِجَانِبِ المِيزَان؟",
                    options = listOf("صُرَّةً نَسِيَهَا شَيخٌ مُسَافِر", "بِسَاطًا سِحرِيًّا", "قَبَّعَةً مُلَوَّنَة"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيْفَ تَصَرَّفَ مَنصُورٌ مَعَ الصُّرَّةِ؟",
                    options = listOf("بَحَثَ عَن صَاحِبِهَا وَأَعَادَهَا كَامِلَة", "أَخفَاهَا فِي الصُّندُوق", "أَنفَقَهَا فِي الحَفلَة"),
                    correctIndex = 0
                )
            )
        ),

        // 3. لغز الفانوس النحاسي (9-10 سنوات، 6 صفحات)
        Story(
            id = "story_heritage_brass_lantern_mystery",
            title = "لُغزُ الفَانُوسِ النُّحَاسِيِّ العَتِيق",
            subtitle = "مغامرة تاريخية ذكية لحل رموز منقوشة على فانوس قديم في مكتبة القصر",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.HERITAGE_TALES,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            moral = "العلم والقراءة هما المفتاح الحقيقي لفهم كنوز التراث",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.HERITAGE_BRASS_LANTERN,
                    caption = "نُقُوشٌ غَرِيبَةٌ عَلَى النُّحَاس",
                    text = "بَينَمَا كَانَت «لُبَانَةُ» تُسَاعِدُ أَمِينَ المَتحَفِ التُّرَاثِيِّ، لَمَحَت فَانُوسًا نُحَاسِيًّا مَنقُوشًا بِثَلَاثَةِ رُمُوزٍ لِلشَّمسِ وَالقَمَرِ وَالكِتَابِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SECRET_LIBRARY_HALL,
                    caption = "مَخطُوطَةُ الدَّلِيلِ الأَوَّل",
                    text = "بَحَثَت لُبَانَةُ مَعَ الثَّعلَبِ زَيدٍ فِي رُفُوفِ المَخطُوطَاتِ القَدِيمَةِ، فَوَجَدَا إِشَارَةً تَقُولُ: «مَن يَقرَأُ نُورَ العِلمِ يَصِلْ إِلَى القِسْمِ الأَعلَى»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.TIME_ANCIENT_CITADEL,
                    caption = "القَاعَةُ المُقَبَّبَةُ العَرِيقَة",
                    text = "صَعِدَت لُبَانَةُ السُّلَّمَ الحَجَرِيَّ نَحوَ القَاعَةِ المُقَبَّبَةِ فِي القَلعَةِ القَدِيمَةِ، حَيثُ تَتَسَلَّلُ أَشِعَّةُ الشَّمسِ مِن نَوَافِذَ مُلَوَّنَةٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.DESERT_OBSERVATORY,
                    caption = "الظِّلُّ يُشِيرُ إِلَى البَوَّابَة",
                    text = "وَضَعَت لُبَانَةُ الفَانُوسَ عَلَى القَاعِدَةِ المَرمَرِيَّةِ، فَانعَكَسَ الضَّوءُ عَبرَ الزُّجَاجِ لِيُشِيرَ إِلَى رَفِّ الحِكمَةِ الخَشَبِيِّ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.LANTERN_WISE_SEARCH,
                    caption = "خِزَانَةُ المَعَارِفِ المَخفِيَّة",
                    text = "فُتِحَتِ الخِزَانَةُ الصَّغِيرَةُ لِتَكشِفَ عَن دَفتَرِ قَصَصٍ مَكتُوبٍ بِخَطٍّ عَرَبِيٍّ جَمِيلٍ وَرُسُومٍ لِلفَلَكِ وَالنَّبَاتَاتِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "عَرضُ الكَنزِ العِلمِيِّ لِلأَطفَال",
                    text = "شَكَرَ أَمِينُ المَتحَفِ لُبَانَةَ عَلَى ذَكَائِهَا، وَأُتِيحَ الدَّفتَرُ التُّرَاثِيُّ لِجَمِيعِ الزُّوَّارِ لِيَتَعَلَّمُوا مِنهُ بِفَخرٍ وَبَهجَةٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا كَانَ مَنقُوشًا عَلَى الفَانُوسِ النُّحَاسِيِّ؟",
                    options = listOf("رُمُوزُ الشَّمسِ وَالقَمَرِ وَالكِتَاب", "صُورَةُ سَيَّارَةِ سِبَاق", "أَرقَامُ هَاتِفٍ حَدِيث"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الكَنزُ الَّذِي كَشَفَت عَنهُ الخِزَانَةُ الخَشَبِيَّة؟",
                    options = listOf("دَفتَرُ قَصَصٍ وَمَعَارِفَ تُرَاثِيَّة", "كِيسُ حَلوَى ذَائِبَة", "سَاعَةٌ مُتَوَقِّفَة"),
                    correctIndex = 0
                )
            )
        ),

        // 4. الصياد والسمكة الذهبية (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_heritage_fisherman_golden_fish",
            title = "الصَّيَّادُ الطَّيِّبُ وَالسَّمَكَةُ الذَّهَبِيَّة",
            subtitle = "حكاية شعبية جميلة تعلم القناعة والرفق بالبحر ومخلوقاته",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.HERITAGE_TALES,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.TURTLE,
            readingMinutes = 5,
            moral = "القناعة والرحمة تجعلان القلب غنياً وتنشران الخير حولنا",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ISLAND_BOAT,
                    caption = "قَارِبُ الصَّبَاحِ الهَادِئ",
                    text = "فِي قَريَةٍ مُطِلَّةٍ عَلَى الخَلِيجِ، خَرَجَ الصَّيَّادُ الطَّيِّبُ «سَالِمٌ» بِقَارِبِهِ الخَشَبِيِّ مَعَ الفَجرِ، وَكَانَ يَحفَظُ البَحرَ وَيَرعَاهُ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.HERITAGE_GOLD_FISH_SEA,
                    caption = "لَمعَةٌ ذَهَبِيَّةٌ فِي الشَّبَكَة",
                    text = "وَقَعَت فِي شَبَكَةِ سَالِمٍ سَمَكَةٌ صَغِيرَةٌ تَلمَعُ قُشُورُهَا كَالذَّهَبِ، فَأَطلَقَهَا سَالِمٌ بِلُطفٍ قَائِلًا: «عُودِي إِلَى عَائِلَتِكِ بِسَلَامٍ!»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SEA_CORAL_CITY,
                    caption = "شُكرُ مَمْلَكَةِ المَرجَان",
                    text = "فَرِحَتِ السَّمَكَةُ الذَّهَبِيَّةُ كَثِيرًا وَرَوَت لِجِيرَانِهَا فِي مَدِينَةِ المَرجَانِ عَن رَحمَةِ الصَّيَّادِ سَالِمٍ وَقَلبِهِ الكَبِيرِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SEA_PEARL_CAVE,
                    caption = "مُكَافَأَةُ اللُّؤلُؤَةِ البَيضَاء",
                    text = "فِي اليَومِ التَّالِي، قَفَزَتِ السَّمَكَةُ بِسَعَادَةٍ وَقَدَّمَت لِسَالِمٍ صَدَفَةً صَغِيرَةً تَحمِلُ لُؤلُؤَةً بَارِقَةً شُكرًا لِرِفقِهِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.VALUES_NEIGHBORHOOD_GARDEN,
                    caption = "خَيرٌ يَعُمُّ أَهلَ القَريَة",
                    text = "استَخدَمَ سَالِمٌ اللُّؤلُؤَةَ لِشِرَاءِ شِبَاكٍ جَدِيدَةٍ لِصَيَّادِي القَريَةِ الفُقَرَاءِ، فَعَاشَ الجَمِيعُ فِي خَيرٍ وَمَوَدَّةٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَعَلَ الصَّيَّادُ سَالِمٌ بِالسَّمَكَةِ الذَّهَبِيَّةِ؟",
                    options = listOf("أَطلَقَهَا إِلَى البَحرِ بِرِفق", "وَضَعَهَا فِي قَفَصٍ حَدِيدِي", "نَسِيَهَا عَلَى الرَّمل"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "فِيمَ استَخدَمَ سَالِمٌ هَدِيَّةَ اللُّؤلُؤَةِ؟",
                    options = listOf("مُسَاعَدَةِ صَيَّادِي القَريَةِ وَأَهلِهَا", "إِخفَائِهَا تَحتَ السَّرِير", "تَركِ الصَّيدِ إِلَى الأَبَد"),
                    correctIndex = 0
                )
            )
        )
    )
}
