package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object SpaceAdventuresPack {

    val all: List<Story> = listOf(
        // 1. رحلة إلى كوكب الألوان (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_space_color_planet",
            title = "رِحلَةٌ إِلَى كَوكَبِ الأَلوَان",
            subtitle = "مغامرة مبهجة لاكتشاف سر الألوان المضيئة في الفضاء البعيد",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.SPACE,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "الإبداع ومشاركة الفرح يلونان حياتنا بالسعادة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.SPACE_LAUNCHPAD,
                    caption = "خُوذَةُ الرَّسَّامِ الصَّغِير",
                    text = "أَخَذَ الأَرنَبُ لُؤَيّ عُلبَةَ أَلوَانِهِ وَمَركَبَتَهُ الصَّغِيرَةَ، ثُمَّ انطَلَقَ مِن مَنَصَّةِ الحَدِيقَةِ بَاحثًا عَن كَوكَبٍ يَهمِسُ النَّاسُ بِأَنَّهُ يَتَلَألَأُ بِكُلِّ أَلوَانِ الطَّيفِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SPACE_METEOR_SHOWER,
                    caption = "شُهُبٌ تَرسُمُ الطَّرِيق",
                    text = "فِي الطَّرِيقِ، مَرَّت أَمَامَهُ شُهُبٌ ذَهَبِيَّةٌ وَوَردِيَّةٌ تَترُكُ خَلفَهَا خُطُوطًا مُضِيئَةً فِي السَّمَاءِ، فَتَبِعَهَا لُؤَيّ بِحَمَاسٍ وَابتِسَامَةٍ عَرِيضَةٍ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SPACE_COLOR_PLANET,
                    caption = "كَوكَبُ الأَلوَانِ البَاسِم",
                    text = "عِندَمَا هَبَطَ لُؤَيّ، دُهِشَ! كَانَتِ التِّلَالُ بَنَفسَجِيَّةً نَاعِمَةً وَالغُيُومُ صَفرَاءَ دَافِئَةً، بَينَمَا تَقَافَزَت كُرَاتٌ ضَوئِيَّةٌ زَرقَاءُ تُرَحِّبُ بِالضَّيفِ اللَّطِيفِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SPACE_PLANET_GARDEN,
                    caption = "حَدِيقَةُ اللَّوحَاتِ الحَيَّة",
                    text = "التَقَى لُؤَيّ بِكُوكَبٍ صَغِيرٍ حَزِينٍ فَقَدَ لَونَهُ الأَخضَرَ، فَأَخرَجَ فُرشَاتَهُ وَرَسَمَ مَعَ سُكَّانِ الكَوكَبِ حَدِيقَةً مِنَ الزُّهُورِ المُضِيئَةِ حَتَّى عَادَ إِلَيهِ البَهَاءُ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SPACE_ROCKET_FLIGHT,
                    caption = "هَدِيَّةُ قَوسِ قُزَح",
                    text = "قَبلَ أَن يَعُودَ إِلَى الأَرضِ، أَهدَاهُ أَصدِقَاءُ الكَوكَبِ قَلَمًا فِضِّيًّا يَرسُمُ نُجُومًا لَامِعَةً، فَأَدرَكَ لُؤَيّ أَنَّ أَجمَلَ لَونٍ فِي الكَونِ هُوَ لَونُ المُشَارَكَةِ وَالعَطَاءِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا أَخَذَ الأَرنَبُ لُؤَيّ مَعَهُ فِي رِحلَتِهِ إِلَى كَوكَبِ الأَلوَانِ؟",
                    options = listOf("عُلبَةَ أَلوَانِهِ", "حَقِيبَةَ رَملٍ", "مِظَلَّةً مَعدَنِيَّةً"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيفَ سَاعَدَ لُؤَيّ الكَوكَبَ الصَّغِيرَ الَّذِي فَقَدَ لَونَهُ؟",
                    options = listOf("رَسَمَ مَعَ أَصدِقَائِهِ حَدِيقَةَ زُهُورٍ مُضِيئَةً", "أَغلَقَ نَافِذَةَ المَركَبَةِ", "غَادَرَ بِسُرعَةٍ"),
                    correctIndex = 0
                )
            )
        ),

        // 2. القمر المفقود (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_space_missing_moon",
            title = "سِرُّ القَمَرِ المَفقُود",
            subtitle = "تحقيق فضائي ممتع مع البومة نورة لحل لغز اختفاء القمر الصغير",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.SPACE,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            moral = "الملاحظة الدقيقة والهدوء يكشفان حقيقة الأشياء",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.DESERT_OBSERVATORY,
                    caption = "بَلَاغٌ مِنَ المَرصَد",
                    text = "فِي مَسَاءِ العِيدِ الكَونِيِّ، نَظَرَتِ البُومَةُ الفَلَكِيَّةُ نُورَةُ مِن مِرصَدِهَا فَلَاحَظَت أَنَّ القَمَرَ الصَّغِيرَ لَكَوكَبِ الزُّمُرُّدِ قَدِ اختَفَى مِن مَكَانِهِ المُعتَادِ!"
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SPACE_ROCKET_FLIGHT,
                    caption = "انطِلَاقُ البَحث",
                    text = "فَحَصَت نُورَةُ خَرِيطَةَ المَدَارَاتِ وَرَكِبَت مَركَبَتَهَا الهَادِئَةَ لِتَتَبَّعَ الأَثَرَ الضَّوئِيَّ الَّذِي خَلَّفَهُ القَمَرُ الفِضِّيُّ بَينَ الكَوَاكِبِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SPACE_NEBULA_STARS,
                    caption = "سِتَارُ السَّدِيمِ الأُرجُوَانِيّ",
                    text = "عِندَمَا وَصَلَت إِلَى سَحَابَةٍ كَثِيفَةٍ مِنَ الغُبَارِ النَّجمِيِّ، سَمِعَت ضَحِكًا نَاعِمًا. لَم يَكُنِ القَمَرُ ضَائِعًا؛ بَل كَانَ يَختَبِئُ خَلفَ غَيمَةِ السَّدِيمِ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SPACE_MOON_CRATER,
                    caption = "لِعْبَةُ الِاختِبَاء",
                    text = "شَرَحَ القَمَرُ الصَّغِيرُ بِخَجَلٍ أَنَّهُ خَافَ أَلَّا يَلحَظَ أَحَدٌ نُورَهُ الخَافِتَ بِجَانِبِ النُّجُومِ الكَبِيرَةِ، فَظَنَّت نُورَةُ أَنَّ عَلَيهَا طَمأَنَتَهُ بِلُطفٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SPACE_STAR_STATION,
                    caption = "كُلُّ نُورٍ لَهُ قِيمَة",
                    text = "أَخبَرَتهُ نُورَةُ أَنَّ ضَوءَهُ الفِضِّيَّ يَهدِي السُّفُنَ وَيُفرِحُ الأَطفَالَ كُلَّ لَيلَةٍ. عَادَ القَمَرُ إِلَى مَدَارِهِ فَرِحًا وَأَضَاءَ السَّمَاءَ كُلَّهَا."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "أَينَ وَجَدَتِ البُومَةُ نُورَةُ القَمَرَ المَفقُودَ؟",
                    options = listOf("خَلفَ سَحَابَةِ السَّدِيمِ الأُرجُوَانِيّ", "تَحتَ مِيَاهِ المُحِيط", "دَاخِلَ حَدِيقَةِ القَريَة"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "لِمَاذَا اختَبَأَ القَمَرُ الصَّغِيرُ؟",
                    options = listOf("لِأَنَّهُ ظَنَّ أَنَّ نُورَهُ صَغِيرٌ وَغَيرُ مُهِمّ", "لِأَنَّهُ فَقَدَ دَفتَرَهُ", "لِأَنَّهُ أَرَادَ السَّفرَ بِالقِطَار"),
                    correctIndex = 0
                )
            )
        ),

        // 3. رائد الفضاء الصغير (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_space_little_astronaut",
            title = "رَائِدُ الفَضَاءِ الصَّغِير",
            subtitle = "حكاية مشوّقة عن خطوات الدب كوكو الأولى خارج المركبة الفضائية",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.SPACE,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.BEAR,
            readingMinutes = 4,
            moral = "النظام والاستعداد الجيد يحققان أكبر الأحلام",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.SPACE_LAUNCHPAD,
                    caption = "قَائِمَةُ الِاستِعدَاد",
                    text = "حَلُمَ الدُّبُّ الصَّغِيرُ كُوكُو بِأَن يَصِيرَ رَائِدَ فَضَاءٍ. تَدَرَّبَ كُلَّ صَبَاحٍ عَلَى القَفزِ بِخِفَّةٍ وَتَرتِيبِ خُوذَتِهِ وَمَعلُومَاتِهِ بِنِظَامٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SPACE_ROCKET_FLIGHT,
                    caption = "عَبرَ الغِلَافِ السَّمَاوِيّ",
                    text = "جَاءَ يَومُ الرِّحلَةِ التَّدرِيبِيَّةِ! رَبَطَ كُوكُو حِزَامَ الأَمَانِ وَرَاقَبَ الغُيُومَ البَيضَاءَ تَبتَعِدُ تَحتَ الصَّارُوخِ حَتَّى ظَهَرَ الفَضَاءُ الوَاسِعُ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SPACE_ASTRONAUT_WALK,
                    caption = "السَّيرُ فِي انعِدَامِ الوَزن",
                    text = "فَتَحَ كُوكُو بَابَ المَركَبَةِ وَطَفَا فِي الفَضَاءِ كَأَنَّهُ رِيشَةٌ! نَظَرَ إِلَى كَوكَبِ الأَرضِ الأَزرَقِ الجَمِيلِ وَهَمَسَ: «مَا أَروَعَ بَيتَنَا الكَبِير!»."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SPACE_STAR_STATION,
                    caption = "مُهِمَّةُ الإِصلَاح",
                    text = "سَاعَدَ كُوكُو قَائِدَ المَحَطَّةِ فِي تَثبِيتِ لَوحٍ شَمسِيٍّ صَغِيرٍ بِاستِخدَامِ المِفتَاحِ الخَاصِّ، فَعَادَتِ الأَضوَاءُ الدَّاخِلِيَّةُ تَعمَلُ بِكَفَاءَةٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SPACE_METEOR_SHOWER,
                    caption = "شَارَةُ الرَّائِدِ الصَّغِير",
                    text = "شَاهَدَ كُوكُو عَرضًا رَائِعًا لِلشُّهُبِ مِن نَافِذَةِ المَركَبَةِ، وَحَصَلَ عَلَى نَجمَةِ «رَائِدِ الفَضَاءِ المُنَظَّمِ» قَبلَ عَودَتِهِ بِسَلَامٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَيفَ شَعَرَ الدُّبُّ كُوكُو عِندَمَا سَارَ فِي الفَضَاءِ؟",
                    options = listOf("طَفَا بِخِفَّةٍ كَأَنَّهُ رِيشَةٌ", "غَاصَ فِي المَاءِ", "تَدَحرَجَ عَلَى العُشب"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا المُهِمَّةُ الَّتِي سَاعَدَ كُوكُو فِي إِنجَازِهَا بِالمَحَطَّةِ؟",
                    options = listOf("تَثبِيتُ لَوحٍ شَمسِيٍّ صَغِيرٍ", "سَقيُ أَشجَارِ الغَابَة", "طَهوُ الكَعك"),
                    correctIndex = 0
                )
            )
        ),

        // 4. محطة النجوم السرية (9-10 سنوات، 6 صفحات)
        Story(
            id = "story_space_secret_station",
            title = "مَحَطَّةُ النُّجُومِ السِّرِّيَّة",
            subtitle = "مغامرة علمية شيّقة مع الثعلب زيد لفك شيفرة المجرّة البعيدة",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.SPACE,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            moral = "العلم والمثابرة وروح الفريق تصنع أعظم الاكتشافات",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.DESERT_TENT,
                    caption = "الإِشَارَةُ المُتَقَطِّعَة",
                    text = "بَينَمَا كَانَ الثَّعلَبُ البَاحِثُ زَيد يُرَاقِبُ السَّمَاءَ بِجِهَازِ الِاستِقبَالِ اللَّاسِلكِيِّ، التَقَطَ نَبضَاتٍ ضَوئِيَّةً مُنتَظِمَةً تَأتِي مِن خَلفِ القَمَرِ الرَّابِعِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SPACE_LAUNCHPAD,
                    caption = "تَجهِيزُ البَعثَةِ العِلمِيَّة",
                    text = "حَزَمَ زَيد حَاسُوبَهُ المَحمُولَ وَخَرَائِطَ الجَاذِبِيَّةِ، وَاستَعَدَّ لِرِحلَةٍ طَوِيلَةٍ بِرِفقَةِ الرُّوبُوتِ المُسَاعِدِ «بَرق» إِلَى مَوقِعِ الإِشَارَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SPACE_ASTRONAUT_WALK,
                    caption = "البَوَّابَةُ المَدارِيَّة",
                    text = "بَعدَ تَجَاوُزِ حِزَامِ الكُوَيْكِبَاتِ بِمَهَارَةٍ، رَأَى زَيد قُبَّةً بَلُّورِيَّةً صَامِتَةً تَسبَحُ فِي الفَضَاءِ؛ إِنَّهَا مَحَطَّةُ النُّجُومِ القَدِيمَةُ الَّتِي تَبحَثُ عَنهَا كُتُبُ الفَلَكِ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SPACE_STAR_STATION,
                    caption = "لُغزُ البَلُّورَةِ الشَّمسِيَّة",
                    text = "دَخَلَ زَيد المَحَطَّةَ فَوَجَدَ أَنَّ السَّاعَةَ الضَّوئِيَّةَ تَوَقَّفَت بِسَبَبِ تَرَاكُمِ الغُبَارِ الكَونِيِّ عَلَى المَرَايَا العَاكِسَةِ، مِمَّا أَضعَفَ طَاقَتَهَا."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SPACE_COLOR_PLANET,
                    caption = "عَودَةُ الأَرشِيفِ الكَونِيّ",
                    text = "تَعَاوَنَ زَيد وَبَرق عَلَى تَنظِيفِ المَرَايَا وَضَبطِ زَاوِيَةِ النُّورِ، فَانفَتَحَت شَاشَاتُ المَحَطَّةِ وَعَرَضَت صُوَرًا مَذهِلَةً لِكَوَاكِبَ بَعِيدَةٍ تَنبِضُ بِالأَلوَانِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.SPACE_NEBULA_STARS,
                    caption = "رِسَالَةُ المُستَقبَل",
                    text = "نَسَخَ زَيد البَيَانَاتِ العِلمِيَّةَ وَأَرسَلَهَا إِلَى مَرَاصِدِ الأَرضِ، لِتَبقَى مَحَطَّةُ النُّجُومِ مَنَارَةً لِلعُلَمَاءِ الصِّغَارِ فِي كُلِّ مَكَانٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا السَّبَبُ الَّذِي أَوقَفَ السَّاعَةَ الضَّوئِيَّةَ فِي المَحَطَّةِ السِّرِّيَّةِ؟",
                    options = listOf("تَرَاكُمُ الغُبَارِ الكَونِيِّ عَلَى المَرَايَا", "نَفَادُ الوَرَقِ وَالأَقلَام", "سُقُوطُ الثَّلجِ فِي الصَّحرَاء"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا عَرَضَت شَاشَاتُ المَحَطَّةِ بَعدَ عَودَةِ الطَّاقَةِ؟",
                    options = listOf("صُوَرًا لِكَوَاكِبَ بَعِيدَةٍ وَبَيَانَاتٍ عِلمِيَّةً", "وَصفَةَ حَسَاءِ الجَزَر", "خَرِيطَةَ حَدِيقَةِ الحَيَوَان"),
                    correctIndex = 0
                )
            )
        )
    )
}
