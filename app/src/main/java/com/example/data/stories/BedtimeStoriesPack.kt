package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object BedtimeStoriesPack {

    val all: List<Story> = listOf(
        // 1. غيمة الأحلام الوردية (3-4 سنوات، 5 صفحات)
        Story(
            id = "story_bedtime_pink_dream_cloud",
            title = "غَيمَةُ الأَحلَامِ الوَردِيَّة",
            subtitle = "حكاية ناعمة تملأ الغرفة بالسكينة والأحلام اللطيفة قبل النوم",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.BEDTIME,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.CAT,
            readingMinutes = 3,
            moral = "الهدوء والامتنان قبل النوم يجلبان أحلاماً سعيدة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BEDTIME_WINDOW,
                    caption = "نَسَمَةُ المَسَاءِ اللَّطِيفَة",
                    text = "بَعدَ يَومٍ مَلِيءٍ بِاللَّعِبِ، تَوَضَّأَتِ القِطَّةُ الصَّغِيرَةُ مِيمي وَارتَدَت مَنَامَتَهَا القُطنِيَّةَ، ثُمَّ نَظَرَت إِلَى السَّمَاءِ الدَّافِئَةِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.BEDTIME_CLOUD_RIDE,
                    caption = "زِيَارَةُ الغَيمَةِ الوَردِيَّة",
                    text = "طَرَقَت غَيمَةٌ وَردِيَّةٌ نَاعِمَةٌ زُجَاجَ النَّافِذَةِ بِلُطفٍ، وَقَالَت: «هَيَّا يَا مِيمي نَجمَعُ بَعضَ الأَحلَامِ الهَادِئَةِ قَبلَ النَّومِ!»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BEDTIME_STAR_COUNTING,
                    caption = "تَحِيَّةٌ لِلنُّجُوم",
                    text = "حَلَّقَتِ الغَيمَةُ بِبُطءٍ فِوقَ السُّطُوحِ النَّائِمَةِ، فَأَرسَلَت مِيمي قُبلَةً صَغِيرَةً لِكُلِّ نَجمَةٍ تَغمِزُ بِحَنَانٍ فِي السَّمَاءِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BEDTIME_HAMMOCK,
                    caption = "أُرجُوحَةُ السَّلَام",
                    text = "استَلقَت مِيمي عَلَى وَسَادَةِ الغَيمَةِ الدَّافِئَةِ، وَتَذَكَّرَت كُلَّ الأَشيَاءِ الجَمِيلَةِ الَّتِي أَسعَدَتهَا اليَومَ مَعَ عَائِلَتِهَا."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BEDTIME_SWEET_DREAMS,
                    caption = "نَومٌ عَمِيقٌ وَهَنِيء",
                    text = "عَادَتِ الغَيمَةُ بِهِدُوءٍ إِلَى السَّرِيرِ، وَغَطَّت مِيمي بِغِطَاءٍ نَاعِمٍ ثُمَّ هَمَسَت: «أَحلَامًا وَردِيَّةً يَا صَغِيرَتِي!»."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا لونُ الغَيمَةِ الَّتِي زَارَتِ القِطَّةَ مِيمي؟",
                    options = listOf("غَيمَةٌ وَردِيَّةٌ نَاعِمَةٌ", "غَيمَةٌ رَمَادِيَّةٌ مُمطِرَةٌ", "غَيمَةٌ بُرتُقَالِيَّةٌ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا تَذَكَّرَت مِيمي قَبلَ أَن تَنَامَ؟",
                    options = listOf("الأَشيَاءَ الجَمِيلَةَ مَعَ عَائِلَتِهَا", "ضَجِيجَ الشَّارِع", "وَاجِبَاتٍ صَعبَةً"),
                    correctIndex = 0
                )
            )
        ),

        // 2. النجمة التي نامت باكراً (3-4 سنوات، 5 صفحات)
        Story(
            id = "story_bedtime_early_star",
            title = "النَّجمَةُ الَّتِي نَامَت بَاكِرًا",
            subtitle = "حكاية لطيفة للصغار عن أهمية النوم المبكر للاستيقاظ بنشاط",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.BEDTIME,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.BEAR,
            readingMinutes = 3,
            moral = "النوم باكراً يمنحنا طاقة ونشاطاً في الصباح",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BEDTIME_STAR_COUNTING,
                    caption = "نَجمَةٌ نَاعِسَة",
                    text = "فِي أَعَالِي السَّمَاءِ، كَانَتِ النَّجمَةُ الصَّغِيرَةُ «لَمَعَان» تَتَثَاءَبُ بِلُطفٍ بَعدَ أَن لَعِبَت طَوَالَ النَّهَارِ مَعَ السُّحُبِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.BEDTIME_MOON_BOAT,
                    caption = "نَصِيحَةُ القَمَرِ الحَنُون",
                    text = "نَظَرَ إِلَيهَا الهِلَالُ الدَّافِئُ وَقَالَ: «لَقَد حَانَ وَقتُ الرَّاحَةِ يَا لَمَعَان! مَن يَنَم بَاكِرًا يَصحُ مُشرِقًا وَنَشِيطًا غَدًا»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BEDTIME_WINDOW,
                    caption = "تَجهِيزُ السَّرِير",
                    text = "رَتَّبَ الدُّبُّ كُوكُو سَرِيرَهُ أَيضًا، وَنَظَرَ مِن نَافِذَتِهِ فَوَجَدَ النَّجمَةَ تَتَغَطَّى بِسَحَابَةٍ بَيضَاءَ نَاعِمَةٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BEDTIME_SWEET_DREAMS,
                    caption = "سُكُونُ اللَّيلِ السَّعِيد",
                    text = "أَغمَضَتِ النَّجمَةُ عَينَيهَا بِابتِسَامَةٍ، وَهَدَأَ كُوكُو فِي فِرَاشِهِ حَتَّى سَادَ السَّلَامُ فِي كُلِّ أَرجَاءِ الغُرفَةِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "صَبَاحٌ مُشرِقٌ وَنَشِيط",
                    text = "فِي الصَّبَاحِ، استَيقَظَ كُوكُو وَالنَّجمَةُ بِنَشَاطٍ وَبَهجَةٍ، وَشَاهَدَا الشَّمسَ تَضحَكُ فِي يَومٍ جَدِيدٍ مَلِيءٍ بِاللَّعِبِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَن نَصَحَ النَّجمَةَ الصَّغِيرَةَ بِالنَّومِ بَاكِرًا؟",
                    options = listOf("الهِلَالُ الدَّافِئُ", "السَّيَّارَةُ السَّرِيعَةُ", "السَّمَكَةُ الزَّرقَاءُ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيفَ استَيقَظَ الدُّبُّ كُوكُو وَالنَّجمَةُ فِي الصَّبَاحِ؟",
                    options = listOf("بِنَشَاطٍ وَبَهجَةٍ", "بِتَعَبٍ وَكَسَلٍ", "بِخَوفٍ وَغَضَب"),
                    correctIndex = 0
                )
            )
        ),

        // 3. قطار النوم الهادئ (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_bedtime_quiet_sleep_train",
            title = "قِطَارُ النَّومِ الهَادِئ",
            subtitle = "رحلة حالمة عبر محطات السكينة والهدوء مع الأرنب لؤي",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.BEDTIME,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "ترتيب المساء بهدوء يساعدنا على النوم الهنيء",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BEDTIME_WINDOW,
                    caption = "مَحَطَّةُ المَسَاء",
                    text = "غَسَلَ الأَرنَبُ لُؤَيّ أَسنَانَهُ وَوَضَعَ حِذَاءَهُ الصَّغِيرَ فِي مَكَانِهِ، فَسَمِعَ صَوتًا خَافِتًا يَقولُ: «أَهلًا بِكَ فِي قِطَارِ النَّومِ الهَادِئ!»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.BEDTIME_SLEEP_TRAIN,
                    caption = "عَرَبَاتُ الغُيُومِ النَّاعِمَة",
                    text = "رَكِبَ لُؤَيّ عَرَبَةَ الغَيمِ الزَّرقَاءَ المَفروشَةَ بِالصُّوفِ النَّاعِمِ، حَيثُ تَحملُ العَرَبَةُ الثَّانِيَةُ دُمًى تَنَامُ بِهُدُوءٍ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BEDTIME_STAR_COUNTING,
                    caption = "مَحَطَّةُ الشُّهُبِ الصَّامِتَة",
                    text = "مَرَّ القِطَارُ بِمَحَطَّةِ النُّجُومِ؛ هُنَا تَرَكَ لُؤَيّ كُلَّ تَعَبِ اليَومِ، وَأَخَذَ تَذكِرَةً ذَهَبِيَّةً كُتِبَ عَلَيهَا «رَاحَةٌ وَأَمَان»."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BEDTIME_CLOUD_RIDE,
                    caption = "تَهدِئَةُ الأَنفَاس",
                    text = "أَخَذَ لُؤَيّ ثَلَاثَةَ أَنفَاسٍ بَطِيئَةٍ مَعَ أُغنِيَةِ القِطَارِ الخَافِتَةِ: «شُوو.. شُوو.. نَم يَا صَغِيرِي بِسَلَامٍ»."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BEDTIME_SWEET_DREAMS,
                    caption = "الوُصُولُ إِلَى مَرفَإِ الأَحلَام",
                    text = "تَوَقَّفَ القِطَارُ عِندَ مَدِينَةِ الأَحلَامِ السَّعِيدَةِ، وَأَغمَضَ لُؤَيّ عَينَيهِ وَهُوَ يَبتَسِمُ فِي نَومٍ عَمِيقٍ وَمُرِيحٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا فَعَلَ الأَرنَبُ لُؤَيّ قَبلَ رُكُوبِ قِطَارِ النَّومِ؟",
                    options = listOf("غَسَلَ أَسنَانَهُ وَرَتَّبَ حِذَاءَهُ", "قَفَزَ فِي الحَدِيقَةِ", "شَرِبَ عَصِيرًا بَارِدًا فِي الشَّارِع"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا كُتِبَ عَلَى تَذكِرَةِ لُؤَيّ الذَّهَبِيَّةِ؟",
                    options = listOf("رَاحَةٌ وَأَمَان", "سِبَاقٌ سَرِيع", "جَرَسُ المَدرَسَة"),
                    correctIndex = 0
                )
            )
        ),

        // 4. حكاية الوسادة السحرية (5-6 سنوات، 6 صفحات)
        Story(
            id = "story_bedtime_magic_pillow",
            title = "حِكَايَةُ الوِسَادَةِ السِّحرِيَّة",
            subtitle = "كيف تحول الأفكار الجميلة قبل النوم وسادة نورة إلى بوابة للحكايات الهادئة",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.BEDTIME,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            moral = "الأفكار الطيبة قبل النوم تصنع أحلاماً رائعة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BEDTIME_MAGIC_PILLOW,
                    caption = "هَدِيَّةُ الجَدَّةِ الدَّافِئَة",
                    text = "خَاطَتِ الجَدَّةُ لِلبُومَةِ الصَّغِيرَةِ نُورَةَ وِسَادَةً بَنَفسَجِيَّةً نَاعِمَةً مُطَرَّزَةً بِهِلَالٍ ذَهَبِيٍّ صَغِيرٍ فِي زَاوِيَتِهَا."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.BEDTIME_WINDOW,
                    caption = "سُؤَالُ قَبلَ النَّوم",
                    text = "قَالَتِ الجَدَّةُ بِحَنَانٍ: «هَذِهِ الوِسَادَةُ سِحرِيَّةٌ؛ عِندَمَا تَهمِسِينَ لَهَا بِأَجمَلِ لَحظَةٍ فِي يَومِكِ، تَأخُذُكِ إِلَى أَحلَامٍ هَادِئَةٍ!»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BEDTIME_MOON_BOAT,
                    caption = "هَمسَةُ الامتِنَان",
                    text = "وَضَعَت نُورَةُ رَأسَهَا فِوقَ الوِسَادَةِ وَهَمَسَت: «شُكرًا لِأنَّنِي سَاعَدتُ صَدِيقِي اليَومَ وَتَعَلَّمتُ كَلِمَةً جَدِيدَةً»."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BEDTIME_STAR_COUNTING,
                    caption = "تَلَألُؤُ النُّجُومِ المُرِيح",
                    text = "فَجأَةً، شَعَرَت نُورَةُ بِدِفءٍ نَاعِمٍ يُحِيطُ بِهَا وَرَأَت فِي خَيَالِهَا نُجُومًا تَرسُمُ قَلبًا أَبيَضَ فِي السَّمَاءِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BEDTIME_HAMMOCK,
                    caption = "سَكِينَةٌ عَمِيقَة",
                    text = "ارْتَخَت أَجنِحَتُهَا الصَّغِيرَةُ وَهَدَأَ قَلبُهَا تَمَامًا، وَشَعَرَت بِطُمَأنِينَةٍ تَملَأُ الغُرفَةَ بِالحُبِّ وَالأَمَانِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.BEDTIME_SWEET_DREAMS,
                    caption = "سِرُّ السِّحرِ الحَقِيقِيّ",
                    text = "نَامَت نُورَةُ بِسَلَامٍ، وَفَهِمَت أَنَّ السِّحرَ لَيسَ فِي القُمَاشِ، بَل فِي القَلبِ الشَّاكِرِ الَّذِي يَمتَلِئُ بِالْخَيرِ قَبلَ النَّومِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا طَرَّزَتِ الجَدَّةُ فِي زَاوِيَةِ الوِسَادَةِ؟",
                    options = listOf("هِلَالًا ذَهَبِيًّا صَغِيرًا", "دَرَّاجَةً حَمرَاءَ", "سَفِينَةً كَبِيرَةً"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا السِّرُّ الَّذِي جَعَلَ الوِسَادَةَ تَجلِبُ أَحلَامًا سَعِيدَةً؟",
                    options = listOf("أَفكَارُ الامتِنَانِ وَالشُّكرِ قَبلَ النَّوم", "الأَلوَانُ الثَّقِيلَة", "السَّهَرُ حَتَّى الفَجر"),
                    correctIndex = 0
                )
            )
        )
    )
}
