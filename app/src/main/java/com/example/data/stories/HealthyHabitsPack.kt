package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object HealthyHabitsPack {

    val all: List<Story> = listOf(
        // 1. بطل تنظيف الأسنان (3-4 سنوات، 5 صفحات)
        Story(
            id = "story_habits_toothbrushing_hero",
            title = "بَطَلُ تَنظِيفِ الأَسنَان",
            subtitle = "حكاية ممتعة تشجع الصغار على تفريش أسنانهم صباحاً ومساءً",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.HEALTHY_HABITS,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.CAT,
            readingMinutes = 3,
            moral = "تفريش الأسنان مرتين كل يوم يحفظ ابتسامتنا قوية ولامعة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BEDTIME_WINDOW,
                    caption = "صَبَاحٌ مُشرِقٌ وَابتِسَامَةٌ جَمِيلَة",
                    text = "استَيقَظَ «تَامِرُ» مَعَ شُرُوقِ الشَّمسِ، فَنَظَرَت إِلَيهِ القِطَّةُ مِيمي وَقَالَت: «هَيَّا يَا بَطَلُ نُوقِظُ أَسنَانَنَا بِالنَّظَافَةِ!»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.HABIT_BRUSH_SPARKLE,
                    caption = "الفُرشَاةُ الصَّدِيقَةُ وَالرَّغوَةُ المُنَعِّشَة",
                    text = "أَمسَكَ تَامِرُ بِفُرشَاتِهِ الزَّرقَاءِ وَقَلِيلٍ مِنَ المَعجُونِ، وَبَدَأَ يُحَرِّكُهَا بِلُطفٍ أَعلَى وَأَسفَلَ كَرَقصَةِ الحَلَزُونِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.HABIT_SOAP_BUBBLES,
                    caption = "مَضمَضَةٌ وَانتِعَاش",
                    text = "طَارَت فُقَّاعَاتُ النَّعنَاعِ البَارِدَةِ وَمَضْمَضَ تَامِرُ فَمَهُ بِالمَاءِ النَّقِيِّ، فَشَعَرَ بِانتِعَاشٍ كَبِيرٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.HABIT_COLORFUL_FRUITS,
                    caption = "تُفَّاحَةٌ مُقَرمِشَةٌ قَوِيَّة",
                    text = "عِندَ الفُطُورِ، أَكَلَ تَامِرُ تُفَّاحَةً حَمرَاءَ لَذِيذَةً بِأَسنَانِهِ النَّظِيفَةِ القَوِيَّةِ دُونَ أَيِّ أَلَمٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BEDTIME_SWEET_DREAMS,
                    caption = "قَبلَ النَّومِ مَرَّةً أُخرَى",
                    text = "فِي المَسَاءِ، لَم يَنسَ تَامِرُ فُرشَاتَهُ قَبلَ النَّومِ، فَنَامَ سَعِيدًا بِابتِسَامَةٍ تَلمَعُ كَالنُّجُومِ!"
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَتَى يُنَظِّفُ تَامِرُ أَسنَانَهُ بِالفُرشَاةِ؟",
                    options = listOf("فِي الصَّبَاحِ وَقَبلَ النَّومِ مَسَاءً", "مَرَّةً وَاحِدَةً فِي السَّنَة", "فِي الصَّيفِ فَقَط"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الفَاكِهَةُ الَّتِي أَكَلَهَا تَامِرُ بِأَسنَانِهِ القَوِيَّةِ؟",
                    options = listOf("تُفَّاحَةً حَمرَاءَ مُقَرمِشَة", "كَعكَةً مِنَ الرَّمل", "حَجَرًا مَلَوَّنًا"),
                    correctIndex = 0
                )
            )
        ),

        // 2. مغامرة الفواكه الملونة (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_habits_colorful_fruits_adventure",
            title = "مُغَامَرَةُ الفَوَاكِهِ المُلَوَّنَة",
            subtitle = "رحلة مبهجة في بستان الألوان تكتشف فيه فوائد كل فاكهة للجسم",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.HEALTHY_HABITS,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "الفواكه والخضروات الملونة تمنحنا الطاقة والنشاط والصحة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.HABIT_COLORFUL_FRUITS,
                    caption = "سَلَّةُ الأَلوَانِ الطَّازَجَة",
                    text = "حَضَّرَت أُمُّ «هَنَاءَ» سَلَّةً تَتَلَأْلَأُ بِالتُّفَّاحِ الأَحمَرِ وَالبُرتُقَالِ وَالمَوزِ الأَصفَرِ وَالعِنَبِ الأَخضَرِ، وَقَالَت: «كُلُّ لَونٍ فِيهِ قُوَّةٌ خَاصَّةٌ!»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "نُزهَةٌ فِي بُستَانِ الشَّمس",
                    text = "ذَهَبَت هَنَاءُ مَعَ الأَرنَبِ لُؤَيٍّ إِلَى البُستَانِ، وَهِيَ تَسأَلُ بِحَمَاسٍ: «مَا سِرُّ كُلِّ فَاكِهَةٍ يَا لُؤَيُّ؟»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.NATURE_SEED_SPROUT,
                    caption = "جُذُورٌ تَشرَبُ المَاءَ وَالشَّمس",
                    text = "تَعَرَّفَت هَنَاءُ أَنَّ الفَوَاكِهَ تَنمُو بِالشَّمسِ وَالمَاءِ العَذبِ لِتَمتَلِئَ بِالفِيتَامِينَاتِ الَّتِي تَحمِي أَجسَامَنَا."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.ANIMAL_MEADOW_RACE,
                    caption = "طَاقَةٌ لِلجَريِ وَاللَّعِب",
                    text = "بَعدَ تَنَاوُلِ مَوزَةٍ وَشَرِيحَةِ بُرتُقَالٍ، رَكَضَت هَنَاءُ مَعَ أَصدِقَائِهَا فِي السِّبَاقِ بِنَشَاطٍ عَجِيبٍ دُونَ تَعَبٍ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "مَائِدَةُ الصِّحَّةِ وَالفَرَح",
                    text = "صَنَعَت هَنَاءُ طَبَقَ قَوسِ قُزَحٍ مِنَ الفَوَاكِهِ المُلَوَّنَةِ، وَتَقَاسَمَتهُ مَعَ أَصدِقَائِهَا فِي نُزهَةٍ مَلِيئَةٍ بِالضَّحِكِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا تَمنَحُنَا الفَوَاكِهُ المُلَوَّنَةُ وَالطَّازَجَةُ؟",
                    options = listOf("الفِيتَامِينَاتِ وَالنَّشَاطَ وَالصِّحَّة", "النُّعَاسَ وَالكَسَل", "أَلَمَ البَطن"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا صَنَعَت هَنَاءُ لِأَصدِقَائِهَا فِي نِهَايَةِ الرِّحلَةِ؟",
                    options = listOf("طَبَقَ قَوسِ قُزَحٍ مِنَ الفَوَاكِه", "حَسَاءً مِنَ الأَورَاقِ الجَافَّة", "لُعبَةً مِنَ الطِّين"),
                    correctIndex = 0
                )
            )
        ),

        // 3. سر النوم المبكر (3-4 سنوات، 5 صفحات)
        Story(
            id = "story_habits_early_sleep_secret",
            title = "سِرُّ النَّومِ المُبَكِّرِ وَالنَّشَاط",
            subtitle = "قصة لطيفة توضح للصغار لماذا يحتاج الجسم إلى نوم هادئ مبكر",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.HEALTHY_HABITS,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.BEAR,
            readingMinutes = 3,
            moral = "النوم المبكر يجدد طاقتنا ويجعل صباحنا مليئاً بالنشاط",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BEDTIME_STAR_COUNTING,
                    caption = "المَسَاءُ يُنَادِي الصِّغَار",
                    text = "غَابَتِ الشَّمسُ بِلُطفٍ وَظَهَرَتِ النُّجُومُ السَّعِيدَةُ، فَتَثَاءَبَ الدُّبُّ كُوكُو قَائِلًا لِصَدِيقِهِ «عُمَرَ»: «وَقْتُ الرَّاحَةِ قَدِ اقتَرَبَ!»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.HABIT_BRUSH_SPARKLE,
                    caption = "استِعدَادٌ سَرِيعٌ وَنَظِيف",
                    text = "ارتَدَى عُمَرُ مَلَابِسَ النَّومِ المُرِيحَةَ وَفَرَّشَ أَسنَانَهُ، ثُمَّ قَرَأَ قِصَّةً قَصِيرَةً هَادِئَةً قَبلَ إِطفَاءِ النُّورِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BEDTIME_MAGIC_PILLOW,
                    caption = "وَسَادَةُ الرَّاحَةِ الدَّافِئَة",
                    text = "أَغمَضَ عُمَرُ عَينَيهِ بَاكِرًا عَلَى وِسَادَتِهِ النَّاعِمَةِ، وَبَدَأَ جِسمُهُ الصَّغِيرُ يَنمُو وَيَجمَعُ طَاقَةَ الغَدِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.INVENTOR_FLYING_BIKE,
                    caption = "صَبَاحٌ مُتَأَلِّقٌ بِالحَيَوِيَّة",
                    text = "عِندَمَا أَشرَقَ الصَّبَاحُ، قَفَزَ عُمَرُ نَشِيطًا مُبتَسِمًا وَذَهَبَ إِلَى الحَدِيقَةِ لِيَرْكَبَ دَرَّاجَتَهُ بِقُوَّةٍ وَسُرُورٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.VALUES_ART_CLASS,
                    caption = "تَركِيزٌ وَإِبدَاعٌ فِي الرَّوضَة",
                    text = "فِي الرَّوضَةِ، رَسَمَ عُمَرُ أَجمَلَ لَوحَةٍ وَحَفِظَ نَشِيدَ الصَّبَاحِ بِسُرعَةٍ، فَعَرَفَ أَنَّ النَّومَ المُبَكِّرَ هُوَ سِرُّ الأَبطَالِ!"
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا يَحدُثُ لِجِسمِنَا عِندَمَا نَنَامُ مُبَكِّرًا؟",
                    options = listOf("يَنمُو وَيُجَدِّدُ طَاقَتَهُ لِلغَد", "يَصِيرُ جَائِعًا فَوْرًا", "يَنسَى كُلَّ الأَلوَان"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيْفَ استَيقَظَ عُمَرُ فِي الصَّبَاحِ التَّالِي؟",
                    options = listOf("نَشِيطًا وَمُبتَسِمًا لِلَّعِبِ وَالرَّسم", "مُتعَبًا وَيُرِيدُ البُكَاء", "غَاضِبًا مِنَ الشَّمس"),
                    correctIndex = 0
                )
            )
        ),

        // 4. النظافة تصنع الأبطال (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_habits_cleanliness_makes_heroes",
            title = "النَّظَافَةُ تَصنَعُ الأَبطَالَ",
            subtitle = "قصة ممتعة عن غسل اليدين وترتيب الغرفة لحماية صحتنا وإسعاد بيتنا",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.HEALTHY_HABITS,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.TURTLE,
            readingMinutes = 4,
            moral = "غسل اليدين وترتيب المكان يحميان صحتنا وينشران الجمال",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.VALUES_NEIGHBORHOOD_GARDEN,
                    caption = "لَعِبٌ مُمْتِعٌ فِي الحَدِيقَة",
                    text = "بَعدَ جَولَةٍ جَمِيلَةٍ فِي الحَدِيقَةِ مَعَ السُّلحُفَاةِ سَلمَى، عَادَ «زِيَادٌ» إِلَى البَيتِ وَيَدَاهُ مُلَطَّخَتَانِ بِالتُّرَابِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.HABIT_SOAP_BUBBLES,
                    caption = "مَعرَكَةُ الصَّابُونِ وَالفُقَّاعَات",
                    text = "فَتَحَ زِيَادٌ الصُّنبُورَ وَفَرَكَ يَدَيهِ بِالصَّابُونِ عِشرِينَ ثَانِيَةً، فَطَارَدَتِ الفُقَّاعَاتُ الجَرَاثِيمَ الصَّغِيرَةَ بَعِيدًا!"
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.NATURE_WATER_CYCLE,
                    caption = "تَرشِيدُ المَاءِ بَعدَ الغَسل",
                    text = "أَغلَقَ زِيَادٌ الصُّنبُورَ جَيِّدًا وَجَفَّفَ يَدَيهِ بِمِنشَفَةٍ نَظِيفَةٍ قَائِلًا: «نَظَافَتِي مُهِمَّةٌ، وَحِفظُ المَاءِ مُهِمٌّ أَيضًا!»."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_TREEHOUSE,
                    caption = "تَرتِيبُ الأَلعَابِ وَالغُرفَة",
                    text = "أَعَادَ زِيَادٌ مُكَعَّبَاتِهِ وَكُتُبَهُ إِلَى أَمَاكِنِهَا المُخَصَّصَةِ، فَصَارَت غُرفَتُهُ وَاسِعَةً وَمُرِيحَةً وَجَمِيلَةً."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.HABIT_COLORFUL_FRUITS,
                    caption = "وِسَامُ البَطَلِ النَّظِيف",
                    text = "تَنَاوَلَ زِيَادٌ غَدَاءَهُ الصِّحِّيَّ بِيَدَينِ نَظِيفَتَينِ، وَعَلَّقَت لَهُ أُمُّهُ شَارَةَ «البَطَلِ النَّظِيفِ» بِفَخرٍ!"
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَعَلَ زِيَادٌ بَعدَ العَودَةِ مِنَ اللَّعِبِ فِي الحَدِيقَةِ؟",
                    options = listOf("غَسَلَ يَدَيهِ بِالمَاءِ وَالصَّابُون", "نَامَ بِمَلَابِسِهِ المُتَّسِخَة", "لَمَسَ الطَّعَامَ دُونَ غَسلٍ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "لِمَاذَا أَغلَقَ زِيَادٌ الصُّنبُورَ جَيِّدًا بَعدَ الانتِهَاءِ؟",
                    options = listOf("لِكَي يُحَافِظَ عَلَى المَاءِ وَلَا يُسرِف", "لِأَنَّهُ يَخَافُ مِنَ الفُقَّاعَات", "لِكَي تَنقَطِعَ الكَهرَبَاء"),
                    correctIndex = 0
                )
            )
        )
    )
}
