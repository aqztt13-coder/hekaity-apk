package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object DeepSeaMysteriesPack {

    val all: List<Story> = listOf(
        // 5. اللؤلؤة المضيئة (3-4 سنوات، 5 صفحات)
        Story(
            id = "story_sea_glowing_pearl",
            title = "اللُّؤلُؤَةُ المُضِيئَةُ وَالصَّدَفَةُ الضَّاحِكَة",
            subtitle = "حكاية لطيفة للصغار عن اللطف ومساعدة الأصدقاء في قاع البحر",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.DEEP_SEA,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.CAT,
            readingMinutes = 3,
            moral = "الكلمة الطيبة والمساعدة الصادقة تنشران النور حولنا",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ISLAND_BOAT,
                    caption = "أَموَاجٌ هَادِئَة",
                    text = "أَبصَرَتِ القِطَّةُ اللَّطِيفَةُ مِيمي بَريقًا جَمِيلًا تَحتَ المَاءِ الأَزرَقِ الصَّافِي، فَلَبِسَت نَظَّارَةَ الغَوصِ الصَّغِيرَةَ لِتَرَى مَا هُنَاكَ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SEA_PEARL_CAVE,
                    caption = "صَدَفَةٌ صَغِيرَة",
                    text = "فِي كَهفٍ دَافِئٍ، رَأَت مِيمي صَدَفَةً وَردِيَّةً تَبحَثُ عَن لُؤلُؤَتِهَا الصَّغِيرَةِ الَّتِي تَدَحرَجَت خَلفَ الحَصَى النَّاعِمِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SEA_GLOWING_JELLYFISH,
                    caption = "فَوَانِيسُ القَنَادِيل",
                    text = "طَلَبَت مِيمي مِن قَنَادِيلِ البَحرِ المُضِيئَةِ أَن تُنِيرَ المَكَانَ بِلُطفٍ، فَأَضَاءَتِ المِيَاهُ كَأَنَّهَا نُجُومٌ صَغِيرَةٌ رَاقِصَةٌ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SEA_CORAL_PALACE,
                    caption = "اللُّؤلُؤَةُ السَّعِيدَة",
                    text = "تَحتَ زَهرَةِ المَرجَانِ، لَمَعَتِ اللُّؤلُؤَةُ البَيضَاءُ! حَمَلَتهَا مِيمي بِرِفقٍ وَأَعَادَتهَا إِلَى الصَّدَفَةِ الضَّاحِكَةِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SEA_TREASURE_GARDEN,
                    caption = "شُكرًا يَا مِيمي",
                    text = "فَرِحَتِ الصَّدَفَةُ وَرَقصَتِ الأَسماكُ الصَّغِيرَةُ حَولَ مِيمي، وَأَهدَتهَا نَجمَةَ بَحرٍ صَغِيرَةً تَذكُرُهَا بِهَذَا اللُّطفِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَقَدَتِ الصَّدَفَةُ الوَردِيَّةُ فِي القِصَّةِ؟",
                    options = listOf("لُؤلُؤَتَهَا المُضِيئَةَ", "حِذَاءَهَا الأَحمَر", "قَبَّعَةَ الشَّاطِئ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَن سَاعَدَ مِيمي عَلَى إِنَارَةِ القَاعِ؟",
                    options = listOf("قَنَادِيلُ البَحرِ المُضِيئَةُ", "سَيَّارَاتُ المَدِينَة", "عَصَافِيرُ السَّمَاء"),
                    correctIndex = 0
                )
            )
        ),

        // 6. مغامرة الدولفين الصغير (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_sea_little_dolphin",
            title = "مُغَامَرَةُ الدَّلفِينِ الصَّغِير",
            subtitle = "رحلة مائية مبهجة مع السلحفاة سلمى ودلفين مرح يبحث عن أصدقائه",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.DEEP_SEA,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.TURTLE,
            readingMinutes = 4,
            moral = "الإنصات والعمل معاً يعيدان المفقود ويقويان الصداقة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.SEA_DOLPHIN_JUMP,
                    caption = "القَفزَةُ العَالِيَة",
                    text = "كَانَ الدَّلفِينُ الصَّغِيرُ «زَين» يُحِبُّ القَفزَ فَوقَ الأَموَاجِ الفَيرُوزِيَّةِ، لَكِنَّهُ ذَاتَ صَبَاحٍ تَقَدَّمَ كَثِيرًا وَلَم يَجِد سِربَهُ القَرِيبَ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SEA_CORAL_PALACE,
                    caption = "صَدِيقَةٌ حَكِيمَة",
                    text = "رَأَتهُ السُّلحَفَاةُ سَلمَى بِجَانِبِ قَصرِ المَرجَانِ، فَقَالَت لَهُ بِابتِسَامَةٍ دَافِئَةٍ: «لَا تَقلَق يَا زَين، سَنَتبَعُ صَوتَ الأَموَاجِ مَعًا!»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SEA_GLOWING_JELLYFISH,
                    caption = "سُؤَالُ القَنَادِيل",
                    text = "سَبَحَا بِهُدُوءٍ بَينَ القَنَادِيلِ المُتَوَهِّجَةِ الَّتِي أَشَارَت بِمَجَسَّاتِهَا اللَّطِيفَةِ نَحوَ الخَلِيجِ الدَّافِئِ حَيثُ تَغَنِّي الحِيتَانُ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SEA_WHALE_SONG,
                    caption = "نِدَاءُ الحُوتِ الأَزرَق",
                    text = "سَمِعَا الحُوتَ الحَنُونَ يُرسِلُ رَنَّةً مَائِيَّةً بَعِيدَةً، فَرَدَّ زَين بِصَوتِهِ الصَّافِي حَتَّى سَمِعَ جَوَابًا سَعِيدًا مِن بَعِيدٍ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SEA_TREASURE_GARDEN,
                    caption = "لِقَاءٌ سَعِيد",
                    text = "عَادَ زَين إِلَى أُسرَتِهِ وَقَفَزَا مَعًا فِي المَاءِ، وَشَكَرَ السُّلحَفَاةَ سَلمَى وَوَعَدَهَا أَلَّا يَبتَعِدَ عَن مَجموعَتِهِ بَعدَ اليَومِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَن سَاعَدَ الدَّلفِينَ الصَّغِيرَ زَين فِي البَحثِ عَن سِربِهِ؟",
                    options = listOf("السُّلحَفَاةُ سَلمَى", "القِطَارُ الأَخضَر", "البُومَةُ فِي المَكتَبَة"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا تَعَلَّمَ زَين فِي نِهَايَةِ المُغَامَرَةِ؟",
                    options = listOf("أَلَّا يَبتَعِدَ عَن مَجموعَتِهِ وَأَصدِقَائِهِ", "أَن يَنسَى شُكرَ الأَصدِقَاء", "أَن يَسبَحَ فِي الظَّلَام"),
                    correctIndex = 0
                )
            )
        ),

        // 7. مدينة المرجان (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_sea_coral_city",
            title = "مَدِينَةُ المَرجَانِ العَجِيبَة",
            subtitle = "مغامرة استكشاف في مدينة تحت البحار تضيؤها الأصداف والعمل الجماعي",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.DEEP_SEA,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.RABBIT,
            readingMinutes = 5,
            moral = "الحفاظ على نظافة البحار يحمي بيوت الكائنات الجميلة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.SEA_SUBMARINE_DIVE,
                    caption = "البَوَّابَةُ الزُّجَاجِيَّة",
                    text = "رَكِبَ الأَرنَبُ لُؤَيّ غَوَّاصَةَ المَدرَسَةِ البَحرِيَّةَ لِزِيَارَةِ مَدِينَةِ المَرجَانِ الَّتِي بَنَتهَا الأَسمَاكُ وَالأَخطَبُوطَاتُ تَحتَ سَطحِ البَحرِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SEA_CORAL_CITY,
                    caption = "قِبَابُ اللُّؤلُؤ",
                    text = "انبَهَرَ لُؤَيّ بِالبُيُوتِ القُبَّبِيَّةِ المَصنُوعَةِ مِنَ الأَصدَافِ النَّاصِعَةِ، وَالشَّوَارِعِ المَفروشَةِ بِالرِّمَالِ الذَّهَبِيَّةِ النَّظِيفَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SEA_SUNKEN_SHIP,
                    caption = "مُهِمَّةُ التَّنظِيف",
                    text = "قُربَ السُّورِ الشَّرقِيِّ، شَاهَدَ السُّكَّانُ حِبَالًا بِلَاستِيكِيَّةً قَدِيمَةً تَسُدُّ حَدِيقَةَ الطَّحَالِبِ، فَبَدَأَ لُؤَيّ وَأَصدِقَاؤُهُ بِجَمعِهَا بِالأَذْرُعِ الآلِيَّةِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SEA_PEARL_CAVE,
                    caption = "مِصبَاحُ المَدِينَة",
                    text = "عِندَمَا صَفَا المَاءُ وَعَادَ التَّيَّارُ العَذبُ، أَضَاءَت مَنَارَةُ اللُّؤلُؤِ فِي وَسَطِ المَدِينَةِ بِبَريقٍ أَزرَقَ خَلَّابٍ أَبهَجَ الجَمِيعَ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SEA_DOLPHIN_JUMP,
                    caption = "مِهرَجَانُ البَحرِ النَّقِيّ",
                    text = "قَفَزَتِ الدَّلَافِينُ حَولَ الغَوَّاصَةِ تَحتَفِلُ بِنَظَافَةِ المَدِينَةِ، وَعَادَ لُؤَيّ إِلَى الشَّاطِئِ حَامِلًا وِسَامَ «صَدِيقِ المُحِيطِ»."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مِمَّا بُنِيَت بُيُوتُ مَدِينَةِ المَرجَانِ العَجِيبَةِ؟",
                    options = listOf("مِنَ الأَصدَافِ النَّاصِعَةِ", "مِنَ الثَّلجِ الأَبيض", "مِنَ الوَرَقِ المُقَوَّى"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا فَعَلَ لُؤَيّ لِحِمَايَةِ حَدِيقَةِ الطَّحَالِبِ؟",
                    options = listOf("جَمَعَ الحِبَالَ القَدِيمَةَ بِالأَذرُعِ الآلِيَّةِ", "سَبَحَ بَعِيدًا دُونَ مُسَاعَدَة", "رَمَى حِجَارَةً فِي المَاء"),
                    correctIndex = 0
                )
            )
        ),

        // 8. الغواصة الصفراء (9-10 سنوات، 6 صفحات)
        Story(
            id = "story_sea_yellow_submarine",
            title = "الغَوَّاصَةُ الصَّفرَاءُ وَتَيَّارُ النُّور",
            subtitle = "بعثة استكشافية عميقة مع الثعلب زيد لفك سر الأضواء البحرية الغامضة",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.DEEP_SEA,
            accent = StoryAccent.SUNNY_YELLOW,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            moral = "الشغف العلمي والاحترام للطبيعة يفتحان آفاقاً مدهشة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.SEA_SUBMARINE_DIVE,
                    caption = "الغَوصَةُ الكُبرَى",
                    text = "صَمَّمَ الثَّعلَبُ المُختَرِعُ زَيد غَوَّاصَةً صَفراءَ مُزَوَّدَةً بِمِصبَاحٍ بَحثِيٍّ هَادِئٍ لَا يُزعِجُ الأَسمَاكَ، وَغَاصَ إِلَى مَنطِقَةِ الخَندَقِ الضَّوئِيِّ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SEA_CORAL_CITY,
                    caption = "خَرِيطَةُ الأَعمَاق",
                    text = "بَينَمَا كَانَ يَرسُمُ تَضَارِيسَ القَاعِ عَلَى شَاشَتِهِ، التَقَطَتِ الحَسَّاسَاتُ وَمِيضًا مُتَوَازِنًا يَصدُرُ مِن أَسفَلِ الحَيدِ العَمِيقِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SEA_GLOWING_JELLYFISH,
                    caption = "مَوكِبُ الضَّوءِ الحَيّ",
                    text = "اكتَشَفَ زَيد أَنَّ الومِيضَ لَيسَ مَنَارَةً بَشَرِيَّةً، بَل مَوكِبٌ مِن قَنَادِيلِ البَحرِ وَالطَّحَالِبِ المُضِيئَةِ حَيَوِيًّا الَّتِي تَتَوَاصَلُ بِالضَّوءِ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SEA_SUNKEN_SHIP,
                    caption = "سِجِلُّ البَحَّارِ القَدِيم",
                    text = "قُربَ بَقَايَا مَركَبٍ خَشَبِيٍّ مُغَطًّى بِالمَرجَانِ، وَجَدَ زَيد بُوصَلَةً بَحرِيَّةً أَثَرِيَّةً كَانَت مَوقِعًا لِمُرَاقَبَةِ هِجرَةِ الأَسمَاكِ مُنذُ مِئَاتِ السِّنِينَ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SEA_WHALE_SONG,
                    caption = "تَنَاغُمٌ مَعَ الحُوتِ العِملَاق",
                    text = "مَرَّ حُوتٌ أَزرَقُ ضَخمٌ بِجَانِبِ الغَوَّاصَةِ الصَّفرَاءِ بِلُطفٍ، فَأَطفَأَ زَيد المِصبَاحَ القَوِيَّ وَاستَمَعَ بِإِجلَالٍ إِلَى نَغَمَاتِهِ العَمِيقَةِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.SEA_TREASURE_GARDEN,
                    caption = "مَوسُوعَةُ البِحَارِ الجَدِيدَة",
                    text = "وَثَّقَ زَيد صُوَرَ الإِضَاءَةِ الحَيَوِيَّةِ دُونَ أَن يَلمَسَ أَيَّ كَائِنٍ بَحرِيٍّ، وَقَدَّمَ عَرضًا مُلهِمًا أَمَامَ زُمَلَائِهِ عَن عَجَائِبِ المُحِيطِ الخَفِيَّةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا مَصدَرُ الوَمِيضِ الضَّوئِيِّ الَّذِي التَقَطَتهُ الغَوَّاصَةُ الصَّفرَاءُ؟",
                    options = listOf("قَنَادِيلُ البَحرِ وَالطَّحَالِبُ المُضِيئَةُ حَيَوِيًّا", "فَانُوسٌ وَرَقِيٌّ طَائِر", "شَمْسٌ صَغِيرَةٌ تَحتَ الرَّمل"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "لِمَاذَا أَطفَأَ زَيد المِصبَاحَ القَوِيَّ عِندَمَا مَرَّ الحُوتُ؟",
                    options = listOf("احتِرَامًا لِلكَائِنَاتِ البَحرِيَّةِ وَحَتَّى لَا يُزعِجَهَا", "لِأَنَّ المِصبَاحَ انكَسَر", "لِأَنَّهُ وَصَلَ إِلَى القَمَر"),
                    correctIndex = 0
                )
            )
        )
    )
}
