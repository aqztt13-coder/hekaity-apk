package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object ScienceAndNaturePack {

    val all: List<Story> = listOf(
        // 5. رحلة قطرة الماء (3-4 سنوات، 5 صفحات)
        Story(
            id = "story_nature_water_drop_journey",
            title = "رِحلَةُ قَطرَةِ المَاءِ السَّعِيدَة",
            subtitle = "حكاية بسيطة ومبهجة للأطفال الصغار تشرح دورة الماء في الطبيعة",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.SCIENCE_NATURE,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.CAT,
            readingMinutes = 3,
            moral = "كل قطرة ماء نعمة غالية تسقي الأرض وتحيي النباتات",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ISLAND_BOAT,
                    caption = "فِي البَحرِ الصَّافِي",
                    text = "كَانَت «قَطُّورَةُ» قَطرَةَ مَاءٍ صَغِيرَةً تَسبَحُ بِفَرَحٍ فِي البَحرِ الأَزرَقِ، وَتَلعَبُ مَعَ القِطَّةِ مِيمي عِندَ الشَّاطِئِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.NATURE_WATER_CYCLE,
                    caption = "صُعُودٌ خَفِيفٌ مَعَ الشَّمس",
                    text = "أَرسَلَتِ الشَّمسُ أَشِعَّتَهَا الدَّافِئَةَ، فَخَفَّ وَزنُ قَطُّورَةَ وَتَحَوَّلَت إِلَى بُخَارٍ لَطِيفٍ يَصعَدُ نَحوَ السَّمَاءِ!"
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BALLOON_CLOUDS,
                    caption = "غَيمَةٌ بَيضَاءُ نَاعِمَة",
                    text = "فِي الأَعلَى، بَرَدَ الهَوَاءُ قَلِيلًا فَاجتَمَعَت قَطُّورَةُ مَعَ أَخَوَاتِهَا وَشَكَّلَت غَيمَةً بَيضَاءَ جَمِيلَةً كَالقُطنِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.NATURE_SEED_SPROUT,
                    caption = "مَطَرُ الخَيرِ لِلزُّهُور",
                    text = "سَقَطَت قَطُّورَةُ قَطرَةَ مَطَرٍ عَذبَةً عَلَى حَدِيقَةٍ عَطشَى، فَسَقَتِ الوُرُودَ وَالأَشجَارَ الخَضرَاءَ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.ISLAND_WATERFALL,
                    caption = "العَودَةُ إِلَى النَّهرِ وَالبَحر",
                    text = "جَرَت قَطُّورَةُ مَعَ النَّهرِ الضَّاحِكِ لِتَعُودَ إِلَى البَحرِ الكَبِيرِ، وَتَستَعِدَّ لِرِحلَةِ الخَيرِ مِن جَدِيدٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَيفَ صَعِدَت قَطرَةُ المَاءِ إِلَى السَّمَاءِ؟",
                    options = listOf("تَحَوَّلَت إِلَى بُخَارٍ خَفِيفٍ بِدِفءِ الشَّمسِ", "رَكِبَت حَافِلَةً حَمرَاء", "طَارَت بِوَرَقَةٍ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا فَعَلَت قَطُّورَةُ عِندَمَا نَزَلَت مَطَرًا؟",
                    options = listOf("سَقَتِ الوُرُودَ وَالأَشجَارَ", "جَفَّفَتِ النَّهرَ", "أَغلَقَتِ النَّوَافِذ"),
                    correctIndex = 0
                )
            )
        ),

        // 6. لماذا يتلون قوس قزح؟ (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_nature_why_rainbow_colors",
            title = "لِمَاذَا يَتَلَوَّنُ قَوسُ قُزَح؟",
            subtitle = "اكتشاف علمي ممتع مع الأرنب لؤي عن سر الألوان السبعة في ضوء الشمس",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.SCIENCE_NATURE,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "التأمل في ظواهر الطبيعة يكشف جمال القوانين العلمية",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BALLOON_RAINBOW_STORM,
                    caption = "سُؤَالٌ بَعدَ المَطَر",
                    text = "تَوَقَّفَ المَطَرُ الخَفِيفُ وَظَهَرَتِ الشَّمسُ الدَّافِئَةُ، فَرَأَى الأَرنَبُ لُؤَيّ قَوسًا زَاهِيًا فِي السَّمَاءِ وَتَسَاءَلَ: «مِن أَينَ جَاءَت هَذِهِ الأَلوَانُ؟»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.NATURE_RAINBOW_PRISM,
                    caption = "سِرُّ القَطرَةِ المُرَشِّحَة",
                    text = "أَحضَرَتِ البُومَةُ نُورَةُ مَنشُورًا زُجَاجِيًّا صَغِيرًا، وَوَقَفَت فِي ضَوءِ الشَّمسِ لِتُرِيَ لُؤَيّ كَيفَ يَنقَسِمُ الضَّوءُ الأَبيَضُ إِلَى أَلوَانٍ جَمِيلَةٍ!"
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.NATURE_WATER_CYCLE,
                    caption = "مَرَايَا السَّمَاءِ الصَّغِيرَة",
                    text = "شَرَحَت نُورَةُ: «كُلُّ قَطرَةِ مَطَرٍ عَالِقَةٍ فِي الهَوَاءِ تَعمَلُ كَمَنشُورٍ صَغِيرٍ يَعكِسُ ضَوءَ الشَّمسِ وَيُظهِرُ أَلوَانَهُ السَّبعَةَ!»."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.ISLAND_COLOR_FLOWERS,
                    caption = "تَرتِيبُ الأَلوَانِ البَدِيع",
                    text = "عَدَّ لُؤَيّ الأَلوَانَ بِسَعَادَةٍ: الأَحمَرَ، فَالْبُرتُقَالِيَّ، فَالْأَصفَرَ، فَالْأَخضَرَ، فَالْأَزرَقَ، فَالنِّيلِيَّ، وَالبَنَفسَجِيَّ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.ISLAND_RAINBOW_PARTY,
                    caption = "لَوحَةُ الطَّبِيعَةِ السَّاحِرَة",
                    text = "رَسَمَ لُؤَيّ قَوسَ قُزَحٍ فِي دَفتَرِهِ وَأَيقَنَ أَنَّ ضَوءَ الشَّمسِ يَحملُ فِي دَاخِلِهِ كُلَّ أَلوَانِ البَهجَةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا الشَّيئَانِ الَّلذَانِ يَصنَعَانِ قَوسَ قُزَحٍ فِي السَّمَاءِ؟",
                    options = listOf("ضَوءُ الشَّمسِ وَقَطَرَاتُ المَطَرِ", "الرِّيحُ وَالرَّملُ", "اللَّيلُ وَالثَّلج"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَم عَدَدُ أَلوَانِ قَوسِ قُزَحٍ الَّتِي عَدَّهَا لُؤَيّ؟",
                    options = listOf("سَبعَةُ أَلوَانٍ", "لَونَانِ فَقَط", "عِشرُونَ لَونًا"),
                    correctIndex = 0
                )
            )
        ),

        // 7. سر النحلة النشيطة (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_nature_busy_bee_secret",
            title = "سِرُّ النَّحلَةِ النَّشِيطَة",
            subtitle = "كيف تساعد النحلة الصغيرة الأشجار والزهور في إنتاج الفواكه والعسل",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.SCIENCE_NATURE,
            accent = StoryAccent.SUNNY_YELLOW,
            mascot = MascotType.TURTLE,
            readingMinutes = 4,
            moral = "الكائنات الصغيرة تؤدي أدواراً عظيمة تحفظ توازن الطبيعة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ANIMAL_BEE_HIVE,
                    caption = "رِحلَةٌ بَينَ البَتَلَات",
                    text = "رَاقَبَتِ السُّلحَفَاةُ سَلمَى نَحلَةً تَطِيرُ مِن زَهرَةِ تُفَّاحٍ إِلَى أُخرَى، فَسَأَلَتهَا: «لِمَاذَا تَزُورِينَ كُلَّ هَذِهِ الأَزهَارِ يَا صَدِيقَتِي؟»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.ISLAND_COLOR_FLOWERS,
                    caption = "غُبَارُ اللِّقَاحِ الذَّهَبِيّ",
                    text = "أَجَابَتِ النَّحلَةُ: «أَنا أَشرَبُ الرَّحِيقَ الحُلوَ، وَفِي الوَقتِ نَفسِهِ تَنقُلُ أَقدَامِي حُبُوبَ اللِّقَاحِ مِن زَهرَةٍ إِلَى زَهرَةٍ!»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.NATURE_SEED_SPROUT,
                    caption = "سِرُّ نُمُوِّ الثِّمَار",
                    text = "دُهِشَت سَلمَى حِينَ عَلِمَت أَنَّ نَقلَ حُبُوبِ اللِّقَاحِ هُوَ مَا يُسَاعِدُ أَزهَارَ الأَشجَارِ عَلَى التَّحَوُّلِ إِلَى تُفَّاحٍ وَفَرَاوِلَةَ لَذِيذَةٍ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "رَقصَةُ النَّحلِ العَجِيبَة",
                    text = "كَمَا شَاهَدَت سَلمَى النَّحلَةَ تَرقُصُ فِي الهَوَاءِ دَوَائِرَ صَغِيرَةً لِتُخبِرَ أَخَوَاتِهَا عَن مَكَانِ أَجمَلِ حُقُولِ الزُّهُورِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "شُكرًا يَا حَارِسَةَ البُسْتَان",
                    text = "قَدَّمَت سَلمَى وَأَصدِقَاؤُهَا زُهُورًا جَدِيدَةً لِلمَرجِ، وَأَدرَكُوا أَنَّ النَّحلَةَ النَّشِيطَةَ صَدِيقَةٌ مَخلِصَةٌ لِلْطَّبِيعَةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا تَنقُلُ النَّحلَةُ بَينَ الأَزهَارِ لِتَنمُوَ الثِّمَارُ؟",
                    options = listOf("حُبُوبَ اللِّقَاحِ", "حِجَارَةَ النَّهرِ", "رِمَالَ الشَّاطِئِ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "لِمَاذَا تَرقُصُ النَّحلَةُ رَقصَتَهَا الدَّائِرِيَّةَ؟",
                    options = listOf("لِتَدُلَّ أَخَوَاتِهَا عَلَى مَكَانِ الزُّهُورِ", "لِأَنَّهَا نَسِيَتِ الطَّرِيق", "لِكَي تَنَام"),
                    correctIndex = 0
                )
            )
        ),

        // 8. البذرة التي أصبحت شجرة (7-8 سنوات، 6 صفحات)
        Story(
            id = "story_nature_seed_to_tree",
            title = "البَذْرَةُ الَّتِي أَصبَحَت شَجَرَةً عِملَاقَة",
            subtitle = "قصة صبر ونمو تحكي كيف تتحول بذرة صغيرة إلى مأوى أخضر للطيور",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.SCIENCE_NATURE,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.BEAR,
            readingMinutes = 5,
            moral = "النمو العظيم يحتاج إلى الصبر والرعاية المستمرة يوماً بعد يوم",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.VALUES_NEIGHBORHOOD_GARDEN,
                    caption = "زِرَاعَةُ الأَمَل",
                    text = "وَضَعَ الدُّبُّ كُوكُو بَذْرَةَ لَوزٍ صَغِيرَةً فِي تُربَةٍ غَنِيَّةٍ وَنَاعِمَةٍ، وَسَقَاهَا بِحُبٍّ وَهُوَ يَنتَظِرُ رُؤيَةَ بُرعُمِهَا الأَوَّلِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.NATURE_SEED_SPROUT,
                    caption = "جُذُورٌ تَحتَ الأَرض",
                    text = "فِي الأَيَّامِ الأُولَى لَم يَظهَر شَيءٌ فِوقَ التُّرَابِ، لَكِنَّ البَذْرَةَ كَانَت تَمُدُّ جُذُورًا قَوِيَّةً تَحتَ الأَرضِ لِتَمتَصَّ المَاءَ وَالمَعَادِنَ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.NATURE_WATER_CYCLE,
                    caption = "ضَوءُ الشَّمسِ وَالْغِذَاء",
                    text = "بَعدَ أُسبُوعَينِ، خَرَجَت سَاقٌ خَضرَاءُ رَقِيقَةٌ تَحْمِلُ وَرَقَتَينِ صَغِيرَتَينِ تَصنَعَانِ الغِذَاءَ مِن ضَوءِ الشَّمسِ وَالهَوَاءِ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "نُمُوٌّ مَعَ الفُصُول",
                    text = "مَرَّتِ الفُصُولُ وَكُوكُو يَعتَنِي بِهَا، فَتَحَوَّلَتِ السَّاقُ إِلَى جِذعٍ صُلْبٍ وَتَفَرَّعَت مِنهُ الأَغصَانُ الكَثِيفَةُ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_TALKING_TREE,
                    caption = "بَيتٌ لِلطُّيُورِ وَالظِّلّ",
                    text = "أَزهَرَتِ الشَّجَرَةُ بِأَلوَانٍ بَيضَاءَ جَمِيلَةٍ، وَبَنَتِ العَصَافِيرُ أَعشَاشَهَا الدَّافِئَةَ بَينَ أَغصَانِهَا القَوِيَّةِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "ثِمَارُ الصَّبرِ الطَّيِّب",
                    text = "جَلَسَ كُوكُو مَعَ أَصدِقَائِهِ تَحتَ ظِلِّ الشَّجَرَةِ الَّتِي زَرَعَهَا، وَتَذَكَّرَ أَنَّ كُلَّ إِنجَازٍ كَبِيرٍ يَبدَأُ بِبَذْرَةِ صَبرٍ صَغِيرَةٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا كَانَت تَفعَلُ البَذْرَةُ قَبلَ أَن تَظهَرَ فِوقَ الأَرضِ؟",
                    options = listOf("تَمُدُّ جُذُورًا تَحتَ الأَرضِ لِتَمتَصَّ المَاءَ", "تَنَامُ دُونَ حَرَكَة", "تَطِيرُ فِي الهَوَاء"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "بِمَاذَا تَصنَعُ الأَورَاقُ الخَضرَاءُ غِذَاءَ الشَّجَرَةِ؟",
                    options = listOf("بِضَوءِ الشَّمسِ وَالمَاءِ وَالهَوَاء", "بِاللُّعَبِ البَلَاستِيكِيَّةِ", "بِالأَلوَانِ المَائِيَّةِ"),
                    correctIndex = 0
                )
            )
        )
    )
}
