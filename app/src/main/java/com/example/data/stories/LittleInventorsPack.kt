package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object LittleInventorsPack {

    val all: List<Story> = listOf(
        // 1. الروبوت الذي يحب الرسم (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_inventor_painting_robot",
            title = "الرُّوبُوتُ الَّذِي يُحِبُّ الرَّسم",
            subtitle = "كيف صمم الدب كوكو صديقاً آلياً يمزج الألوان ويرسم الابتسامات",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.INVENTORS,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.BEAR,
            readingMinutes = 4,
            moral = "التجربة وعدم الخوف من الأخطاء يولّدان أجمل الابتكارات",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.INVENTOR_PAINT_ROBOT,
                    caption = "فِكرَةٌ مِنَ المُكَعبَات",
                    text = "بَينَمَا كَانَ الدُّبُّ الصَّغِيرُ كُوكُو يَلعَبُ بِالمُكَعَّبَاتِ وَالأَلوَانِ، فَكَّرَ: «مَاذَا لَو صَنَعتُ رُوبُوتًا صَغِيرًا يُسَاعِدُنَا فِي رَسمِ بِطَاقَاتِ الفَرَحِ؟»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.INVENTOR_SCIENCE_LAB,
                    caption = "تَركِيبُ الأَذرُعِ الدَّقِيقَة",
                    text = "جَمَعَ كُوكُو عَجلَاتٍ بَلَاستِيكِيَّةً وَذِرَاعًا خَشَبِيَّةً تَمسِكُ الفُرشَاةَ، وَسَمَّاهُ «فُنُون»، ثُمَّ ضَغَطَ زِرَّ التَّشغِيلِ بِحَمَاسٍ!"
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.VALUES_ART_CLASS,
                    caption = "تَجَارِبُ مُضحِكَة",
                    text = "فِي المُحَاوَلَةِ الأُولَى، رَسَمَ الرُّوبُوتُ دَوَائِرَ مُتَعَرِّجَةً وَرَشَّ قَطرَةً عَلَى أَنفِ كُوكُو! ضَحِكَ كُوكُو وَقَالَ: «لَا بَأْسَ، سَنَضبِطُ السُّرعَةَ قَلِيلًا»."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.ISLAND_COLOR_FLOWERS,
                    caption = "زُهُورٌ وَقُلُوبٌ مُلَوَّنَة",
                    text = "بَعدَ تَعدِيلِ حَرَكَةِ العَجَلَاتِ، بَدَأَ فُنُون يَرسُمُ أَزهَارًا رَائِعَةً وَشُمُوسًا مُشرِقَةً بِجَانِبِ كُوكُو فِي تَنَاغُمٍ بَدِيعٍ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "مَعرِضُ المُختَرِعِ الصَّغِير",
                    text = "أَهدَى كُوكُو الرُّسُومَاتِ لِجِيرَانِهِ فِي الحَيِّ، وَتَعَلَّمَ أَنَّ كُلَّ تَجرِبَةٍ تَقرِّبُ المُختَرِعَ الصَّغِيرَ مِنَ النَّجَاحِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا اسْمُ الرُّوبُوتِ الَّذِي صَنَعَهُ الدُّبُّ كُوكُو؟",
                    options = listOf("فُنُون", "زُحَل", "غَيم"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيفَ تَعَامَلَ كُوكُو عِندَمَا لَم تَنجَحِ المُحَاوَلَةُ الأُولَى؟",
                    options = listOf("ضَحِكَ وَعَدَّلَ السُّرعَةَ لِيُجَرِّبَ مِن جَدِيدٍ", "كَسَرَ الرُّوبُوتَ", "رَمَى الأَلوَانَ"),
                    correctIndex = 0
                )
            )
        ),

        // 2. طائرة الورق السحرية (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_inventor_magic_paper_plane",
            title = "طَائِرَةُ الوَرَقِ السِّحرِيَّة",
            subtitle = "كيف اكتشف الأرنب لؤي سر الأجنحة المتوازنة لتحلق طائرته أعلى من الجميع",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.INVENTORS,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.RABBIT,
            readingMinutes = 5,
            moral = "الملاحظة العلمية وتعديل التصميم يصنعان فارقاً مدهشاً",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.INVENTOR_PAPER_PLANE,
                    caption = "مُسَابَقَةُ التَّحلِيق",
                    text = "فِي يَومِ الفُنونِ وَالهَندَسَةِ، أَرَادَ الأَرنَبُ لُؤَيّ تَصمِيمَ طَائِرَةٍ وَرَقِيَّةٍ تَطِيرُ مَسَافَةً طَوِيلَةً فِوقَ مَلعَبِ المَدرَسَةِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.VALUES_ART_CLASS,
                    caption = "أَجنِحَةٌ مُتَفَاوِتَة",
                    text = "طَوَى لُؤَيّ أَوَّلَ طَائِرَةٍ بِسُرعَةٍ، فَانحَرَفَت نَحوَ اليَمِينِ وَهَبَطَت قَرِيبًا جِدًّا! تَسَاءَلَ بِفُضُولٍ: «لِمَاذَا مَالَت بِهَذَا الشَّكلِ؟»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SECRET_LIBRARY_HALL,
                    caption = "سِرُّ التَّمَاثُلِ وَالهَوَاء",
                    text = "رَاقَبَ لُؤَيّ طَيَرَانَ الطُّيُورِ وَقَرَأَ عَن تَوَازُنِ الأَجنِحَةِ، ثُمَّ طَوَى جَنَاحَي طَائِرَتِهِ بِالتَّسَاوِي تَمَامًا وَثَنَى حَافَّتَيهِمَا لِلأَعلَى قَلِيلًا."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BALLOON_CLOUDS,
                    caption = "انطِلَاقٌ مَعَ النَّسِيم",
                    text = "عِندَمَا أَطلَقَهَا هَذِهِ المَرَّةَ، حَمَلَهَا الهَوَاءُ بِثَبَاتٍ فِوقَ الأَشجَارِ وَرَفرَفَت بِرَشَاقَةٍ كَأَنَّهَا عُصفُورٌ أَبيَضُ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.ANIMAL_MEADOW_RACE,
                    caption = "شَارَةُ الطَّيَّارِ المُبتَكِر",
                    text = "هَتَفَ الأَصدِقَاءُ بِإِعجَابٍ، وَشَرَحَ لَهُم لُؤَيّ كَيفَ أَنَّ التَّمَاثُلَ وَالصَّبرَ هُمَا السِّحرُ الحَقِيقِيُّ لِلطَّيَرَانِ النَّاجِحِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا السَّبَبُ الَّذِي جَعَلَ الطَّائِرَةَ الثَّانِيَةَ تَطِيرُ بِثَبَاتٍ؟",
                    options = listOf("تَسوِيَةُ الجَنَاحَينِ بِالتَّمَاثُلِ وَالتَّوَازُنِ", "صُنعُهَا مِنَ الحَجَرِ", "رَبطُهَا بِحِذَاءٍ ثَقِيلٍ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "بِمَاذَا استَلْهَمَ لُؤَيّ فِكرَةَ تَوَازُنِ الأَجنِحَةِ؟",
                    options = listOf("مِن مُرَاقَبَةِ الطُّيُورِ وَالقِرَاءَةِ", "مِن غَسِيلِ الأَطبَاقِ", "مِنَ النَّومِ طَوَالَ اليَوم"),
                    correctIndex = 0
                )
            )
        ),

        // 3. مختبر سارة الصغير (9-10 سنوات، 6 صفحات)
        Story(
            id = "story_inventor_sara_little_lab",
            title = "مُختَبَرُ سَارَةَ الصَّغِير",
            subtitle = "مغامرة علمية ملهمة لاكتشاف جهاز تنقية المياه وتوليد الطاقة النظيفة",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.INVENTORS,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.OWL,
            readingMinutes = 6,
            moral = "العلم الهادف يخدم المجتمع ويحمي كوكبنا الجميل",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.INVENTOR_SCIENCE_LAB,
                    caption = "رُكنُ الِاكتِشَافَات",
                    text = "خَصَّصَت سَارَةُ مَعَ صَدِيقَتِهَا البُومَةِ نُورَةَ رُكنًا مَرَتَّبًا لِلتَّجَارِبِ العِلمِيَّةِ الآمِنَةِ، مَليئًا بِالعَدَسَاتِ وَالمَوَادِّ الطَّبِيعِيَّةِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_RIVER_STONES,
                    caption = "مُشكِلَةٌ تَحتَاجُ حَلًّا",
                    text = "بَعدَ زَخَّةِ مَطَرٍ، لَاحَظَتَا أَنَّ مِيَاهَ سَقيِ حَدِيقَةِ المَدرَسَةِ صَارَت عَكِرَةً بِبَعضِ الأَترِبَةِ، فَقَرَّرَتَا تَصمِيمَ مُرَشِّحٍ طَبِيعِيٍّ!"
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.VALUES_NEIGHBORHOOD_GARDEN,
                    caption = "طَبَقَاتُ التَّنقِيَةِ الذَّكِيَّة",
                    text = "رَتَّبَت سَارَةُ وَنُورَةُ فِي قَمعٍ زُجَاجِيٍّ طَبَقَاتٍ مُتَدَرِّجَةً مِنَ الحَصَى الكَبِيرِ ثُمَّ الرَّملِ النَّاعِمِ وَقُطنٍ نَظِيفٍ فِي الأَسفَلِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.ISLAND_WATERFALL,
                    caption = "قَطَرَاتٌ صَافِيَةٌ كَالبَلُّور",
                    text = "سَكَبَتَا المَاءَ العَكِرَ بِبُطءٍ مِنَ الأَعلَى، فَرَأَتَا بِانبِهَارٍ قَطَرَاتٍ صَافِيَةً نَقِيَّةً تَتَسَاقَطُ مِنَ الجِهَةِ الأُخرَى!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.NATURE_SEED_SPROUT,
                    caption = "سَقيُ أَزهَارِ الحَدِيقَة",
                    text = "استَخدَمَتَا النَّمُوذَجَ لِتَصفِيَةِ مِيَاهِ الأَمطَارِ المُجَمَّعَةِ وَسَقيِ شَتَلَاتِ الحَدِيقَةِ، فَنَمَتِ الأَزهَارُ بِخُضرَةٍ زَاهِيَةٍ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.SECRET_LIBRARY_HALL,
                    caption = "مِيدَالِيَةُ عَالِمَةِ المُستَقبَل",
                    text = "فَازَ مَشرُوعُ مُختَبَرِ سَارَةَ بِالجَائِزَةِ الأُولَى فِي مَعرِضِ العُلُومِ؛ لِأنَّهُ بَسِيطٌ وَذَكِيٌّ وَيَخدِمُ البِيئَةَ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا التَّجرِبَةُ العِلمِيَّةُ الَّتِي نَجَحَت فِي مُختَبَرِ سَارَةَ؟",
                    options = listOf("تَصمِيمُ مُرَشِّحٍ طَبِيعِيٍّ لِتَصفِيَةِ مَاءِ السَّقيِ", "صُنعُ قَارِبٍ مِنَ السُّكَّرِ", "تَلوِينُ الغُيُومِ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الطَّبَقَاتُ الَّتِي استَخدَمَتهَا سَارَةُ فِي المُرَشِّحِ؟",
                    options = listOf("الحَصَى وَالرَّملُ النَّاعِمُ وَالقُطنُ النَّظِيفُ", "الشُّوكُولَاتَةُ وَالعَسَل", "أَوراقُ الدَّفَاتِرِ المُلَوَّنَة"),
                    correctIndex = 0
                )
            )
        ),

        // 4. الدراجة الطائرة (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_inventor_flying_bicycle",
            title = "الدَّرَّاجَةُ الطَّائِرَة",
            subtitle = "مغامرة هندسية شيّقة مع الثعلب زيد لصنع أجنحة تحلق بطاقة التبديل",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.INVENTORS,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.FOX,
            readingMinutes = 5,
            moral = "الخيال المقترن بالتعلم والعمل المتقن يحول المستحيل إلى ممكن",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.INVENTOR_FLYING_BIKE,
                    caption = "رَسْمُ الحُلْمِ عَلَى الوَرَق",
                    text = "كَانَ الثَّعلَبُ المَاهِرُ زَيد يَحْلُمُ بِتَركِيبِ أَجنِحَةٍ خَفِيفَةٍ عَلَى دَرَّاجَتِهِ، تَتَحَرَّكُ بِطَاقَةِ الدَّوَّاسَاتِ دُونَ أَيِّ دُخَانٍ أَو ضَجِيجٍ!"
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.INVENTOR_SCIENCE_LAB,
                    caption = "اخْتِيَارُ أَخَفِّ المَوَادّ",
                    text = "جَرَّبَ زَيد عِدَّةَ مَوَادَّ، حَتَّى وَجَدَ أَنَّ إِطَارَ الخَيزُرَانِ الخَفِيفَ المَشدُودَ بِالقُمَاشِ الحَرِيرِيِّ يُعطِي رَفعًا هَوَائِيًّا مُمْتَازًا."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.ANIMAL_MEADOW_RACE,
                    caption = "التَّجرِبَةُ عَلَى التَّلَّة",
                    text = "ارتَدَى زَيد خُوذَةَ الأَمَانِ، وَبَدَأَ بِتَحْرِيكِ الدَّوَّاسَاتِ بِقُوَّةٍ عَلَى تَلَّةِ النَّسِيمِ.. وَفَجأَةً ارْتَفَعَتِ العَجَلَاتُ عَنِ العُشبِ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BALLOON_VALLEY_RESCUE,
                    caption = "تَحلِيقٌ هَادِئٌ فِوقَ الزُّهُور",
                    text = "طَارَ زَيد مَسَافَةً قَصِيرَةً فِوقَ وَادِي الأَزهَارِ وَرَأَى البُومَةَ نُورَةَ وَالأَرنَبَ لُؤَيّ يَلَوِّحُونَ لَهُ بِدَهشَةٍ وَسَعَادَةٍ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BALLOON_SUNSET_HOME,
                    caption = "اختِرَاعٌ صَدِيقٌ لِلبِيئَة",
                    text = "هَبَطَ زَيد بِلُطفٍ، وَدَوَّنَ كُلَّ القِيَاسَاتِ لِيُعلِّمَ أَصدِقَاءَهُ كَيفَ نَبتَكِرُ وَسَائِلَ نَظِيفَةً تَحتَرِمُ الأَرضَ وَالسَّمَاءَ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مِن مَاذَا صَنَعَ زَيد أَجنِحَةَ دَرَّاجَتِهِ الخَفِيفَةَ؟",
                    options = listOf("مِنَ الخَيزُرَانِ الخَفِيفِ وَالقُمَاشِ الحَرِيرِيّ", "مِنَ الحَدِيدِ الثَّقِيل", "مِنَ الزُّجَاجِ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا قَاعِدَةُ السَّلَامَةِ الَّتِي التَزَمَ بِهَا زَيد قَبلَ التَّجرِبَةِ؟",
                    options = listOf("ارتَدَى خُوذَةَ الأَمَانِ", "قَادَ بِدُونِ مَكَابِح", "أَغمَضَ عَينَيهِ"),
                    correctIndex = 0
                )
            )
        )
    )
}
