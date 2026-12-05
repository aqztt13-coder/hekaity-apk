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

object InteractiveAdventuresPackB {

    val all: List<Story> = listOf(
        // 4. إنقاذ غابة الفراشات (5-6 سنوات)
        Story(
            id = "interactive_butterfly_forest_rescue",
            title = "إِنقَاذُ غَابَةِ الفَرَاشَات",
            subtitle = "مغامرة تفاعلية رقيقة — ساعد القطة ميمي في إعادة الزهور والبهجة للفراشات!",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.ANIMALS,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.CAT,
            readingMinutes = 5,
            isInteractive = true,
            moral = "رعاية النباتات والكائنات الصغيرة تحفظ جمال الطبيعة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    pageId = "start",
                    sceneType = SceneType.BUTTERFLY_VALLEY,
                    caption = "نِدَاءٌ مِن وَادِي الفَرَاشَات",
                    text = "بَينَمَا كَانَتِ القِطَّةُ مِيمي تَلعَبُ فِي المَرجِ، جَاءَت فَرَاشَةٌ زَرقَاءُ صَغِيرَةٌ تُخبِرُهَا أَنَّ رِيحًا جَافَّةً أَتعَبَت زُهُورَ الغَابَةِ!",
                    nextPageId = "choice1"
                ),
                StoryPage(
                    pageNumber = 2,
                    pageId = "choice1",
                    sceneType = SceneType.FOREST_MORNING,
                    caption = "خُطَّةُ الإِنقَاذِ السَّرِيعَة",
                    text = "أَمَامَ مِيمي طَرِيقَتَانِ لِمُسَاعَدَةِ الفَرَاشَاتِ: إِحضَارُ المَاءِ العَذبِ مِنَ الشَّلَّالِ القَرِيبِ، أَو طَلَبُ مُسَاعَدَةِ فَرِيقِ النَّحلِ النَّشِيطِ. مَاذَا تَختَارُ؟",
                    choices = listOf(
                        StoryChoice("اسقِ الزُّهُورَ مِن مَاءِ الشَّلَّال", "water_path", StoryAccent.SKY_BLUE),
                        StoryChoice("اطلُب مَعُونَةَ النَّحلِ الصَّدِيق", "bees_path", StoryAccent.SUNNY_YELLOW)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "water_path",
                    sceneType = SceneType.ISLAND_WATERFALL,
                    caption = "قَنَوَاتُ المَاءِ الصَّافِي",
                    text = "سَاعَدَت مِيمي السَّنَاجِبَ فِي تَوجِيهِ جَدوَلِ مَاءٍ رَقِيقٍ نَحوَ الوَادِي! انتَعَشَتِ البَرَاعِمُ وَتَفَتَّحَت بِأَلوَانٍ مُشرِقَةٍ مِن جَدِيدٍ.",
                    choices = listOf(
                        StoryChoice("ازرَع أَزهَارَ الرَّحِيقِ المُلَوَّنَة", "end_flowers", StoryAccent.CORAL_PINK),
                        StoryChoice("أَقِم مِهرَجَانَ الفَرَاشَاتِ السَّعِيد", "end_picnic", StoryAccent.FRESH_GREEN)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "bees_path",
                    sceneType = SceneType.ANIMAL_BEE_HIVE,
                    caption = "تَعَاوُنُ الخَلِيَّةِ الذَّهَبِيَّة",
                    text = "انطَلَقَتِ النَّحلَاتُ مَعَ مِيمي لِنَقلِ حُبُوبِ اللِّقَاحِ وَبُذُورِ البَابُونَجِ، فَعَمِلَ الجَمِيعُ بِحَمَاسٍ وَنَشَاطٍ كَفَرِيقٍ وَاحِدٍ!",
                    choices = listOf(
                        StoryChoice("لَوِّنِ المَرجَ بِالأَزهَارِ الجَدِيدَة", "end_flowers", StoryAccent.CORAL_PINK),
                        StoryChoice("احتَفِل فِي غَابَةِ الرَّبِيع", "end_picnic", StoryAccent.WARM_ORANGE)
                    )
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_flowers",
                    sceneType = SceneType.ISLAND_COLOR_FLOWERS,
                    caption = "النِّهَايَةُ الأُولَى: بُسْتَانُ الأَلوَانِ الحَيّ",
                    text = "تَفَتَّحَت مِئَاتُ الزُّهُورِ الحَمرَاءِ وَالصَّفرَاءِ، وَرَفرَفَتِ الفَرَاشَاتُ فِوقَهَا بِفَرَحٍ وَهِيَ تَشكُرُ القِطَّةَ مِيمي عَلَى قَلبِهَا الرَّحِيمِ!",
                    isEnding = true
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_picnic",
                    sceneType = SceneType.FOREST_PICNIC_CELEBRATION,
                    caption = "النِّهَايَةُ الثَّانِيَة: عِيدُ الفَرَاشَاتِ الكَبِير",
                    text = "تحَوَّلَتِ الغَابَةُ إِلَى لَوحَةٍ مِنَ البَهجَةِ وَالعَصِيرِ الطَّازَجِ، وَحَمَلَتِ الفَرَاشَاتُ إِكلِيلَ زُهُورٍ هَدِيَّةً لِمِيمي البَطَلَة!",
                    isEnding = true
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَن طَلَبَ المُسَاعَدَةَ مِنَ القِطَّةِ مِيمي فِي بِدَايَةِ القِصَّةِ؟",
                    options = listOf("فَرَاشَةٌ زَرقَاءُ صَغِيرَةٌ", "تِمسَاحٌ نَائِمٌ", "رُوبُوتٌ قَمَرِيّ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَا القِيمَةُ الَّتِي سَاعَدَت فِي إِنقَاذِ غَابَةِ الفَرَاشَاتِ؟",
                    options = listOf("المُبَادَرَةُ وَالتَّعَاوُنُ وَحُبُّ الطَّبِيعَة", "التَّكاسُلُ وَالِانتِظَار", "قَطفُ الزُّهُورِ كُلِّهَا"),
                    correctIndex = 0
                )
            )
        ),

        // 5. لغز المكتبة السرية (7-8 سنوات)
        Story(
            id = "interactive_secret_library_mystery",
            title = "لُغزُ المَكتَبَةِ السِّرِّيَّة",
            subtitle = "مغامرة ذكاء وتفكير — ساعد البومة نورة في كشف أسرار الكتب المضيئة!",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.MYSTERY_FOREST,
            accent = StoryAccent.FRESH_GREEN,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            isInteractive = true,
            moral = "القراءة والبحث الفضولي يفتحان أمامنا كنوز المعرفة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    pageId = "start",
                    sceneType = SceneType.SECRET_LIBRARY_HALL,
                    caption = "بَابٌ خَلفَ الرُّفُوف",
                    text = "أَثنَاءَ تَرتِيبِ الكُتُبِ القَدِيمَةِ، ضَغَطَتِ البُومَةُ نُورَةُ عَلَى كِتَابٍ مُزَخرَفٍ، فَانفَتَحَ مَمَرٌّ دَافِئٌ يَقُودُ إِلَى مَكتَبَةٍ سِرِّيَّةٍ مَلِيئَةٍ بِالنُّورِ!",
                    nextPageId = "choice1"
                ),
                StoryPage(
                    pageNumber = 2,
                    pageId = "choice1",
                    sceneType = SceneType.FOREST_TREEHOUSE,
                    caption = "سِرُّ القَاعَةِ الدَّاخِلِيَّة",
                    text = "فِي وَسَطِ المَكتَبَةِ طَاوِلَتَانِ غَرِيبَتَانِ: طَاوِلَةٌ تَحمِلُ كِتَابَ الكَرِستَالِ المَقفُولَ، وَطَاوِلَةٌ عَلَيهَا خَرِيطَةُ المَخطُوطَاتِ المَفقُودَةِ. أَينَ تَبدَأُ نُورَةُ؟",
                    choices = listOf(
                        StoryChoice("افحَص كِتَابَ الكَرِستَالِ المُضِيء", "crystal_path", StoryAccent.DEEP_PURPLE),
                        StoryChoice("تَتَبَّع خَرِيطَةَ المَخطُوطَات", "map_path", StoryAccent.WARM_ORANGE)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "crystal_path",
                    sceneType = SceneType.FOREST_CRYSTAL_CAVE,
                    caption = "لُغزُ الكَلِمَةِ السِّرِّيَّة",
                    text = "كُتِبَ عَلَى غِلَافِ الكِتَابِ: «مِفتَاحُ العِلمِ يَبدَأُ بِحَرفٍ وَيَزدَادُ كُلَّمَا شَارَكتَهُ مَعَ الآخَرِينَ». فَكَّرَت نُورَةُ وَقَالَت بِفَرحٍ: «إِنَّهُ الكِتَابُ وَالتَّعَلُّم!».",
                    choices = listOf(
                        StoryChoice("ادعُ أَصدِقَاءَ الغَابَةِ لِلشَّجَرَة", "end_talking_tree", StoryAccent.FRESH_GREEN),
                        StoryChoice("أَنِر مِهرَجَانَ القِرَاءَةِ اللَّيلِيّ", "end_lantern_glow", StoryAccent.SUNNY_YELLOW)
                    )
                ),
                StoryPage(
                    pageNumber = 3,
                    pageId = "map_path",
                    sceneType = SceneType.FOREST_TREASURE_MAP,
                    caption = "رِحلَةُ المَخطُوطَةِ المَفقُودَة",
                    text = "تَبِعَت نُورَةُ إِشَارَاتِ الخَرِيطَةِ بَينَ الرُّفُوفِ، فَعَثَرَت عَلَى كِتَابِ أَسَاطِيرِ الغَابَةِ الضَّائِعِ مَحفُوظًا فِي صُندُوقٍ خَشَبِيٍّ نَاعِمٍ!",
                    choices = listOf(
                        StoryChoice("اقرَأ الكِتَابَ تَحتَ الشَّجَرَةِ الحَكِيمَة", "end_talking_tree", StoryAccent.FRESH_GREEN),
                        StoryChoice("احْتَفِل بِنُورِ المَعرِفَةِ فِي السَّاحَة", "end_lantern_glow", StoryAccent.SKY_BLUE)
                    )
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_talking_tree",
                    sceneType = SceneType.FOREST_TALKING_TREE,
                    caption = "النِّهَايَةُ الأُولَى: نَادِي الحِكَايَاتِ الكَبِير",
                    text = "جَلَسَ أَصدِقَاءُ الغَابَةِ حَولَ الشَّجَرَةِ العِملَاقَةِ، وَفَتَحَت نُورَةُ الكِتَابَ السِّرِّيَّ لِتَقرَأَ لَهُم أَجمَلَ القَصَصِ وَالمَعلُومَاتِ!",
                    isEnding = true
                ),
                StoryPage(
                    pageNumber = 4,
                    pageId = "end_lantern_glow",
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "النِّهَايَةُ الثَّانِيَة: فَوَانِيسُ القِرَاءَةِ المُنِيرَة",
                    text = "أَضَاءَتِ القَريَةُ فَوَانِيسَ العِلمِ وَكَرَّمَتِ البُومَةَ نُورَةَ بِلَقَبِ «أَمِينَةِ المَكتَبَةِ الذَّكِيَّةِ»، لِأَنَّهَا شَارَكَتِ الكَنزَ مَعَ الجَمِيعِ!",
                    isEnding = true
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "كَيْفَ انْفَتَحَت بَوَّابَةُ المَكتَبَةِ السِّرِّيَّةِ؟",
                    options = listOf("عِندَمَا ضَغَطَت نُورَةُ عَلَى كِتَابٍ مُزَخرَفٍ", "عِندَمَا أَغلَقَتِ النَّافِذَة", "بِتَحرِيكِ سَجَّادَةِ البَيت"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا فَعَلَت نُورَةُ بِكَتُبِ المَكتَبَةِ السِّرِّيَّةِ؟",
                    options = listOf("شَارَكَت قِرَاءَتَهَا مَعَ جَمِيعِ الأَصدِقَاء", "أَقفَلَتِ البَابَ وَلَم تُخبِر أَحَدًا", "رَمَتِ الخَرِيطَةَ"),
                    correctIndex = 0
                )
            )
        )
    )
}
