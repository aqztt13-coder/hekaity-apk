package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object DinosaursPack {

    val all: List<Story> = listOf(
        // 1. الديناصور الصغير اللطيف (3-4 سنوات، 5 صفحات)
        Story(
            id = "story_dino_friendly_little",
            title = "الدِّينَاصُورُ الصَّغِيرُ اللَّطِيف",
            subtitle = "حكاية مرحة للأطفال الصغار عن ديناصور أخضر يحب المشاركة والابتسام",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.DINOSAURS,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.CAT,
            readingMinutes = 3,
            moral = "اللطف والابتسامة يصنعان أصدقاء في كل مكان",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.DINO_GREEN_VALLEY,
                    caption = "دِينَاصُورٌ صَغِيرٌ ضَاحِك",
                    text = "فِي وَادِي السَّرْخَسِ الأَخضَرِ، عَاشَ دِينَاصُورٌ صَغِيرٌ اسمُهُ «فَستُق»، لَهُ رَقَبَةٌ طَوِيلَةٌ وَابتِسَامَةٌ لَا تَغِيبُ عَن وَجهِهِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "فُطُورُ الأَورَاقِ الطَّازَجَة",
                    text = "كُلَّ صَبَاحٍ، يَقطِفُ فَستُق أَورَاقَ الشَّجَرِ العَالِيَةِ وَيُقَدِّمُهَا بِلُطفٍ لِأَصدِقَائِهِ السَّلَاحِفِ وَالأَرَانِبِ الصَّغِيرَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.DINO_COLORFUL_EGGS,
                    caption = "لِعْبَةُ الِاختِبَاء",
                    text = "عِندَ الظُّهرِ، تَخَبَّأَ فَستُق خَلفَ شُجَيرَةِ الزُّهُورِ، لَكِنَّ ذَيلَهُ الأَخضَرَ الطَّوِيلَ بَقِيَ يَلُوحُ فَضَحِكَ الجَمِيعُ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.ISLAND_WATERFALL,
                    caption = "رَذَاذُ الشَّلَّالِ البَارِد",
                    text = "ذَهَبَ الأَصدِقَاءُ إِلَى الشَّلَّالِ الصَّافِي، وَشَرِبُوا المَاءَ البَارِدَ وَتَرَاشُّوا بِالقَطَرَاتِ اللَّامِعَةِ بِمَرَحٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "عِنَاقُ الصَّدَاقَة",
                    text = "فِي المَسَاءِ، جَلَسَ فَستُق مَعَ القِطَّةِ مِيمي وَأَصدِقَاءِ الوَادِي، وَسَعِدَ لِأنَّهُ يَملِكُ أَجمَلَ قَلبٍ حَنُونٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا اسْمُ الدِّينَاصُورِ الصَّغِيرِ اللَّطِيفِ فِي القِصَّةِ؟",
                    options = listOf("فَستُق", "زُحَل", "غَيم"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا كَانَ يَقطِفُ فَستُق لِأَصدِقَائِهِ كُلَّ صَبَاحٍ؟",
                    options = listOf("أَورَاقَ الشَّجَرِ الطَّازَجَةَ", "أَحجَارًا صَلبَةً", "قِطَعَ ثَلجٍ"),
                    correctIndex = 0
                )
            )
        ),

        // 2. وادي البيض الملون (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_dino_colorful_egg_valley",
            title = "وَادِي البَيضِ المُلَوَّن",
            subtitle = "مغامرة لطيفة مع الأرنب لؤي لحماية عش الديناصورات الصغير",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.DINOSAURS,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "مسؤوليتنا تجاه المخلوقات الصغيرة تملأ عالمنا بالحب",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.DINO_COLORFUL_EGGS,
                    caption = "عُشُّ الأَلوَانِ الثَّلَاثَة",
                    text = "بَينَ أَعشَابِ الوَادِي الدَّافِئِ، عَثَرَ الأَرنَبُ لُؤَيّ عَلَى عُشٍّ نَاعِمٍ فِيهِ ثَلَاثُ بَيضَاتٍ كَبِيرَةٍ مُنَقَّطَةٍ بِالوَردِيِّ وَالأَصفَرِ وَالأَزرَقِ!"
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.DINO_GREEN_VALLEY,
                    caption = "رِحلَةُ البَحثِ عَنِ الأُمّ",
                    text = "أَدرَكَ لُؤَيّ أَنَّ العُشَّ تَدَحرَجَ قَلِيلًا بِفِعلِ النَّسِيمِ، فَبَقِيَ يَحرُسُهُ بِلُطفٍ بَينَمَا بَحَثَ عَنِ الدِّينَاصُورَةِ الأُمِّ فِي الوَادِي."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "تَدفِئَةُ العُشِّ بِالأَورَاق",
                    text = "غَطَّى لُؤَيّ البَيضَاتِ بِأَورَاقِ السَّرْخَسِ النَّاعِمَةِ حَتَّى تَظَلَّ دَافِئَةً وَآمِنَةً تَحتَ نَسَمَاتِ العَصرِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.DINO_TRICERATOPS_FRIEND,
                    caption = "لِقَاءٌ مَلِيءٌ بِالفَرَح",
                    text = "جَاءَتِ الدِّينَاصُورَةُ الأُمُّ تَبحَثُ بِقَلَقٍ، فَفَرِحَت كَثِيرًا عِندَمَا رَأَت عُشَّهَا سَلِيمًا وَشكَرَت لُؤَيّ عَلَى أَمَانَتِهِ وَرِعَايَتِهِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.ISLAND_RAINBOW_PARTY,
                    caption = "تَفَقُّسٌ سَعِيد",
                    text = "فِي الصَّبَاحِ التَّالِي، فَقَسَتِ البَيضَاتُ المُلَوَّنَةُ وَخَرَجَت ثَلَاثَةُ دِينَاصُورَاتٍ صَغِيرَةٍ تَلعَبُ حَولَ لُؤَيّ بِبَهجَةٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَم بَيضَةً مُلَوَّنَةً وَجَدَ لُؤَيّ فِي العُشِّ؟",
                    options = listOf("ثَلَاثُ بَيضَاتٍ", "عَشْرُ بَيضَاتٍ", "بَيضَةٌ وَاحِدَةٌ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "بِمَاذَا غَطَّى لُؤَيّ البَيضَاتِ لِتَبقَى دَافِئَةً؟",
                    options = listOf("بِأَورَاقِ السَّرْخَسِ النَّاعِمَةِ", "بِالرَّملِ البَارِد", "بِالصُّخُورِ الثَّقِيلَةِ"),
                    correctIndex = 0
                )
            )
        ),

        // 3. صديقي ترايسيراتوبس (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_dino_friend_triceratops",
            title = "صَدِيقِي تَرَايسِيرَاتُوبس الشُّجَاع",
            subtitle = "قصة صداقة وقوة ناعمة في مساعدة قطيع الديناصورات على عبور الممر",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.DINOSAURS,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.TURTLE,
            readingMinutes = 5,
            moral = "القوة الحقيقية تُستخدم لحماية الآخرين ومساعدتهم لا لإخافتهم",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.DINO_TRICERATOPS_FRIEND,
                    caption = "الثَّلَاثِيُّ القُرُونِ الحَنُون",
                    text = "كَانَ «تَرِي» دِينَاصُورَ تَرَايسِيرَاتُوبس صَغِيرًا ذَا ثَلَاثَةِ قُرُونٍ، لَكِنَّ أَصدِقَاءَهُ تَعَجَّبُوا مِن هُدُوئِهِ وَحُبِّهِ لِلْمُسَاعَدَةِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_RIVER_STONES,
                    caption = "صَخرَةٌ تَسُدُّ الطَّرِيق",
                    text = "بَعدَ مَطَرٍ غَزِيرٍ، سَقَطَت صَخرَةٌ كَبِيرَةٌ فَسَدَّتِ المَمَرَّ الضَّيِّقَ الَّذِي تَمُرُّ مِنهُ السُّلحَفَاةُ سَلمَى وَصِغَارُ الطُّيُورِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.DINO_GREEN_VALLEY,
                    caption = "قُوَّةٌ بِذَكَاء",
                    text = "اقْتَرَبَ تَرِي وَتَأَمَّلَ زَاوِيَةَ الصَّخرَةِ، ثُمَّ دَفَعَهَا بِجَبهَتِهِ القَوِيَّةِ وَبِتَوجِيهٍ ذَكِيٍّ مِن سَلمَى حَتَّى تَدَحرَجَت جَانِبًا بِأَمَانٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "انْفِتَاحُ المَمَرِّ الآمِن",
                    text = "عَبَرَت سَلمَى وَصِغَارُ الغَابَةِ المَمَرَّ بِسَلَامٍ وَهُم يَهتِفُونَ شَاكِرِينَ شَجَاعَةَ تَرِي وَتَخْطِيطَهُ السَّلِيمَ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "صَدَاقَةٌ لَا تُنسَى",
                    text = "فِي المَسَاءِ، تَشَارَكَ الجَمِيعُ نُزهَةً دَافِئَةً تَحتَ الأَشجَارِ، وَعَرَفَ تَرِي أَنَّ القُوَّةَ المَقرُونَةَ بِاللُّطفِ هِيَ أَجمَلُ صِفَاتِ البَطَلِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا الصِّفَةُ الجَمِيلَةُ الَّتِي تَمَيَّزَ بِهَا الدِّينَاصُورُ تَرِي؟",
                    options = listOf("استِخدَامُ قُوَّتِهِ فِي مُسَاعَدَةِ الآخَرِينَ بِلُطفٍ", "إِخَافَةُ الجِيرَان", "إِغلَاقُ المَمَرِّ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا أَزَاحَ تَرِي مِن طَرِيقِ الأَصدِقَاءِ؟",
                    options = listOf("صَخرَةً كَبِيرَةً سَدَّتِ المَمَرَّ", "سَحَابَةً بَيضَاءَ", "قَارِبًا خَشَبِيًّا"),
                    correctIndex = 0
                )
            )
        ),

        // 4. سباق الديناصورات (9-10 سنوات، 6 صفحات)
        Story(
            id = "story_dino_great_race",
            title = "سِبَاقُ الدِّينَاصُورَاتِ الكَبِير",
            subtitle = "منافسة شريفة في الوادي الأحمر تثبت أن الروح الرياضية أهم من الكأس",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.DINOSAURS,
            accent = StoryAccent.SUNNY_YELLOW,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            moral = "الروح الرياضية ومساعدة المنافس وقت الشدة أعظم فوز",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.DINO_RACING_TRACK,
                    caption = "بِدَايَةُ السِّبَاقِ السَّنَوِيّ",
                    text = "اجتَمَعَ الثَّعلَبُ المُستَكشِفُ زَيد مَعَ أَصدِقَائِهِ الدِّينَاصُورَاتِ السَّرِيعَةِ فِي الوَادِي الذَّهَبِيِّ لِبدءِ سِبَاقِ الرَّبِيعِ الكَبِيرِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.DINO_GREEN_VALLEY,
                    caption = "انطِلَاقَةٌ قَوِيَّة",
                    text = "عِندَ صَافِرَةِ البِدَايَةِ، انطَلَقَ المُتَسَابِقُونَ عَبرَ مُنحَنَى السَّرْخَسِ، وَتَقَدَّمَ الدِّينَاصُورُ السَّرِيعُ «بَرق» بِثِقَةٍ وَتَنظِيمٍ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_RIVER_STONES,
                    caption = "عَقَبَةُ الوَحْلِ الزَّلِق",
                    text = "بِالقُربِ مِنَ الجَدوَلِ، انزَلَقَ دِينَاصُورٌ صَغِيرٌ وَعَلِقَت قَدَمُهُ بَينَ الجُذُورِ الطَّرِيَّةِ! رَآهُ «بَرق» رَغمَ تَقَدُّمِهِ فِي الصَّدَارَةِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "مَوقِفٌ أَغلَى مِنَ الكَأس",
                    text = "تَوَقَّفَ بَرق عَنِ الرَّكضِ دُونَ تَرَدُّدٍ، وَعَادَ بِمُسَاعَدَةِ زَيد لِسَحبِ صَدِيقِهِ بِأَمَانٍ وَالِاطمِئنَانِ عَلَى سَلَامَتِهِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.DINO_TRICERATOPS_FRIEND,
                    caption = "خَطُّ النِّهَايَةِ مَعًا",
                    text = "جَرَى بَرق وَصَدِيقُهُ جَنبًا إِلَى جَنبٍ حَتَّى وَصَلَا إِلَى خَطِّ النِّهَايَةِ وَسطَ تَصفِيقِ كُلِّ دِينَاصُورَاتِ الوَادِي."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "وِسَامُ الرُّوحِ الرِّيَاضِيَّة",
                    text = "مَنَحَتِ اللَّجنَةُ بَرق وِسَامَ «بَطَلِ الشَّهَامَةِ»، لِأنَّ الفَوزَ الحَقِيقِيَّ يَكُونُ حِينَ نَرتَقِي بِقُلُوبِنَا قَبلَ أَقدَامِنَا."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَعَلَ بَرق عِندَمَا رَأَى مُنَافِسَهُ يَعْلَقُ بَينَ الجُذُورِ؟",
                    options = listOf("تَوَقَّفَ وَعَادَ لِمُسَاعَدَتِهِ بِأَمَانٍ", "تَركَهُ وَأَكمَلَ الرَّكضَ ضَاحِكًا", "أَغلَقَ عَينَيهِ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الوِسَامُ الَّذِي نَالَهُ بَرق فِي نِهَايَةِ السِّبَاقِ؟",
                    options = listOf("وِسَامُ بَطَلِ الشَّهَامَةِ وَالرُّوحِ الرِّيَاضِيَّة", "خَرِيطَةُ المَغَارَة", "تَذكِرَةُ القِطَار"),
                    correctIndex = 0
                )
            )
        )
    )
}
