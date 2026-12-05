package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object ForestAdventuresPack {

    val all: List<Story> = listOf(
        // 1. خريطة الكنز في الوادي (5-6 سنوات، 5 صفحات)
        Story(
            id = "story_forest_valley_treasure_map",
            title = "خَرِيطَةُ الكَنزِ فِي وَادِي الأَزهَار",
            subtitle = "مغامرة ممتعة مع الأرنب لؤي لحل إشارات الخريطة وسط الوادي الأخضر",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.MYSTERY_FOREST,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.RABBIT,
            readingMinutes = 4,
            moral = "المعرفة والذكريات الجميلة أثمن من أي كنز مادي",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.FOREST_TREASURE_MAP,
                    caption = "الوَرَقَةُ المَطوِيَّة",
                    text = "بَينَمَا كَانَ الأَرنَبُ لُؤَيّ يَجمَعُ الأَورَاقَ الجَافَّةَ فِي حَدِيقَةِ جَدِّهِ، وَجَدَ لَفَافَةً قَدِيمَةً تَرسُمُ طَرِيقًا إِلَى «كَنزِ الوَادِي الخَفِيِّ»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "المَسَارُ الأَخضَر",
                    text = "تَبِعَ لُؤَيّ الرُّسُومَاتِ الدَّقِيقَةَ عَبرَ غَابَةِ الصَّنَوبَرِ الصَّبَاحِيَّةِ، حَيثُ تُزَقزِقُ العَصَافِيرُ وَتُشِيرُ السَّهَامُ نَحوَ النَّهرِ الصَّافِي."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_RIVER_STONES,
                    caption = "أَحجَارُ العُبُورِ السَّبعَة",
                    text = "وَصَلَ إِلَى مَجرَى المَاءِ، فَعَدَّ سَبعَةَ أَحجَارٍ مُستَدِيرَةٍ كَمَا كُتِبَ فِي الخَرِيطَةِ وَعَبَرَهَا بِثَبَاتٍ وَخِفَّةٍ إِلَى الضِّفَّةِ الأُخرَى."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_CRYSTAL_CAVE,
                    caption = "كَهفُ الزُّمُرُّد",
                    text = "عِندَ مَدخَلِ الكَهفِ الدَّافِئِ، عَثَرَ لُؤَيّ عَلَى صُندُوقٍ خَشَبِيٍّ مَنقُوشٍ بِزَهرَةِ الرَّبِيعِ، فَفَتَحَهُ بِشَغَفٍ وَهُوَ يَبتَسِمُ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "أَجمَلُ كَنزٍ فِي القَلب",
                    text = "لَم يَجِد ذَهَبًا، بَل وَجَدَ كِتَابًا مُصَوَّرًا وَبُذُورَ زُهُورٍ نَادِرَةً تَرَكَهَا جَدُّهُ لِلأَطفَالِ! فَزَرَعَهَا مَعَ أَصدِقَائِهِ وَامتَلَأَ الوَادِي عِطرًا وَبَهجَةً."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَم حَجَرًا عَدَّ الأَرنَبُ لُؤَيّ لِعُبُورِ النَّهرِ؟",
                    options = listOf("سَبعَةَ أَحجَارٍ", "عِشرِينَ حَجَرًا", "حَجَرًا وَاحِدًا"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا كَانَ دَاخِلَ الصُّندُوقِ الخَشَبِيِّ فِي الوَادِي؟",
                    options = listOf("كِتَابًا مُصَوَّرًا وَبُذُورَ زُهُورٍ", "حِذَاءً قَدِيمًا", "سَاعَةً رَملِيَّةً مَكسُورَةً"),
                    correctIndex = 0
                )
            )
        ),

        // 2. سر الشجرة المتكلمة (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_forest_talking_tree",
            title = "سِرُّ الشَّجَرَةِ المُتَكَلِّمَةِ فِي الغَابَة",
            subtitle = "كيف اكتشف الثعلب زيد صوت الشجرة العجوز وساعدها على استعادة نشاطها",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.MYSTERY_FOREST,
            accent = StoryAccent.WARM_ORANGE,
            mascot = MascotType.FOX,
            readingMinutes = 5,
            moral = "الإصغاء للطبيعة وحمايتها يجلبان الخير لكل المخلوقات",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.FOREST_TALKING_TREE,
                    caption = "هَمسٌ بَينَ الأَغصَان",
                    text = "أَثنَاءَ نُزهَتِهِ، سَمِعَ الثَّعلَبُ زَيد صَوتًا رَخِيمًا يَخرُجُ مِن جِذعِ شَجَرَةِ البَلُّوطِ الكَبِيرَةِ: «مَن يُسَاعِدُ جُذُورِي العَطشَى اليَومَ؟»."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_GLOW_MUSHROOMS,
                    caption = "تَحَرِّي الأَسبَاب",
                    text = "تَفَحَّصَ زَيد الأَرضَ حَولَ الشَّجَرَةِ، فَرَأَى أَنَّ القَنَاةَ الصَّغِيرَةَ الَّتِي تَحمِلُ مَاءَ النَّبعِ قَدِ امتلَأَت بِأَغصَانٍ يَابِسَةٍ وَحَصًى."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "سَاعِدِ الخَير",
                    text = "نَادَى زَيد أَصدِقَاءَهُ الأَرنَبَ وَالسُّلحَفَاةَ، فَعَمِلُوا مَعًا بِمَرَحٍ عَلَى رَفعِ الحَصَى وَتَنظِيفِ مَجرَى المَاءِ الصَّافِي."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_TREEHOUSE,
                    caption = "عُودَةُ الحَيَاة",
                    text = "وَصَلَ المَاءُ البَارِدُ إِلَى الجُذُورِ، فَاخضَرَّتِ الأَورَاقُ بِسُرعَةٍ، وَاكتَشَفَ زَيد أَنَّ الصَّوتَ كَانَ صَدَى الرِّيحِ الدَّافِئِ عَبرَ تَجوِيفِ الشَّجَرَةِ الطَّبِيعِيِّ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "ظِلُّ الشُّكرِ وَالِامتِنَان",
                    text = "فِي الظَّهِيرَةِ، أَظلَّت الشَّجَرَةُ العِملَاقَةُ جَمِيعَ الأَصدِقَاءِ بِأَغصَانِهَا الكَثِيفَةِ وَأَسقَطَت لَهُم ثِمَارَ البَلُّوطِ اللَّذِيذَةَ هَدِيَّةً لِتَعَاوُنِهِم."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا السَّبَبُ الَّذِي جَعَلَ شَجَرَةَ البَلُّوطِ تَعطَشُ؟",
                    options = listOf("انسِدَادُ قَنَاةِ المَاءِ بِالأَغصَانِ وَالحَصَى", "سَفَرُهَا إِلَى الصَّحرَاء", "كَثرَةُ الأَمطَار"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا السِّرُّ الحَقِيقِيُّ لِلصَّوتِ الَّذِي سَمِعَهُ زَيد؟",
                    options = listOf("صَدَى الرِّيحِ عَبرَ تَجوِيفِ الشَّجَرَةِ", "مِذيَاعٌ مَخبُوءٌ فِي الرَّمل", "صَوتُ سَفِينَةٍ بَحرِيَّة"),
                    correctIndex = 0
                )
            )
        ),

        // 3. لغز الأثر الغامض (9-10 سنوات، 6 صفحات)
        Story(
            id = "story_forest_mystery_tracks",
            title = "لُغزُ الأَثَرِ الغَامِضِ فِي الغَابَة",
            subtitle = "تحقيق ذكي تقوده البومة نورة لفك لغز الخطوات المضيئة ليلاً",
            ageGroup = AgeGroup.AGE_9_10,
            category = StoryCategory.MYSTERY_FOREST,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.OWL,
            readingMinutes = 6,
            moral = "التحقق من الأدلة قبل إطلاق الأحكام يظهر الحقيقة الجميلة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.FOREST_MYSTERY_TRACKS,
                    caption = "خُطُوَاتٌ مُتَوَهِّجَة",
                    text = "عِندَ الغَسَقِ، لَاحَظَ حَيَوَانَاتُ الغَابَةِ آثَارَ أَقدَامٍ صَغِيرَةً تَلمَعُ بِنُورٍ ذَهَبِيٍّ خَفِيفٍ عَلَى المَمَرِّ التُّرَابِيِّ، فَتَعَجَّبَ الجَمِيعُ!"
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "جَمعُ الأَدِلَّة",
                    text = "تَقَدَّمَتِ البُومَةُ المُحَقِّقَةُ نُورَةُ بِعَدَسَتِهَا المُكَبِّرَةِ، وَقَاسَتِ المَسَافَةَ بَينَ الخُطُوَاتِ وَرَسَمَت شَكلَهَا بِدِقَّةٍ فِي دَفتَرِهَا."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_GLOW_MUSHROOMS,
                    caption = "عِندَ مَرجِ الفُطُر",
                    text = "تَبِعَت نُورَةُ الأَثَرَ حَتَّى مَرجِ الفُطُرِ المُضِيئَةِ، فَلَاحَظَت أَنَّ غُبَارَ الفُطُرِ الذَّهَبِيَّ يَلتَصِقُ بِكُلِّ مَن يَمشِي فِوقَ العُشبِ النَّدِيِّ!"
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_CRYSTAL_CAVE,
                    caption = "مَفَاجَأَةٌ دَاخِلَ الكَهف",
                    text = "وَاصَلَتِ السَّيرَ نَحوَ الكَهفِ الدَّافِئِ، فَوَجَدَت قُنفُذًا صَغِيرًا خَجُولًا يَحملُ سَلَّةَ فَوَاكِهَ طَازَجَةً لَم يَعلَم أَنَّ قَدَمَيهِ تَنشُرَانِ النُّورَ!"
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "الجَارُ اللَّطِيف",
                    text = "اعترفَ القُنفُذُ بِأَنَّهُ كَانَ يَترُكُ فَوَاكِهَ طَازَجَةً أَمَامَ بُيُوتِ الجِيرَانِ سِرًّا كُلَّ مَسَاءٍ حَتَّى يَسعَدُوا دُونَ أَن يَشعُرُوا بِالحَرَجِ."
                ),
                StoryPage(
                    pageNumber = 6,
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "تَكرِيمُ العَطَاءِ الخَفِيّ",
                    text = "ابتَسَمَت نُورَةُ وَشَكَرَ الجَمِيعُ القُنفُذَ اللَّطِيفَ عَلَى كَرَمِهِ الصَّادِقِ، وَتَحَوَّلَ اللُّغزُ إِلَى أَدفَأِ عَشَاءٍ جَمَاعِيٍّ فِي الغَابَةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا السَّبَبُ الَّذِي جَعَلَ الخُطُوَاتِ تَلمَعُ بِنُورٍ ذَهَبِيٍّ؟",
                    options = listOf("غُبَارُ الفُطُرِ المُضِيئَةِ الَّذِي التَصَقَ بِالقَدَمَين", "طِلَاءُ أَحذِيَةٍ سِحرِيّ", "أَضوَاءُ سَيَّارَةٍ صَغِيرَة"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَن كَانَ صَاحِبُ الخُطُوَاتِ وَمَاذَا كَانَ يَفعَلُ؟",
                    options = listOf("القُنفُذُ الَّذِي يَترُكُ فَوَاكِهَ لِلجِيرَانِ سِرًّا", "الدُّبُّ الَّذِي يَبحَثُ عَن نَظَّارَتِه", "النَّحلَةُ الَّتِي تَجمَعُ الأَلوَان"),
                    correctIndex = 0
                )
            )
        ),

        // 4. سر الجسر العتيق والضباب (7-8 سنوات، 5 صفحات)
        Story(
            id = "story_forest_misty_bridge",
            title = "حِكَايَةُ الجِسرِ العَتِيقِ وَالضَّبَاب",
            subtitle = "مغامرة شجاعة لعبور ضباب الصباح واكتشاف مرصد الطيور",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.MYSTERY_FOREST,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.TURTLE,
            readingMinutes = 5,
            moral = "الشجاعة الهادئة تبدد الخوف وتكشف جمال الطريق",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.FOREST_FOG_BRIDGE,
                    caption = "ضَبَابُ الفَجرِ الأَبيض",
                    text = "فِي صَبَاحٍ بَارِدٍ، غَطَّى ضَبَابٌ نَاعِمٌ جِسرَ الغَابَةِ الخَشَبِيَّ، فَتَرَدَّدَ الطُّيُورُ الصِّغَارُ فِي العُبُورِ إِلَى تَلِّ الحُبُوبِ الدَّافِئِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "عَزِيمَةُ سَلمَى",
                    text = "أَخرَجَتِ السُّلحَفَاةُ سَلمَى فَانُوسًا نُحَاسِيًّا صَغِيرًا وَرَبَطَت خَيطًا قُطنِيًّا مُلَوَّنًا بِالدَّرَابِزِينِ حَتَّى يَرَى الجَمِيعُ المَمَرَّ الآمِنَ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.FOREST_RIVER_STONES,
                    caption = "خُطوَةٌ بَعدَ خُطوَة",
                    text = "مَشَت سَلمَى بِثَبَاتٍ تَتَفَقَّدُ الأَلواحَ الخَشَبِيَّةَ وَتَطمَئِنُّ عَلَى مَتَانَتِهَا، بَينَمَا تَبِعَهَا العَصَافِيرُ الصَّغِيرَةُ بِثِقَةٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_TREASURE_MAP,
                    caption = "أَعلَى الضَّفَّةِ المُشرِقَة",
                    text = "عِندَ نِهَايَةِ الجِسرِ، انقَشَعَ الضَّبَابُ فَجأَةً لِيَكشِفَ عَن شُروقِ شَمسٍ ذَهَبِيَّةٍ وَوُجُودِ نَبعٍ صَافٍ وَأَشجَارٍ مُثمِرَةٍ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.FOREST_TREEHOUSE,
                    caption = "مِرصَدُ الصَّبَاح",
                    text = "صَفَّقَ الأَصدِقَاءُ لِسَلمَى وَعَلَّقُوا جَرَسًا صَغِيرًا عَلَى الجِسرِ لِيَدُلَّ كُلَّ عَابِرٍ فِي أَيَّامِ الضَّبَابِ عَلَى طَرِيقِ الأَمَانِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا استَخدَمَت سَلمَى لِتَوضِيحِ طَرِيقِ الجِسرِ فِي الضَّبَابِ؟",
                    options = listOf("فَانُوسًا وَخَيطًا مُلَوَّنًا", "مِظَلَّةً سَودَاء", "قَارِبًا وَرقِيًّا"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا عَلَّقَ الأَصدِقَاءُ عَلَى الجِسرِ فِي النِّهَايَةِ؟",
                    options = listOf("جَرَسًا صَغِيرًا لِإِرشَادِ العَابِرِين", "سَاعَةً مُعَطَّلَة", "حَجَرًا كَبِيرًا"),
                    correctIndex = 0
                )
            )
        )
    )
}
