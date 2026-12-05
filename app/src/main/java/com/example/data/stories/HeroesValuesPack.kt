package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object HeroesValuesPack {

    val all: List<Story> = listOf(
        // 5. سر الصدق (5-6 سنوات، 5 صفحات - الأمانة والصدق)
        Story(
            id = "story_values_secret_of_honesty",
            title = "سِرُّ الصِّدقِ فِي المَرسَم",
            subtitle = "درس جميل عن الشجاعة في قول الحقيقة والاعتذار بلطف",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.HEROES_VALUES,
            accent = StoryAccent.SUNNY_YELLOW,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "قول الصدق يمنحنا الشجاعة ويكسبنا ثقة الجميع",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.VALUES_ART_CLASS,
                    caption = "حِصَّةُ الرَّسمِ المُلَوَّنَة",
                    text = "فِي المَرسَمِ، رَسَمَ الأَرنَبُ لُؤَيّ شَمسًا مُشرِقَةً بَينَمَا كَانَتِ القِطَّةُ مِيمي تَرسُمُ حَدِيقَةَ زُهُورٍ رَائِعَةً لِلمَعرِضِ المَدرَسِيِّ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.ISLAND_COLOR_FLOWERS,
                    caption = "حَادِثٌ غَيرُ مَقصُود",
                    text = "عِندَمَا استَدَارَ لُؤَيّ لِيَلتَقِطَ المِمحَاةَ، انْسَكَبَت عُلبَةُ المَاءِ المُلَوَّنِ بِالْخَطَأِ عَلَى طَرفِ لَوحَةِ مِيمي! فَشَعَرَ لُؤَيّ بِالحَيرَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.LANTERN_LOST_POUCH,
                    caption = "قَرَارُ الشَّجَاعَة",
                    text = "فَكَّرَ لُؤَيّ قَلِيلًا: هَل يَصمُتُ أَم يَقُولُ الحَقِيقَةَ؟ تَذَكَّرَ أَنَّ الصِّدقَ صِفَةُ الأَبطَالِ، فَاقْتَرَبَ مِن مِيمي وَالمُعَلِّمَةِ وَاعتَذَرَ بِصِدقٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "لَوحَةٌ أَجمَلُ مَعًا",
                    text = "قَدَّرَت مِيمي صِدقَهُ وَابتَسَمَت، ثُمَّ حَوَّلَا البُقعَةَ الزَّرقَاءَ عَلَى اللَّوحَةِ إِلَى بُحَيرَةٍ جَمِيلَةٍ تَسبَحُ فِيهَا بَطَّةٌ صَغِيرَةٌ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "وِسَامُ الصَّادِقِ الصَّغِير",
                    text = "صَفَّقَتِ المُعَلِّمَةُ لِلُؤَيّ وَمِيمي، وَأَدرَكَ الجَمِيعُ أَنَّ الصِّدقَ يُحَوِّلُ الأَخطَاءَ البَسِيطَةَ إِلَى فُرَصٍ لِلتَّعَاوُنِ وَالثِّقَةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَعَلَ لُؤَيّ عِندَمَا انْسَكَبَ المَاءُ عَلَى لَوحَةِ مِيمي؟",
                    options = listOf("قَالَ الحَقِيقَةَ وَاعتَذَرَ بِصِدقٍ", "أَلقَى اللَّومَ عَلَى غَيرِه", "هَرَبَ مِنَ المَرسَمِ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "إِلَى مَاذَا حَوَّلَ الصَّدِيقَانِ البُقعَةَ الزَّرقَاءَ؟",
                    options = listOf("إِلَى بُحَيرَةٍ جَمِيلَةٍ فِي اللَّوحَةِ", "إِلَى سَحَابَةٍ سَودَاء", "قَطَعَا اللَّوحَةَ"),
                    correctIndex = 0
                )
            )
        ),

        // 6. فريق الحي الصغير (7-8 سنوات، 5 صفحات - التعاون)
        Story(
            id = "story_values_little_neighborhood_team",
            title = "فَرِيقُ الحَيِّ الصَّغِير",
            subtitle = "كيف حوّل أطفال الحي حديقة مهملة إلى مكان مليء بالألوان والفرح",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.HEROES_VALUES,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.TURTLE,
            readingMinutes = 5,
            moral = "التعاون وتقسيم الأدوار يجعلان الأعمال الكبيرة سهلة وممتعة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.VALUES_NEIGHBORHOOD_GARDEN,
                    caption = "حَدِيقَةٌ تَنتَظِرُ العِنَايَة",
                    text = "كَانَت حَدِيقَةُ الحَيِّ مَليئَةً بِالأَورَاقِ المُتَسَاقِطَةِ وَالأَلعَابِ البَاهِتَةِ، فَقَرَّرَتِ السُّلحَفَاةُ سَلمَى وَأَصدِقَاؤُهَا تَجدِيدَهَا مَعًا."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "تَوزِيعُ الأَدوَارِ بِذَكَاء",
                    text = "نَظَّمَ الفَرِيقُ الخُطَّةَ: لُؤَيّ يَجمَعُ الأَورَاقَ، زَيد يُصلِحُ المَقعَدَ الخَشَبِيَّ، مِيمي تَزرَعُ الزُّهُورَ، وَسَلمَى تُنسِّقُ الرِّيَّ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.ISLAND_COLOR_FLOWERS,
                    caption = "عَمَلٌ بِمَرَحٍ وَنَشَاط",
                    text = "عَمِلَ الفَرِيقُ الصَّغِيرُ يَدًا بِيَدٍ وَهُم يُنشِدُونَ، فَلَم يَشعُر أَحَدٌ بِالتَّعَبِ، وَسُرعَانَ مَا ظَهَرَ العُشبُ الأَخضَرُ النَّقِيُّ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.VALUES_ART_CLASS,
                    caption = "لَوحَةُ التَّرحِيبِ الجَدِيدَة",
                    text = "رَسَمَ الأَطفَالُ لَوحَةً خَشَبِيَّةً زَاهِيَةً عَلَّقُوهَا عِندَ البَوَّابَةِ كُتِبَ عَلَيهَا: «حَدِيقَتُنَا الجَمِيلَةُ.. نَحفَظُهَا مَعًا»."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "فَرحَةُ الجِيرَان",
                    text = "فِي المَسَاءِ، جَاءَ الأَهَالِي وَالأَطفَالُ لِللَّعِبِ فِي الحَدِيقَةِ المُشرِقَةِ، وَتَعَلَّمَ الجَمِيعُ قُوَّةَ العَمَلِ الجَمَاعِيِّ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَيفَ تَمَكَّنَ فَرِيقُ الحَيِّ مِن تَجدِيدِ الحَدِيقَةِ بِسُرعَةٍ؟",
                    options = listOf("بِتَوزِيعِ الأَدوَارِ وَالتَّعَاوُنِ مَعًا", "بِتَأجِيلِ العَمَلِ أُسبُوعًا", "بِعَمَلِ شَخصٍ وَاحِدٍ فَقَط"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا كُتِبَ عَلَى لَوحَةِ بَوَّابَةِ الحَدِيقَةِ؟",
                    options = listOf("حَدِيقَتُنَا الجَمِيلَةُ.. نَحفَظُهَا مَعًا", "مَمنُوعُ الدُّخُول", "سَاحَةُ الصُّخُور"),
                    correctIndex = 0
                )
            )
        ),

        // 7. بطل المدرسة (9-10 سنوات، 6 صفحات - الشجاعة والدفاع عن اللطف)
        Story(
            id = "story_values_school_hero",
            title = "بَطَلُ المَدرَسَةِ الشُّجَاع",
            subtitle = "البطولة الحقيقية في مساعدة الصغار ونشر اللطف والاحترام في المدرسة",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.HEROES_VALUES,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            moral = "الشجاعة الحقيقية هي مساندة الآخرين والوقوف مع الحق بلطف",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.LANTERN_MARKET,
                    caption = "يَومٌ جَدِيدٌ فِي السَّاحَة",
                    text = "فِي الفُسحَةِ الصَّبَاحِيَّةِ، لَاحَظَ الثَّعلَبُ زَيد طَالِبًا جَدِيدًا يَجلِسُ وَحِيدًا بِجَانِبِ السُّورِ وَيَحمِلُ كُتُبَهُ بِتَرَدُّدٍ وَخَجَلٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "مَوقِفٌ نَبِيل",
                    text = "بَينَمَا كَانَ بَعضُ الزُّمَلَاءِ يَتَهَامَسُونَ عَن حَقِيبَتِهِ القَدِيمَةِ، تَقَدَّمَ زَيد بِثِقَةٍ وَابتِسَامَةٍ وَجَلَسَ بِجَانِبِهِ لِيُرَحِّبَ بِهِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.VALUES_ART_CLASS,
                    caption = "كَلِمَةُ الحَقِّ بِأَدَب",
                    text = "قَالَ زَيد لِلزُّمَلَاءِ بِهُدُوءٍ وَشَجَاعَةٍ: «أَجمَلُ مَا فِي مَدرَسَتِنَا هُوَ اللُّطفُ وَاحتِرَامُ بَعضِنَا، تَعَالَوا نَلعَبُ جَمِيعًا!»."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.ANIMAL_MEADOW_RACE,
                    caption = "لَعبٌ يَجمَعُ الجَمِيع",
                    text = "دَعَا زَيد الصَّدِيقَ الجَدِيدَ إِلَى فَرِيقِ اللَّعِبِ، فَاكتَشَفَ الجَمِيعُ أَنَّهُ مَاهِرٌ جِدًّا فِي حَلِّ الأَلغَازِ الرِّيَاضِيَّةِ وَالتَّمرِيرِ الدَّقِيقِ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.VALUES_NEIGHBORHOOD_GARDEN,
                    caption = "مُبَادَرَةُ «أَصدِقَاءُ البِدايَة»",
                    text = "أُعجِبَ مُدِيرُ المَدرَسَةِ بِتَصَرُّفِ زَيد، فَأَسَّسُوا مَعًا لَجنَةً تَستَقبِلُ كُلَّ طَالِبٍ جَدِيدٍ وَتُعَرِّفُهُ عَلَى الفُصُولِ وَالأَصدِقَاءِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "مَعنَى البُطُولَةِ الحَقِيقِيّ",
                    text = "تَسَلَّمَ زَيد شَارَةَ «سَفِيرِ اللُّطفِ وَالشَّجَاعَةِ»، وَأَيقَنَ أَنَّ البَطَلَ هُوَ مَن يَصنَعُ الفَرقَ بِمَوقِفٍ صَادِقٍ وَقَلبٍ كَبِيرٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَيْفَ تَصَرَّفَ زَيد عِندَمَا رَأَى الطَّالِبَ الجَدِيدَ يَجلِسُ وَحِيدًا؟",
                    options = listOf("رَحَّبَ بِهِ وَدَعَاهُ لِلَّعِبِ مَعَ الفَرِيقِ", "تَجَاهَلَهُ وَذَهَبَ بَعِيدًا", "أَخَذَ كُتُبَهُ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا المُبَادَرَةُ الَّتِي أُنشِئَت فِي المَدرَسَةِ بَعدَ مَوقِفِ زَيد؟",
                    options = listOf("لَجنَةُ استِقبَالِ الطُّلَّابِ الجُدُد", "مُسَابَقَةُ الصَّمت", "إِغلَاقُ المَلعَب"),
                    correctIndex = 0
                )
            )
        ),

        // 8. الهدية الأجمل (7-8 سنوات، 5 صفحات - المشاركة والعطاء)
        Story(
            id = "story_values_most_beautiful_gift",
            title = "الهَدِيَّةُ الأَجمَلُ وَالمُشَارَكَة",
            subtitle = "كيف اكتشفت البومة نورة أن مشاركة ما نحب تضاعف فرحة العيد",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.HEROES_VALUES,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            moral = "العطاء والمشاركة يملآن القلب بفرح لا ينتهي",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.LANTERN_MARKET,
                    caption = "سُوقُ الهَدَايَا المُضِيء",
                    text = "قَبلَ حَفلِ الرَّبِيعِ، ادَّخَرَتِ البُومَةُ نُورَةُ نُقُودَهَا لِتَشتَرِيَ عُلبَةَ تَلوِينٍ فَاخِرَةً كَانَت تَحلُمُ بِهَا مُنذُ أَشهُرٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.VALUES_ART_CLASS,
                    caption = "اكتِشَافٌ مُؤَثِّر",
                    text = "فِي طَرِيقِ العَودَةِ، زَارَت صَدِيقَهَا الدُّبَّ كُوكُو فَرَأَتهُ يَرسُمُ بِقَلَمِ رَصَاصٍ قَدِيمٍ لِأَنَّ عُلبَةَ أَلوَانِهِ انْتَهَت تَمَامًا."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.LANTERN_HONEST_RETURN,
                    caption = "لَحظَةُ عَطَاءٍ نَبِيلَة",
                    text = "فَتَحَت نُورَةُ عُلبَتَهَا الجَدِيدَةَ الَّتِي تَحتَوِي عَلَى عِشرِينَ لَونًا زَاهِيًا، وَقَسَّمَت الأَقْلَامَ بِحُبٍّ بَينَهَا وَبَينَ صَدِيقِهَا كُوكُو!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.ISLAND_RAINBOW_PARTY,
                    caption = "إِبدَاعٌ مُشتَرَك",
                    text = "تَشَارَكَ الصَّدِيقَانِ الرَّسمَ وَالتَّلوِينَ طَوَالَ العَصرِ، وَرَسَمَا مَعًا لَوحَةً وَاحِدَةً تَجمَعُ بَينَ السَّمَاءِ الزَّرقَاءِ وَزُهُورِ الوَادِي."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BALLOON_SUNSET_HOME,
                    caption = "فَرحَةٌ مُضَاعَفَة",
                    text = "فِي حَفلِ المَدرَسَةِ، شَعَرَت نُورَةُ بِسَعَادَةٍ أَكبَرَ مِن أَيِّ وَقتٍ مَضَى؛ فَقَد عَلِمَت أَنَّ الهَدِيَّةَ الأَجمَلَ هِيَ الفَرحَةُ الَّتِي نُشَارِكُهَا."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَعَلَتِ البُومَةُ نُورَةُ بِعُلبَةِ التَّلوِينِ الجَدِيدَةِ؟",
                    options = listOf("تَشَارَكَتِ الأَلوَانَ مَعَ صَدِيقِهَا كُوكُو", "أَخفَتهَا فِي الصُّندُوق", "أَعَادَتهَا إِلَى المَتجَر"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الدَّرسُ الأَسَاسِيُّ فِي قِصَّةِ الهَدِيَّةِ الأَجمَلِ؟",
                    options = listOf("المُشَارَكَةُ وَالعَطَاءُ يُضَاعِفَانِ السَّعَادَة", "الاحتِفَاظُ بِكُلِّ شَيءٍ لِلنَّفسِ فَقَط", "تَركُ الرَّسم"),
                    correctIndex = 0
                )
            )
        )
    )
}
