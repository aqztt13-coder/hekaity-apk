package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object TimeTravelPack {

    val all: List<Story> = listOf(
        // 5. ساعة الجد العجيبة (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_time_grandpa_clock",
            title = "سَاعَةُ الجَدِّ العَجِيبَة",
            subtitle = "مغامرة مشوّقة تفتح فيها ساعة الجيب النحاسية أبواب ذكريات الماضي",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.TIME_TRAVEL,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            moral = "احترام تاريخ الأجداد يضيء خطواتنا نحو المستقبل",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.TIME_GRANDPA_CLOCK,
                    caption = "رَنِينُ السَّاعَةِ النُّحَاسِيَّة",
                    text = "فِي مَكتَبَةِ الجَدِّ الدَّافِئَةِ، لَمَعَت سَاعَةُ الحَائِطِ الذَّهَبِيَّةُ فَجأَةً عِندَمَا أَدارَتِ البُومَةُ نُورَةُ مِفتَاحَهَا القَدِيمَ بِرِفقٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.TIME_MACHINE_PORTAL,
                    caption = "دَوَّامَةُ الضَّوءِ الهَادِئ",
                    text = "ظَهَرَت دَائِرَةٌ مِنَ النُّورِ الدَّافِئِ نَقَلَت نُورَةَ عَبرَ السِّنِينَ إِلَى القَريَةِ قَبلَ خَمسِينَ عَامًا، حَيثُ الطُّرُقُ الحَجَرِيَّةُ الهَادِئَةُ!"
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.LANTERN_MARKET,
                    caption = "قَريَةُ الجَدِّ الصَّغِير",
                    text = "رَأَت نُورَةُ طِفلًا صَغِيرًا يَبيعُ الكُتُبَ الوَرَقِيَّةَ وَيُرَتِّبُ المَكتَبَةَ بِحُبٍّ: لَقَد كَانَ جَدَّهَا فِي صِغَرِهِ يَغرِسُ أَوَّلَ شَجَرَةِ بَلُّوطٍ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_TALKING_TREE,
                    caption = "بَذْرَةُ الذِّكرَى",
                    text = "سَاعَدَتهُ نُورَةُ فِي سَقيِ الشَّتلَةِ الصَّغِيرَةِ، فَابتَسَمَ لَهَا وَأَهدَاهَا عَلَامَةَ قِرَاءَةٍ خَشَبِيَّةً مَنقُوشَةً بِزَهرَةٍ صَغِيرَةٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.SECRET_LIBRARY_HALL,
                    caption = "عَودَةٌ بِقَلبٍ مَليءٍ بِالشُّكر",
                    text = "عَادَت نُورَةُ إِلَى غُرفَةِ جَدِّهَا، وَنَظَرَت مِنَ النَّافِذَةِ لِتَرَى شَجَرَةَ البَلُّوطِ العِملَاقَةَ، فَعَانَقَت جَدَّهَا بِفَخرٍ وَامْتِنَانٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا كَانَ يَفعَلُ جَدُّ نُورَةَ فِي صِغَرِهِ عِندَمَا رَأَتهُ؟",
                    options = listOf("يَغرِسُ شَجَرَةَ بَلُّوطٍ وَيُرَتِّبُ الكُتُبَ", "يَبني غَوَّاصَةً حَدِيدِيَّةً", "يَلعَبُ فِي الثَّلجِ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا الدَّرسُ الَّذِي تَعَلَّمَتهُ نُورَةُ مِن رِحلَتِهَا؟",
                    options = listOf("تَقدِيرُ جُهُودِ الأَجدَادِ وَاحتِرَامُ التَّارِيخ", "نِسيَانُ الكُتُب", "البَقَاءُ وَحِيدَةً"),
                    correctIndex = 0
                )
            )
        ),

        // 6. رحلة إلى بابل القديمة (9-10 سنوات، 6 صفحات)
        Story(
            id = "story_time_ancient_babylon",
            title = "رِحلَةٌ إِلَى حَدَائِقِ بَابِلَ القَدِيمَة",
            subtitle = "استكشاف هندسي رائع لإحدى عجائب الدنيا السبع برفقة الثعلب زيد",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.TIME_TRAVEL,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.FOX,
            readingMinutes = 6,
            moral = "الهندسة الذكية وحب الطبيعة يبتكران عجائب تبقى عبر التاريخ",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.TIME_MACHINE_PORTAL,
                    caption = "بَوَّابَةُ الحَضَارَات",
                    text = "ضَبَطَ الثَّعلَبُ العَالِمُ زَيد مَركَبَتَهُ الزَّمَنِيَّةَ عَلَى بِدَايَةِ الرَّبِيعِ فِي بِلَادِ الرَّافِدَينِ لِيَشْهَدَ بِنَفسِهِ حَدَائِقَ بَابِلَ المُعَلَّقَةَ!"
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.TIME_BABYLON_GARDENS,
                    caption = "مُدَرَّجَاتٌ خَضرَاءُ فِي السَّمَاء",
                    text = "انبَهَرَ زَيد بِالشُّرُفَاتِ الحَجَرِيَّةِ العَالِيَةِ المُزَيَّنَةِ بِالأَشجَارِ وَالنَّخِيلِ وَالزُّهُورِ المُتَدَلِّيَةِ فِوقَ بَوَّابَاتٍ زَرقَاءَ بَرَّاقَةٍ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.ISLAND_WATERFALL,
                    caption = "سِرُّ رَفعِ المِيَاه",
                    text = "سَأَلَ زَيد مُهَندِسًا بَابِلِيًّا لَطِيفًا: «كَيفَ يَصِلُ مَاءُ النَّهرِ إِلَى أَعلَى الشُّرُفَاتِ؟» فَأَرَاهُ النَّوَاعِيرَ اللَّولَبِيَّةَ الَّتِي تَرفَعُ المَاءَ بِانْتِظَامٍ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.VALUES_ART_CLASS,
                    caption = "أَلوَاحُ الطِّينِ وَالأَرقَام",
                    text = "شَاهَدَ زَيد الكَتَبَةَ الصِّغَارَ يَنقُشُونَ حِسَابَاتِ الرِّيِّ وَخَرَائِطَ النُّجُومِ عَلَى أَلوَاحِ الطِّينِ الطَّرِيِّ بِأَقلَامِ القَصَبِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.DESERT_CONSTELLATIONS,
                    caption = "مَرصَدُ اللَّيلِ البَابِلِيّ",
                    text = "فِي المَسَاءِ، تَابَعَ زَيد حَرَكَةَ الكَوَاكِبِ مَعَ فَلَكِيِّي المَدِينَةِ الَّذِينَ قَسَّمُوا السَّاعَةَ إِلَى سِتِّينَ دَقِيقَةً بِدِقَّةٍ مَذهِلَةٍ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.SPACE_PLANET_GARDEN,
                    caption = "دَفتَرُ العَجَائِب",
                    text = "عَادَ زَيد إِلَى عَصرِهِ مُلهَمًا، وَبَنَى نَمُوذَجًا صَغِيرًا لِنِظَامِ سَقيِ نَبَاتَاتِ المَدرَسَةِ يَعتمِدُ عَلَى الفِكرَةِ البَابِلِيَّةِ الذَّكِيَّةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَيفَ كَانَتِ المِيَاهُ تَصلُ إِلَى أَعلَى حَدَائِقِ بَابِلَ؟",
                    options = listOf("بِوَسَاطَةِ النَّوَاعِيرِ اللَّولَبِيَّةِ", "بِطَائِرَاتٍ نَفَّاثَةٍ", "بِحَمْلِهَا فِي قَبَّعَاتٍ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "عَلَى مَاذَا كَانَ الكَتَبَةُ يَنقُشُونَ مَعلُومَاتِهِم فِي بَابِلَ؟",
                    options = listOf("عَلَى أَلوَاحِ الطِّينِ بِأَقلَامِ القَصَب", "عَلَى شَاشَاتٍ زُجَاجِيَّةٍ", "عَلَى أَورَاقِ المَوز"),
                    correctIndex = 0
                )
            )
        ),

        // 7. قافلة الصحراء الذهبية (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_time_golden_desert_caravan",
            title = "قَافِلَةُ الصَّحرَاءِ الذَّهَبِيَّة",
            subtitle = "رحلة عبر الزمن إلى قوافل التجارة والنجوم والضيافة العربية الأصيلة",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.TIME_TRAVEL,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.RABBIT,
            readingMinutes = 5,
            moral = "الكرم والتعاون والاهتداء بالعلم تضمن سلامة المسافرين",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.TIME_DESERT_CARAVAN,
                    caption = "وَقْتُ الغُرُوبِ فِي الوَاحَة",
                    text = "انتَقَلَ الأَرنَبُ لُؤَيّ بِبُوصَلَةِ الزَّمَنِ إِلَى قَافِلَةٍ قَدِيمَةٍ تَستَرِيحُ عِندَ وَاحَةِ نَخِيلٍ خَضرَاءَ قَبلَ انطِلَاقِهَا تَحتَ نُجُومِ المَسَاءِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.DESERT_TENT,
                    caption = "كَرمُ الضِّيَافَةِ الدَّافِئ",
                    text = "رَحَّبَ دَلِيلُ القَافِلَةِ بِالزَّائِرِ الصَّغِيرِ وَقَدَّمَ لَهُ التَّمرَ الحُلوَ وَالمَاءَ البَارِدَ، ثُمَّ تَبَادَلُوا قَصَصَ البُلْدَانِ وَالأَسفَارِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.DESERT_COMPASS_GLOW,
                    caption = "دَلِيلُ القُطبِ الشَّمَالِيّ",
                    text = "شَرَحَ الدَّلِيلُ لِلُؤَيّ كَيفَ يَهتَدُونَ بِالنَّجمِ القُطبِيِّ وَالِإسطُرلَابِ حَتَّى لَا يَتِيهُوا بَينَ الكُثبَانِ الرَّملِيَّةِ الوَاسِعَةِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.DESERT_OBSERVATORY,
                    caption = "مُسَاعَدَةُ التَّائِه",
                    text = "عِندَمَا تَأَخَّرَت نَاقَةٌ تَحمِلُ كُتُبَ الطِّبِّ وَالأَعشَابِ، سَاعَدَ لُؤَيّ الكَشَّافَةَ فِي اقتِفَاءِ أَثَرِهَا وَإِرجَاعِهَا سَالِمَةً لِلقَافِلَةِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.DESERT_CONSTELLATIONS,
                    caption = "وُصُولٌ سَعِيدٌ قَبلَ الفَجر",
                    text = "وَصَلَتِ القَافِلَةُ إِلَى المَدِينَةِ بِسَلَامٍ، وَعَادَ لُؤَيّ إِلَى زَمَنِهِ مُقَدِّرًا ذَكَاءَ الأَسلافِ وَشَهَامَتَهُم فِي الصَّحرَاءِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "بِمَاذَا كَانَ دَلِيلُ القَافِلَةِ يَهتَدِي فِي الصَّحرَاءِ لَيلًا؟",
                    options = listOf("بِالنَّجمِ القُطبِيِّ وَالِإسطُرلَابِ", "بِإِشَارَاتِ المُرُور", "بِمَصَابِيحِ القِطَار"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا كَانَت تَحمِلُ النَّاقَةُ الَّتِي سَاعَدَ لُؤَيّ فِي إِرجَاعِهَا؟",
                    options = listOf("كُتُبَ الطِّبِّ وَالأَعشَابَ", "أَلعَابًا بِلَاستِيكِيَّةً", "مِثلَّجَاتٍ ذَائِبَةً"),
                    correctIndex = 0
                )
            )
        ),

        // 8. أسرار القلعة العريقة (9-10 سنوات، 6 صفحات)
        Story(
            id = "story_time_ancient_citadel_secrets",
            title = "أَسرَارُ القَلعَةِ العَرِيقَة",
            subtitle = "مغامرة تاريخية مع البومة نورة لحل لغز الممر المائي داخل القلعة القديمة",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.TIME_TRAVEL,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.OWL,
            readingMinutes = 6,
            moral = "الحفاظ على التراث والبحث الذكي يكشفان عبقرية الماضي",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.TIME_ANCIENT_CITADEL,
                    caption = "أَبرَاجُ الحَجَرِ الذَّهَبِيّ",
                    text = "أَرسَلَت سَاعَةُ الزَّمَنِ البُومَةَ نُورَةَ إِلَى قَلعَةٍ عَرِيقَةٍ تَتَوَسَّطُ تَلًّا مُشرِقًا، حَيثُ يَعمَلُ البَنَّاؤُونَ وَالفَنَّانُونَ بِحَمَاسٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.SECRET_LIBRARY_HALL,
                    caption = "غُرفَةُ المَخطُوطَات",
                    text = "دَاخِلَ البُرجِ الأَوسطِ، التَقَت نُورَةُ بِالمِعمَارِيِّ الصَّغِيرِ «حَازِم»، الَّذِي كَانَ يَبحَثُ عَن طَرِيقَةٍ لِجَلبِ الهَوَاءِ البَارِدِ إِلَى مَكتَبَةِ القَلعَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_TREASURE_MAP,
                    caption = "مُخَطَّطُ المَلَاقِفِ الهَوَائِيَّة",
                    text = "دَرَسَت نُورَةُ وَحَازِم خَرِيطَةَ القَلعَةِ، وَاكتَشَفَا فَتَحَاتٍ عُلوِيَّةً تُسمَّى «المَلَاقِفَ» تَلتَقِطُ نَسِيمَ الشَّمَالِ اللَّطِيفَ وَتُوَجِّهُهُ لِلدَّاخِلِ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_CRYSTAL_CAVE,
                    caption = "فَتحُ مَمَرِّ النَّسِيم",
                    text = "أَزَالَا صَنَادِيقَ خَشَبِيَّةً كَانَت تَسُدُّ إِحدَى الفَتَحَاتِ، فَتَدَفَّقَ نَسِيمٌ مُنعِشٌ فِي أَرجَاءِ القَاعَةِ بِلَا أَيِّ آلَةٍ أَو كَهرَبَاءَ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "إِنَارَةٌ بِالمَرَايَا العَاكِسَة",
                    text = "كَمَا ضَبَطَا مَرَايَا نُحَاسِيَّةً عِندَ النَّوَافِذِ تَعكِسُ ضَوءَ الشَّمسِ بِلُطفٍ لِتُنِيرَ الرُّفُوفَ الدَّاخِلِيَّةَ خِلَالَ النَّهَارِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.TIME_GRANDPA_CLOCK,
                    caption = "عَبقَرِيَّةٌ تَبقَى لِلأَبَد",
                    text = "عَادَت نُورَةُ إِلَى حَاضِرِهَا وَدَوَّنَت فِكرَةَ المَلَاقِفِ الهَوَائِيَّةِ لِمَشرُوعِ العُلُومِ، مُدرِكَةً أَنَّ التَّارِيخَ مَليءٌ بِالدُّرُوسِ المُلهِمَةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا فَائِدَةُ «المَلَاقِفِ» فِي القَلعَةِ العَرِيقَةِ؟",
                    options = listOf("تَلتَقِطُ النَّسِيمَ البَارِدَ لِتَهوِيَةِ القَاعَات", "تُغلِقُ الأَبوَابَ الكَبِيرَةَ", "تَخزِنُ الأَحذِيَةَ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَيْفَ أَنَارَ حَازِم وَنُورَةُ الرُّفُوفَ الدَّاخِلِيَّةَ نَهَارًا؟",
                    options = listOf("بِمَرَايَا نُحَاسِيَّةٍ تَعكِسُ ضَوءَ الشَّمسِ", "بِمَصَابِيحِ الرُّوبُوت", "بِإِشعَالِ الأَخشَاب"),
                    correctIndex = 0
                )
            )
        )
    )
}
