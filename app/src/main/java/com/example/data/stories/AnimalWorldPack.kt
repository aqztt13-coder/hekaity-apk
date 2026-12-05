package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object AnimalWorldPack {

    val all: List<Story> = listOf(
        // 5. الأرنب الذي لم يستسلم (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_animals_persistent_rabbit",
            title = "الأَرنَبُ الَّذِي لَم يَستَسلِم",
            subtitle = "قصة ملهمة عن المثابرة والتدريب في يوم السباق السنوي للمرج",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.ANIMALS,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "المحاولة والمثابرة بعد التعثر تقودان إلى النجاح",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ANIMAL_MEADOW_RACE,
                    caption = "أُمنِيَةُ السِّبَاق",
                    text = "أَرَادَ الأَرنَبُ الصَّغِيرُ لُؤَيّ أَن يَشتَرِكَ فِي سِبَاقِ القَفزِ بِالمَرجِ الأَخضَرِ، رَغمَ أَنَّ قَفزَاتِهِ فِي البِدَايَةِ كَانَت قَصِيرَةً وَمُتَرَدِّدَةً."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "التَّدرِيبُ الصَّبَاحِيّ",
                    text = "لَم يَحزَن لُؤَيّ، بَلِ استَيقَظَ بَاكِرًا كُلَّ يَومٍ لِيَتَدَرَّبَ عَلَى التَّنَفُّسِ المُنَظَّمِ وَالقَفزِ فَوقَ الجُذُورِ الصَّغِيرَةِ بِإِصرَارٍ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_RIVER_STONES,
                    caption = "تَعَثُّرٌ وَنُهُوض",
                    text = "فِي يَومِ السِّبَاقِ، تَعَثَّرَ لُؤَيّ عِندَ مُنتَصَفِ الطَّرِيقِ وَسَقَطَ عَلَى العُشبِ النَّاعِمِ! لَكِنَّهُ نَفَضَ التُّرَابَ وَابتَسَمَ قَائِلًا: «سَأُكْمِلُ السِّبَاقَ!»."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "تَشجِيعُ الأَصدِقَاء",
                    text = "هَتَفَ أَصدِقَاؤُهُ الثَّعلَبُ وَالقِطَّةُ بِحَمَاسٍ، فَأَخَذَ لُؤَيّ نَفَسًا عَمِيقًا وَقَفَزَ قَفزَاتٍ مُنتَظِمَةً حَتَّى تَجَاوَزَ التَّلَّ الصَّغِيرَ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "مِيدَالِيَةُ الإِصرَار",
                    text = "عَبَرَ لُؤَيّ خَطَّ النِّهَايَةِ وَسطَ تَصفِيقِ الجَمِيعِ! فَقَد عَلِمَ الحَاضِرُونَ أَنَّ البَطَلَ الحَقِيقِيَّ هُوَ مَن لَا يَستَسلِمُ أَبَدًا."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَعَلَ الأَرنَبُ لُؤَيّ عِندَمَا تَعَثَّرَ فِي السِّبَاقِ؟",
                    options = listOf("نَهَضَ وَأَكمَلَ السِّبَاقَ بِإِصرَارٍ", "عَادَ إِلَى المَنزِلِ بَاكِيًا", "نَامَ تَحتَ الشَّجَرَةِ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا السِّرُّ الَّذِي طَوَّرَ قَفزَاتِ لُؤَيّ قَبلَ السِّبَاقِ؟",
                    options = listOf("التَّدرِيبُ اليَومِيُّ وَالمُثَابَرَةُ", "شِرَاءُ أَجنِحَةٍ وَرقِيَّةٍ", "تَركُ المَرجِ"),
                    correctIndex = 0
                )
            )
        ),

        // 6. صداقة الدب والنحلة (3-4 سنوات، 5 صفحات)
        Story(
            id = "story_animals_bear_and_bee",
            title = "صَدَاقَةُ الدُّبِّ كُوكُو وَالنَّحلَةِ زَينَة",
            subtitle = "حكاية دافئة للأطفال الصغار عن التعاون والمحبة في حديقة الزهور",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.ANIMALS,
            accent = StoryAccent.SUNNY_YELLOW,
            mascot = MascotType.BEAR,
            readingMinutes = 3,
            moral = "التعاون مع الجيران الصغار يصنع أحلى الثمار",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ANIMAL_BEE_HIVE,
                    caption = "النَّحلَةُ النَّشِيطَة",
                    text = "فِي الصَّبَاحِ المُشرِقِ، رَأَى الدُّبُّ الطَّيِّبُ كُوكُو نَحلَةً صَغِيرَةً تَطِيرُ بِسَعَادَةٍ حَولَ زُهُورِ البَابُونَجِ الصَّفرَاءِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.ISLAND_COLOR_FLOWERS,
                    caption = "رِعَايَةُ الزُّهُور",
                    text = "سَقَى كُوكُو الزُّهُورَ بِإِبرِيقِهِ الأَزرَقِ الصَّغِيرِ حَتَّى تَتَفَتَّحَ جَمِيلَةً، فَتَجمَعَ النَّحلَةُ زَينَةُ الرَّحِيقَ بِسُهُولَةٍ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "سَلَّةُ التُّوت",
                    text = "وَقعَت زَينَةُ فِي وَرَقَةِ شَجَرٍ مُبلَّلَةٍ، فَمَدَّ كُوكُو كَفَّهُ النَّاعِمَةَ بِلُطفٍ لِتَستَرِيحَ وَتَجِفَّ أَجنِحَتُهَا الدَّقِيقَةُ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "عَسَلُ الصَّدَاقَة",
                    text = "عِندَ العَصرِ، أَهدَت زَينَةُ صَدِيقَهَا كُوكُو قَطرَةً ذَهَبِيَّةً مِنَ العَسَلِ الشَّهِيِّ، فَضَحِكَ كُوكُو وَشَكَرَهَا بِامْتِنَانٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BEDTIME_SWEET_DREAMS,
                    caption = "صَدِيقَانِ سَعِيدَان",
                    text = "مُنذُ ذَلِكَ اليَومِ، صَارَ كُوكُو يَعتَنِي بِالحَدِيقَةِ، وَزَينَةُ تَزُورُهُ كُلَّ صَبَاحٍ بِأُغنِيَةِ طَنِينٍ مَرِحَةٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَعَلَ الدُّبُّ كُوكُو لِمُسَاعَدَةِ النَّحلَةِ زَينَةَ؟",
                    options = listOf("سَقَى الزُّهُورَ وَأَنقَذَهَا مِنَ الوَرَقَةِ المُبلَّلَة", "أَخفَى الزُّهُورَ فِي البَيت", "أَغلَقَ النَّافِذَة"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الهَدِيَّةُ الَّتِي قَدَّمَتهَا النَّحلَةُ لِكُوكُو؟",
                    options = listOf("العَسَلُ الذَّهَبِيُّ الشَّهِيّ", "حَجَرٌ رَمَادِيّ", "مِظَلَّةٌ كَبِيرَة"),
                    correctIndex = 0
                )
            )
        ),

        // 7. البومة الحكيمة (7-8 سنوات، 6 صفحات)
        Story(
            id = "story_animals_wise_owl",
            title = "البُومَةُ الحَكِيمَةُ وَمَكتَبَةُ الغُصن",
            subtitle = "كيف جمعت البومة نورة حيوانات الغابة في نادٍ للقراءة وحل المشكلات",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.ANIMALS,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            moral = "المعرفة الهادئة وتبادل الكتب يجمعان القلوب بالحكمة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.FOREST_TREEHOUSE,
                    caption = "رُفُوفٌ بَينَ الأَغصَان",
                    text = "أَنشَأَتِ البُومَةُ نُورَةُ مَكتَبَةً دَافِئَةً فِي أَعلَى شَجَرَةِ السِّندِيَانِ، تَضُمُّ كُتُبًا عَنِ الطُّيُورِ وَالأَزهَارِ وَالنُّجُومِ وَالِاخْتِرَاعَاتِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "خِلَافٌ صَغِير",
                    text = "ذَاتَ صَبَاحٍ، اختَلَفَ السِّنجَابُ وَالقُنفُذُ حَولَ مَن يَحِقُّ لَهُ اللَّعِبُ أَوَّلًا فِي سَاحَةِ البُندُقِ، فَجَاءَا يَطلُبَانِ مَشُورَةَ نُورَةَ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.LANTERN_HONEST_RETURN,
                    caption = "سُؤَالٌ حَكِيم",
                    text = "لَم تَحكُم نُورَةُ بِعَجَلَةٍ، بَل سَأَلَت كُلَّ وَاحِدٍ مِنهُمَا أَن يَستَمِعَ لِصَدِيقِهِ بِهُدُوءٍ، ثُمَّ فَتَحَت كِتَابًا مُصَوَّرًا عَنِ الأَلعَابِ الجَمَاعِيَّةِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "لُعبَةٌ لِلجَمِيع",
                    text = "اقترَحَت نُورَةُ أَن يَتَبَادَلَا الأَدوَارَ أَو يَلعَبَا مَعًا لُعبَةَ البَحثِ عَنِ الجَوزِ، فَأَعجَبَتهُمَا الفِكرَةُ كَثِيرًا وَتَصَافَحَا بِابتِسَامَةٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_GLOW_MUSHROOMS,
                    caption = "أُمسِيَةُ الحِكَايَات",
                    text = "فِي المَسَاءِ، تَحَلَّقَتِ الحَيَوَانَاتُ تَحتَ فَوَانِيسِ الغَابَةِ، وَقَرَأَت نُورَةُ قِصَّةً مُمْتِعَةً بِصَوتِهَا الهَادِئِ الدَّافِئِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "شِعَارُ الغَابَةِ السَّعِيدَة",
                    text = "صَارَت مَكتَبَةُ الغُصنِ مَكَانًا يَتَعَلَّمُ فِيهِ الصِّغَارُ كَيفَ يُفَكِّرُونَ بِحِكمَةٍ وَيَحلُّونَ كُلَّ خِلَافٍ بِالمَحَبَّةِ وَالحِوَارِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "أَينَ أَنشَأَتِ البُومَةُ نُورَةُ مَكتَبَتَهَا؟",
                    options = listOf("فِي أَعلَى شَجَرَةِ السِّندِيَانِ", "فِي قَاعِ النَّهرِ", "دَاخِلَ صَارُوخٍ فَضَائِيّ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيفَ حَلَّت نُورَةُ الخِلَافَ بَينَ السِّنجَابِ وَالقُنفُذِ؟",
                    options = listOf("بِالِاستِمَاعِ وَتَبَادُلِ الأَدوَارِ وَاللَّعِبِ الجَمَاعِيّ", "بِإِغلَاقِ السَّاحَةِ", "بِالصُّرَاخِ العَالِي"),
                    correctIndex = 0
                )
            )
        ),

        // 8. مغامرة السلحفاة السريعة (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_animals_speedy_turtle",
            title = "مُغَامَرَةُ السُّلحَفَاةِ السَّرِيعَةِ بِذَكَائِهَا",
            subtitle = "كيف فازت سلمى بالتعاون واختارت أقصر طريق آمن لإنقاذ حفل الغابة",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.ANIMALS,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.TURTLE,
            readingMinutes = 4,
            moral = "الذكاء والتفكير الجيد قد يجعلنا أسرع من الاندفاع بلا تخطيط",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ANIMAL_MEADOW_RACE,
                    caption = "تَحدِّي تَوصِيلِ الكَعكَة",
                    text = "فِي يَومِ عِيدِ الرَّبِيعِ، احْتَاجَتِ القِطَّةُ مِيمي إِلَى مَن يُوصِلُ عُلبَةَ الفَوَاكِهِ إِلَى وَادِي الحَفلِ قَبلَ غُرُوبِ الشَّمسِ!"
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_TREASURE_MAP,
                    caption = "نَظرَةٌ عَلَى الخَرِيطَة",
                    text = "انطَلَقَ الأَرنَبُ فِي الطَّرِيقِ الطَّوِيلِ المُلْتَفِّ حَولَ الجَبَلِ، بَينَمَا دَرَسَتِ السُّلحَفَاةُ سَلمَى الخَرِيطَةَ وَرَأَت مَمَرًّا مُختَصَرًا عَبرَ الجَدوَلِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.ISLAND_BOAT,
                    caption = "فِكرَةُ القَارِبِ الخَشَبِيّ",
                    text = "بَدَلًا مِنَ المَشيِ حَولَ الوَادِي، رَكِبَت سَلمَى لَوحًا خَشَبِيًّا صَغِيرًا تَحملُهُ مِيَاهُ النَّهرِ المُتَدَفِّقَةِ نَحوَ الوَادِي مُبَاشَرَةً!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.ISLAND_WATERFALL,
                    caption = "السُّرعَةُ الهَادِئَة",
                    text = "انْسَابَ القَارِبُ الصَّغِيرُ بِسَلَاسَةٍ وَهُدُوءٍ، وَتَجَاوَزَت سَلمَى المَسَافَةَ الطَّوِيلَةَ بِسُرعَةٍ مُدهِشَةٍ دُونَ أَن تَتعَبَ أَو تُبعثِرَ الفَوَاكِهَ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "وَصَلَت فِي المَوعِد!",
                    text = "وَصَلَت سَلمَى قَبلَ الغُرُوبِ بِابتِسَامَةٍ فَرِحَةٍ، وَلَقَّبَهَا الأَصدِقَاءُ بِـ«السُّلحَفَاةِ الذَّكِيَّةِ السَّرِيعَةِ» لِأنَّ التَّخطِيطَ الجَيِّدَ يُضَاعِفُ القُوَّةَ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا الوَسِيلَةُ الذَّكِيَّةُ الَّتِي استَخدَمَتهَا سَلمَى لِلوُصُولِ سَرِيعًا؟",
                    options = listOf("رَكِبَت لَوحًا خَشَبِيًّا فِي النَّهرِ المُختَصَرِ", "طَارَت بِمِظَلَّةٍ مَثقُوبَةٍ", "حَفَرَت نَفَقًا فِي الصَّخرِ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الدَّرسُ الَّذِي تَعَلَّمنَاهُ مِن مُغَامَرَةِ سَلمَى؟",
                    options = listOf("التَّخطِيطُ وَالتَّفكِيرُ الجَيِّدُ يَقُودَانِ لِلنَّجَاح", "التَّسَرُّعُ بِدُونِ خَرِيطَةٍ أَفضَل", "تَأجِيلُ العَمَلِ لِلغَد"),
                    correctIndex = 0
                )
            )
        )
    )
}
