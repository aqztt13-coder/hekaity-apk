package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryChoice
import com.example.data.StoryPage

object CoreSpaceSeaStories {

    val all: List<Story> = listOf(
        // 1. INTERACTIVE ADVENTURE #1: Space Rocket Choice Adventure (5-6 / 7-8 years)
        Story(
            id = "interactive_space_rocket",
            title = "رِحلَةُ الصَّارُوخِ الذَّهَبِيِّ إِلَى كَوكَبِ الأَحلَام",
            subtitle = "مغامرة فضائية تفاعلية — اختر مسار المركبة واكتشف أسرار الكون!",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.SPACE,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            isInteractive = true,
            moral = "الشجاعة والاختيار الحكيم يفتحان أمامنا عوالم جديدة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    pageId = "start",
                    sceneType = SceneType.SPACE_LAUNCHPAD,
                    caption = "الاستِعدَادُ لِلإِقلَاع",
                    text = "ارتَدَتِ البُومَةُ نُورَةُ خُوذَتَهَا الفَضَائِيَّةَ البَرَّاقَةَ وَصَعِدَت إِلَى الصَّارُوخِ الذَّهَبِيِّ. عَدَّت مَعَ أَصدِقَائِهَا: «ثَلَاثَة.. اثنَان.. وَاحِد.. انطِلَاق!»، فَارتَفَعَ الصَّارُوخُ نَحوَ النُّجُومِ.",
                    nextPageId = "choice1"
                ),
                StoryPage(
                    pageNumber = 2,
                    pageId = "choice1",
                    sceneType = SceneType.SPACE_ROCKET_FLIGHT,
                    caption = "مُفتَرَقُ المَجَرَّة",
                    text = "أَمامَ الصَّارُوخِ طَرِيقَانِ مَليئَانِ بِالإِثَارَةِ: قَمَرٌ فِضِّيٌّ يَبعَثُ إِشَارَةً ضَوئِيَّةً غَرِيبَةً، وَسَدِيمٌ مُلَوَّنٌ تَسبَحُ فِيهِ الشُّهُبُ المُضِيئَةُ. أَينَ تَختَارُ أَن تَتَّجِهَ نُورَةُ؟",
                    choices = listOf(
                        StoryChoice(
                            label = "اهبِط عَلَى القَمَرِ الفِضِّيّ",
                            targetPageId = "moon_path",
                            accent = StoryAccent.SKY_BLUE
                        ),
                        StoryChoice(
                            label = "استَكشِف سَدِيمَ النُّجُومِ المُلَوَّنَة",
                            targetPageId = "nebula_path",
                            accent = StoryAccent.CORAL_PINK
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "moon_path",
                    sceneType = SceneType.SPACE_MOON_CRATER,
                    caption = "فَوَّهَةُ القَمَرِ اللَّامِعَة",
                    text = "هَبَطَت نُورَةُ بِخِفَّةٍ عَلَى القَمَرِ الفِضِّيِّ، فَوَجَدَت رُوبُوتًا صَغِيرًا فَقَدَ بَطَّارِيَّتَهُ الشَّمسِيَّةَ. سَاعَدَتهُ نُورَةُ فِي تَركِيبِ الخَلِيَّةِ الضَّوئِيَّةِ حَتَّى أَضَاءَ مِن جَدِيدٍ بِسَعَادَةٍ.",
                    choices = listOf(
                        StoryChoice(
                            label = "اتَّجِه مَعَ الرُّوبُوتِ لِكُوكَبِ الحَدَائِق",
                            targetPageId = "end_garden",
                            accent = StoryAccent.FRESH_GREEN
                        ),
                        StoryChoice(
                            label = "سَاعِدهُ فِي إِصلاحِ المِرصَدِ القَمَرِيّ",
                            targetPageId = "end_station",
                            accent = StoryAccent.WARM_ORANGE
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "nebula_path",
                    sceneType = SceneType.SPACE_NEBULA_STARS,
                    caption = "سَدِيمُ الأَلوَانِ السَّاحِر",
                    text = "حَلَّقَت نُورَةُ دَاخِلَ السَّدِيمِ الأُرجُوَانِيِّ حَيثُ تَتَرَاقَصُ بَلُّورَاتُ الجَلِيدِ الفَضَائِيَّةُ كَقَوسِ قُزَحٍ لَامِعٍ. التَقَطَت صُورًا رَائِعَةً وَسَمِعَت نَغمَةً هَادِئَةً مِن بَعِيدٍ.",
                    choices = listOf(
                        StoryChoice(
                            label = "اتَّبِعِ النَّغمَةَ نَحوَ مَحَطَّةِ النُّجُوم",
                            targetPageId = "end_station",
                            accent = StoryAccent.DEEP_PURPLE
                        ),
                        StoryChoice(
                            label = "ازرَع بَذرَةَ نَورٍ فِي كُوكَبِ الحَدَائِق",
                            targetPageId = "end_garden",
                            accent = StoryAccent.FRESH_GREEN
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_garden",
                    sceneType = SceneType.SPACE_PLANET_GARDEN,
                    caption = "النِّهَايَةُ الأُولَى: كُوكَبُ الزُّهُورِ المُضِيئَة",
                    text = "وَصَلَت نُورَةُ إِلَى كُوكَبِ الأَحلَامِ الخَضِرِ حَيثُ تُزهِرُ الأَزهَارُ تَحتَ ضَوءِ النُّجُومِ. غَرَسَت نَبتَةً صَغِيرَةً تَحمِلُ اسمَهَا، وَعَادَت إِلَى الأَرضِ بَعدَ أَن صَنَعَت صَدَاقَةً كَونِيَّةً لَا تُنسَى!",
                    isEnding = true
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_station",
                    sceneType = SceneType.SPACE_STAR_STATION,
                    caption = "النِّهَايَةُ الثَّانِيَة: حَارِسَةُ المَرصَدِ الذَّهَبِيّ",
                    text = "فِي مَحَطَّةِ النُّجُومِ المُضِيئَةِ، تَسَلَّمَت نُورَةُ وِسَامَ «مُستَكشِفَةِ المَجَرَّةِ» مِن فَرِيقِ الفَضَاءِ. وَأَضَاءَ الصَّارُوخُ الذَّهَبِيُّ السَّمَاءَ فِي رِحلَةِ العَودَةِ السَّعِيدَةِ إِلَى البَيتِ!",
                    isEnding = true
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا لونُ الصَّارُوخِ الَّذِي رَكِبَتهُ البُومَةُ نُورَةُ؟",
                    options = listOf("الصَّارُوخُ الذَّهَبِيّ", "الصَّارُوخُ الأَسوَد", "الصَّارُوخُ الرَّمَادِيّ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا تَعَلَّمنَا مِن مُغَامَرَةِ نُورَةَ الفَضَائِيَّةِ؟",
                    options = listOf("الخَوفَ مِنَ السَّمَاء", "الشَّجَاعَةَ وَحُبَّ الاستِكشَاف", "تَركَ الأَصدِقَاء"),
                    correctIndex = 1
                )
            )
        ),

        // 2. Space Adventure (9-10 years, 5 pages)
        Story(
            id = "story_space_observatory",
            title = "مُستَكشِفُ النُّجُومِ وَالبُوصَلَةُ السِّحرِيَّة",
            subtitle = "رحلة علم وخيال في الصحراء الذهبية لاكتشاف خرائط السماء",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.SPACE,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            moral = "الفضول العلمي والشجاعة يفتحان أبواب المعرفة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.DESERT_TENT,
                    caption = "خَيمَةُ الفَلَكِ فِي الصَّحرَاء",
                    text = "فِي مَسَاءٍ صَافٍ بِصَحرَاءِ الرِّمَالِ الذَّهَبِيَّةِ، فَتَحَ الثَّعلَبُ المُستَكشِفُ زَيد دَفتَرَ خَرَائِطِ النُّجُومِ. كَانَ يَحلُمُ بِرُؤيَةِ كَوكَبَةِ النَّسرِ الطَّائِرِ مِن فَوقِ تَلِّ المَرصَدِ القَدِيمِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.DESERT_COMPASS_GLOW,
                    caption = "بُوصَلَةُ الجَدِّ العَجِيبَة",
                    text = "أَخرَجَ زَيد بُوصَلَةً نُحَاسِيَّةً أَهدَاهَا لَهُ جَدُّهُ العَالِمُ. عِندَمَا سَقَطَ ضَوءُ الهِلَالِ عَلَيهَا، تَوَهَّجَت إِبرَتُهَا بِضَوءٍ ذَهَبِيٍّ هَادِئٍ وَأَشَارَت نَحوَ الشَّمَالِ الشَّرقِيِّ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.DESERT_OBSERVATORY,
                    caption = "قُبَّةُ المَرصَدِ القَدِيم",
                    text = "تَسَلَّقَ زَيد التَّلَّ بِثَبَاتٍ حَتَّى وَصَلَ إِلَى المَرصَدِ الحَجَرِيِّ وَنَظَرَ عَبرَ التِّلِيسكُوبِ النُّحَاسِيِّ الكَبِيرِ. رَأَى حَلَقَاتِ زُحَلَ اللَّامِعَةَ وَأَقمَارَ المُشتَرِي تَدُورُ بِتَنَاغُمٍ عَجِيبٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SPACE_NEBULA_STARS,
                    caption = "أَلوَانُ المَجَرَّةِ البَعِيدَة",
                    text = "أَدارَ زَيد عَدَسَةَ التِّلِيسكُوبِ قَلِيلًا، فَشَاهَدَ سَحَابَةً مِنَ الغُبَارِ الكَونِيِّ تَتَلَألَأُ كَالجَوَاهِرِ السَّمَاوِيَّةِ. دَوَّنَ كُلَّ الأَلوَانِ وَالزَّوَايَا بِدِقَّةٍ فِي دَفتَرِهِ الصَّغِيرِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.DESERT_CONSTELLATIONS,
                    caption = "خَرِيطَةُ المَعرِفَةِ الجَدِيدَة",
                    text = "فِي الصَّبَاحِ، شَارَكَ زَيد رُسُومَاتِهِ مَعَ أَصدِقَائِهِ فِي المَدرَسَةِ. وَأَيقَنَ أَنَّ البُوصَلَةَ الحَقِيقِيَّةَ هِيَ حُبُّ التَّعَلُّمِ وَالشَّغَفُ بِاستِكشَافِ عَجَائِبِ الكَونِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "بِمَاذَا نَظَرَ زَيد إِلَى حَلَقَاتِ زُحَلَ فِي المَرصَدِ؟",
                    options = listOf("بِالتِّلِيسكُوبِ النُّحَاسِيِّ", "بِمِظَلَّةٍ مُلَوَّنَةٍ", "بِمِلعَقَةٍ فِضِّيَّةٍ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الشَّيءُ الَّذِي أَشَارَ لِزَيد نَحوَ طَرِيقِ المَرصَدِ؟",
                    options = listOf("قَارِبٌ وَرَقِيّ", "البُوصَلَةُ النُّحَاسِيَّةُ", "حِذَاءٌ طَائِر"),
                    correctIndex = 1
                )
            )
        ),

        // 3. Space Adventure (5-6 years, 5 pages)
        Story(
            id = "story_space_little_moon",
            title = "الأَرنَبُ لُؤَيّ وَحَفلُ الكَوَاكِب",
            subtitle = "مغامرة مرحة بين الكواكب المبتسمة في السماء",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.SPACE,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "الاختلاف بيننا يجعل عالمنا أكثر جمالاً وتنوعاً",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.SPACE_LAUNCHPAD,
                    caption = "دَعوَةٌ مِنَ السَّمَاء",
                    text = "فِي مَسَاءٍ هَادِئٍ، سَقَطَت بِطَاقَةُ دَعوَةٍ ذَهَبِيَّةٌ فِي حَدِيقَةِ الأَرنَبِ لُؤَيّ، كُتِبَ عَلَيهَا: «أَنتَ مَدعُوٌّ لِحَفلِ الكَوَاكِبِ الكَبِيرِ!»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SPACE_ROCKET_FLIGHT,
                    caption = "فِي طَرِيقِ المَجَرَّة",
                    text = "انطَلَقَ لُؤَيّ بِمَركَبَتِهِ الزَّرقَاءِ السَّرِيعَةِ. فِي الطَّرِيقِ، لَوَّحَ لِلقَمَرِ المُبتَسِمِ وَتَسَابَقَ مَعَ شِهَابٍ صَغِيرٍ يَضحَكُ فِي الفَضَاءِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SPACE_MOON_CRATER,
                    caption = "كُوكَبُ المَرِّيخِ الأَحمَر",
                    text = "تَوَقَّفَ لُؤَيّ عِندَ كَوكَبٍ أَحمَرَ نَاعِمِ الرِّمَالِ، وَأَخَذَ مَعَهُ حَجرًا فِضِّيًّا يَلمَعُ هَدِيَّةً لِأَصدِقَائِهِ فِي الحَفلِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SPACE_STAR_STATION,
                    caption = "طَاوِلَةُ النُّجُومِ المُضِيئَة",
                    text = "فِي الحَفلِ، قَدَّمَ كُلُّ كَوكَبٍ شَيئًا مُمَيَّزًا: زُحَلُ قَدَّمَ حَلَقَاتِهِ الرَّاقِصَةَ، وَالشَّمسُ نَشَرَتِ الدِّفءَ وَالنُّورَ عَلَى الجَمِيعِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SPACE_PLANET_GARDEN,
                    caption = "أَجمَلُ عَودَة",
                    text = "تَعَلَّمَ لُؤَيّ أَنَّ تَنَوُّعَ الكَوَاكِبِ هُوَ مَا يَصنَعُ جَمَالَ السَّمَاءِ، ثُمَّ عَادَ إِلَى مَنزِلِهِ سَعِيدًا وَقَلبُهُ مَلِيءٌ بِالِامتِنَانِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "أَينَ ذَهَبَ الأَرنَبُ لُؤَيّ فِي مَركَبَتِهِ الزَّرقَاءِ؟",
                    options = listOf("إِلَى حَفلِ الكَوَاكِب", "إِلَى مَحلِّ الخَبَّاز", "إِلَى مَحَطَّةِ القِطَار"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا أَخَذَ لُؤَيّ هَدِيَّةً مِنَ الكَوكَبِ الأَحمَرِ؟",
                    options = listOf("حَجرًا فِضِّيًّا يَلمَعُ", "سَلَّةَ جَزَرٍ", "قَبَّعَةً صُوفِيَّةً"),
                    correctIndex = 0
                )
            )
        ),

        // 4. INTERACTIVE ADVENTURE #2: Deep Sea Mystery (5-6 years)
        Story(
            id = "interactive_deep_sea_pearl",
            title = "سِرُّ اللُّؤلُؤَةِ المُضِيئَةِ فِي أَعمَاقِ البِحَار",
            subtitle = "مغامرة بحرية تفاعلية — غُص مع السلحفاة سلمى واختر طريق الاستكشاف!",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.DEEP_SEA,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.TURTLE,
            readingMinutes = 5,
            isInteractive = true,
            moral = "الحفاظ على البحار ومساعدة الكائنات البحرية واجب نبيل",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    pageId = "start",
                    sceneType = SceneType.SEA_SUBMARINE_DIVE,
                    caption = "غَوصَةٌ فِي القَاعِ الأَزرَق",
                    text = "رَكِبَتِ السُّلحَفَاةُ سَلمَى غَوَّاصَةً صَفراءَ زُجَاجِيَّةً تَسبَحُ بِهُدُوءٍ تَحتَ الأَموَاجِ. رَأَت ضَوءًا لُؤلُؤِيًّا نَاعِمًا يَلمَعُ فِي الأَعمَاقِ وَأَسماكًا مُلَوَّنَةً تُشِيرُ إِلَيهَا.",
                    nextPageId = "choice1"
                ),
                StoryPage(
                    pageNumber = 2,
                    pageId = "choice1",
                    sceneType = SceneType.SEA_CORAL_PALACE,
                    caption = "مُفتَرَقُ المَرجَان",
                    text = "وَجَدَت سَلمَى أَمَامَهَا مَسَارَينِ عَجِيبَينِ: كَهفَ مَرجَانٍ يَتلَألَأُ بِاللَّونِ الفَيرُوزِيِّ، وَسَفِينَةً خَشَبِيَّةً قَدِيمَةً تَحُومُ حَولَهَا الدَّلَافِينُ. أَيَّ طَرِيقٍ تَختَارُ؟",
                    choices = listOf(
                        StoryChoice(
                            label = "ادخُل كَهفَ المَرجَانِ المُضِيء",
                            targetPageId = "cave_path",
                            accent = StoryAccent.CORAL_PINK
                        ),
                        StoryChoice(
                            label = "اتَّبِعِ الدَّلفِينَ نَحوَ السَّفِينَةِ الغَارِقَة",
                            targetPageId = "ship_path",
                            accent = StoryAccent.SKY_BLUE
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "cave_path",
                    sceneType = SceneType.SEA_PEARL_CAVE,
                    caption = "كَهفُ اللُّؤلُؤِ السَّاحِر",
                    text = "دَاخِلَ الكَهفِ، التَقَت سَلمَى بِمَحَارَةٍ كَبِيرَةٍ تَحمِي لُؤلُؤَةً مُضِيئَةً تَنشُرُ الدِّفءَ فِي المَاءِ. أَهدَتِ المَحَارَةُ سَلمَى خَرِيطَةً صَدَفِيَّةً لِحِمَايَةِ الشُّعَبِ المَرجَانِيَّةِ.",
                    choices = listOf(
                        StoryChoice(
                            label = "سَاعِدِ الحُوتَ اللَّطِيفَ فِي تَنظِيفِ القَاع",
                            targetPageId = "end_whale",
                            accent = StoryAccent.FRESH_GREEN
                        ),
                        StoryChoice(
                            label = "احمِلِ الخَرِيطَةَ لِحَدِيقَةِ البَحرِ المُلَوَّنَة",
                            targetPageId = "end_garden",
                            accent = StoryAccent.WARM_ORANGE
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "ship_path",
                    sceneType = SceneType.SEA_SUNKEN_SHIP,
                    caption = "السَّفِينَةُ الخَشَبِيَّةُ القَدِيمَة",
                    text = "بِجَانِبِ السَّفِينَةِ، سَاعَدَت سَلمَى دَلفِينًا صَغِيرًا عَلِقَت زَعنَفَتُهُ بِشَبَكَةٍ قَدِيمَةٍ. قَفَزَ الدَّلفِينُ فَرَحًا وَدَلَّهَا عَلَى صُندُوقٍ يَحفَظُ بُذُورَ المَرجَانِ النَّادِرَةِ!",
                    choices = listOf(
                        StoryChoice(
                            label = "ازرَع بُذُورَ المَرجَانِ فِي الحَدِيقَةِ البَحرِيَّة",
                            targetPageId = "end_garden",
                            accent = StoryAccent.FRESH_GREEN
                        ),
                        StoryChoice(
                            label = "غَنِّ مَعَ الحُوتِ الكَبِيرِ أُغنِيَةَ البَحر",
                            targetPageId = "end_whale",
                            accent = StoryAccent.DEEP_PURPLE
                        )
                    )
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_whale",
                    sceneType = SceneType.SEA_WHALE_SONG,
                    caption = "النِّهَايَةُ الأُولَى: أُغنِيَةُ الحُوتِ الصَّدِيق",
                    text = "التَقَت سَلمَى بِالحُوتِ الأَزرَقِ الحَنُونِ، وَتَعَاوَنَت مَعَ الأَسمَاكِ لِتَبقَى البِحَارُ نَظِيفَةً وَصَافِيَةً. وَغَنَّى الجَمِيعُ مَعًا تَحتَ نُورِ القَمَرِ البَحرِيِّ السَّاحِر!",
                    isEnding = true
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_garden",
                    sceneType = SceneType.SEA_TREASURE_GARDEN,
                    caption = "النِّهَايَةُ الثَّانِيَة: حَدِيقَةُ اللُّؤلُؤِ وَالمَرجَان",
                    text = "ازدَهَرَت حَدِيقَةُ المَرجَانِ بِأَلوَانِهَا الزَّاهِيَةِ بِفَضلِ رِعَايَةِ سَلمَى. وَتَسَلَّمَت مِن مَلِكَةِ الأَسمَاكِ صَدَفَةً ذَهَبِيَّةً كُتِبَ عَلَيهَا: «حَارِسَةُ البَحرِ النَّبِيلَة»!",
                    isEnding = true
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا رَكِبَتِ السُّلحَفَاةُ سَلمَى لِاستِكشَافِ القَاعِ؟",
                    options = listOf("غَوَّاصَةً صَفراءَ زُجَاجِيَّةً", "دَرَّاجَةً هَوَائِيَّةً", "مِنطَادًا وَرقِيًّا"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الوَاجِبُ النَّبِيلُ الَّذِي تَعَلَّمنَاهُ فِي البَحرِ؟",
                    options = listOf("حِمَايَةُ البِحَارِ وَنَظَافَتُهَا", "تَلويثُ المَاءِ", "تَركُ الأَسمَاكِ وَحدَهَا"),
                    correctIndex = 0
                )
            )
        ),

        // 5. Deep Sea Mystery (3-4 years, 5 pages)
        Story(
            id = "story_sea_happy_whale",
            title = "الأَخطَبُوطُ مَرْجَان وَمِهرَجَانُ البَحر",
            subtitle = "قصة لطيفة للأطفال الصغار عن التعاون واللعب تحت الماء",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.DEEP_SEA,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.CAT,
            readingMinutes = 3,
            moral = "مساعدة الأصدقاء تملأ قلوبنا بالضحك والبهجة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ISLAND_BOAT,
                    caption = "فِي القَارِبِ الزُّجَاجِيّ",
                    text = "نَظَرَتِ القِطَّةُ مِيمي مِن قَارِبِهَا الأَبيضِ إِلَى المَاءِ الشَّفَّافِ، فَرَأَت أَسماكًا صَغِيرَةً تَبتَسِمُ لَهَا وَتَقفِزُ بِلُطفٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SEA_CORAL_PALACE,
                    caption = "تَرتِيبُ المِهرَجَان",
                    text = "فِي قَصرِ المَرجَانِ، كَانَ الأَخطَبُوطُ الصَّغِيرُ يَجمَعُ الأَصدَافَ المُلَوَّنَةَ لِزِينَةِ الحَفلِ بِأَذرُعِهِ الثَّمَانِيَةِ المَرِحَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SEA_PEARL_CAVE,
                    caption = "فُقَّاعَاتٌ لَامِعَة",
                    text = "نَفَخَتِ الأَسمَاكُ فُقَّاعَاتٍ كَبِيرَةً تَلمَعُ بِأَلوَانِ قَوسِ قُزَحٍ، فَضَحِكَ الجَمِيعُ وَبَدَأُوا بِتَقَاذُفِهَا بِنَعُومَةٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SEA_WHALE_SONG,
                    caption = "نَغمَةُ الحُوتِ اللَّطِيف",
                    text = "عَزَفَ الحُوتُ الضَّاحِكُ لَحنًا هَادِئًا بِفُقَّاعَاتِ المَاءِ، وَرَقَصَ نَجمُ البَحرِ وَالدَّلفِينُ فِي تَنَاغُمٍ جَمِيلٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SEA_TREASURE_GARDEN,
                    caption = "أَجمَلُ صَدَاقَةٍ بَحرِيَّة",
                    text = "شَكَرَت مِيمي أَصدِقَاءَ البَحرِ عَلَى هَذَا اليَومِ السَّعِيدِ، وَعَادَت إِلَى الشَّاطِئِ وَهِيَ تُرَدِّدُ أُغنِيَةَ الأَموَاجِ اللَّطِيفَةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَم عَدَدُ أَذرُعِ الأَخطَبُوطِ الصَّغِيرِ فِي القِصَّةِ؟",
                    options = listOf("ثَمَانِيَةُ أَذرُعٍ", "ذِرَاعَانِ فَقَط", "عِشرُونَ ذِرَاعًا"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا نَفَخَتِ الأَسمَاكُ فِي الحَفلِ؟",
                    options = listOf("فُقَّاعَاتٍ مُلَوَّنَةً", "رِمَالًا جَافَّةً", "أَورَاقَ شَجَرٍ"),
                    correctIndex = 0
                )
            )
        ),

        // 6. Deep Sea Mystery (9-10 years, 5 pages)
        Story(
            id = "story_sea_coral_map",
            title = "خَرِيطَةُ المَرجَانِ وَالبُوصَلَةُ البَحرِيَّة",
            subtitle = "مغامرة علمية في قاع المحيط لاكتشاف تيارات الماء الدافئة",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.DEEP_SEA,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            moral = "البحث الدقيق والعمل الجماعي يكشفان أعمق الأسرار",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.SEA_SUBMARINE_DIVE,
                    caption = "بَعثَةُ المَرصَدِ البَحرِيّ",
                    text = "انطَلَقَ الثَّعلَبُ البَاحِثُ زَيد فِي غَوَّاصَةِ العُلُومِ المَائِيَّةِ لِتَسجِيلِ حَرَكَةِ التَّيَّارَاتِ الدَّافِئَةِ الَّتِي تَحمِلُ الغِذَاءَ لِلشُّعَبِ المَرجَانِيَّةِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SEA_CORAL_PALACE,
                    caption = "قِيَاسُ الأَلوَانِ وَالضَّوء",
                    text = "لَاحَظَ زَيد أَنَّ جُزءًا مِن حَيدِ المَرجَانِ يَبدُو بَاهِتًا، فَبَدَأَ بِفَحصِ دَرَجَةِ حَرَارَةِ المَاءِ وَقِيَاسِ نَقَائِهِ بِأَجهِزَتِهِ الدَّقِيقَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.SEA_SUNKEN_SHIP,
                    caption = "الِاكتِشَافُ المُهِمّ",
                    text = "بِالقُربِ مِن حُطَامِ مَركَبٍ قَدِيمٍ، اكتَشَفَ أَنَّ تَرَاكُمَ الصُّخُورِ سَدَّ المَمَرَّ المَائِيَّ العَذبَ! فَأَرسَلَ إِشَارَةً إِلَى فَرِيقِ الأَخطَبُوطِ وَالدَّلَافِينِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.SEA_PEARL_CAVE,
                    caption = "فَتحُ مَمَرِّ الحَيَاة",
                    text = "تَعَاوَنَ الجَمِيعُ بِذَكَاءٍ عَلَى تَحرِيكِ الصُّخُورِ الصَّغِيرَةِ بِحَذَرٍ، فَتَدَفَّقَ التَّيَّارُ المَائِيُّ النَّقِيُّ مِن جَدِيدٍ لِيُنعِشَ المَرجَانَ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SEA_TREASURE_GARDEN,
                    caption = "عَودَةُ الأَلوَانِ السَّاحِرَة",
                    text = "عَادَتِ الأَلوَانُ الفَيرُوزِيَّةُ وَالوَردِيَّةُ تَزهُو فِي الحَيدِ المَرجَانِيِّ، وَكَرَّمَت جَمعِيَّةُ عُلَمَاءِ البِحَارِ زَيد عَلَى دِقَّةِ مُلَاحَظَتِهِ وَإِخلَاصِهِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا السَّبَبُ الَّذِي جَعَلَ جُزءًا مِنَ المَرجَانِ يَبدُو بَاهِتًا؟",
                    options = listOf("انسِدَادُ مَمَرِّ المَاءِ بِالصُّخُور", "كَثرَةُ الغُيُومِ فِي السَّمَاء", "غِيَابُ القَمَر"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيفَ فَتَحَ زَيد وَأَصدِقَاؤُهُ مَمَرَّ المَاءِ؟",
                    options = listOf("بِالتَّعَاوُنِ وَالعَمَلِ الجَمَاعِيّ", "بِالنَّومِ عَلَى الشَّاطِئ", "بِالصُّرَاخِ فَقَط"),
                    correctIndex = 0
                )
            )
        )
    )
}
