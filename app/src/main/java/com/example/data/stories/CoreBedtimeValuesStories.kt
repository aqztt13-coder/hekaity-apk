package com.example.data.stories

import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.QuizQuestion
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryAccent
import com.example.data.StoryCategory
import com.example.data.StoryPage

object CoreBedtimeValuesStories {

    val all: List<Story> = listOf(
        // 10. Bedtime Story (3-4 years, 5 pages)
        Story(
            id = "story_bedtime_cloud",
            title = "غَيمَةُ النَّومِ الصَّغِيرَة",
            subtitle = "حكاية هادئة تهمس بأحلام سعيدة قبل النوم",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.BEDTIME,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.BEAR,
            readingMinutes = 3,
            moral = "الهدوء والامتنان يجلبان نوماً هنيئاً",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BEDTIME_WINDOW,
                    caption = "المَسَاءُ الهَادِئ",
                    text = "غَابَتِ الشَّمسُ وَرَاءَ الجِبَالِ، وَارتَدَى الدُّبُّ الصَّغِيرُ كُوكُو مَلَابِسَ النَّومِ الدَّافِئَةَ. نَظَرَ مِنَ النَّافِذَةِ فَرَأَى القَمَرَ يَبتَسِمُ لَهُ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.BEDTIME_CLOUD_RIDE,
                    caption = "زَائِرَةٌ نَاعِمَة",
                    text = "اقتَرَبَت غَيمَةٌ بَيضَاءُ نَاعِمَةٌ جِدًّا وَهَمَسَت بِلُطفٍ: «مَسَاءُ الخَيرِ يَا كُوكُو! هَل تُحِبُّ جَولَةً هَادِئَةً قَبلَ أَن تَنَامَ؟»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BEDTIME_STAR_COUNTING,
                    caption = "عَدُّ النُّجُومِ اللَّامِعَة",
                    text = "بَدَأَ كُوكُو يَعُدُّ النُّجُومَ المُتلَألِئَةَ بِصَوتٍ خَافِتٍ: «وَاحِد.. اثنَان.. ثَلَاثَة..». كُلُّ نَجمَةٍ تُغمِضُ عَينَيهَا وَتُرسِلُ لَهُ نَسَمَةً دَافِئَةً."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BEDTIME_HAMMOCK,
                    caption = "أُرجُوحَةُ السَّلَام",
                    text = "تَأَرجَحَ كُوكُو قَلِيلًا فِوقَ الغَيمَةِ القُطنِيَّةِ وَشَكَرَ اللهَ عَلَى يَومٍ مَلِيءٍ بِاللَّعِبِ وَالأَهلِ وَالأَصدِقَاءِ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BEDTIME_SWEET_DREAMS,
                    caption = "أَحلَامٌ سَعِيدَة",
                    text = "تَثَاءَبَ الدُّبُّ كُوكُو بِهُدُوءٍ، وَأَعَادَتهُ الغَيمَةُ إِلَى سَرِيرِهِ الدَّافِئِ. هَمَسَ «تُصبِحُونَ عَلَى خَيرٍ يَا نُجُوم»، ثُمَّ غَطَّ فِي نَومٍ عَمِيقٍ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا لونُ الغَيمَةِ الَّتِي زَارَتِ الدُّبَّ كُوكُو؟",
                    options = listOf("غَيمَةٌ بَيضَاءُ نَاعِمَةٌ", "غَيمَةٌ سَودَاءُ عَاصِفَةٌ", "غَيمَةٌ خَضرَاءُ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا عَدَّ كُوكُو فِي السَّمَاءِ؟",
                    options = listOf("النُّجُومَ المُتلَألِئَةَ", "أَوراقَ الدَّفتَر", "سَيَّارَاتِ الشَّارِع"),
                    correctIndex = 0
                )
            )
        ),

        // 11. Bedtime Story (5-6 years, 5 pages)
        Story(
            id = "story_bedtime_moon_boat",
            title = "قَارِبُ الهِلَالِ وَأُغنِيَةُ النُّجُوم",
            subtitle = "رحلة حالمة فوق نهر السماء الهادئ قبل النوم",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.BEDTIME,
            accent = StoryAccent.DEEP_PURPLE,
            mascot = MascotType.CAT,
            readingMinutes = 4,
            moral = "الأفكار الجميلة تهدئ القلب وتمنحنا راحة عميقة",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BEDTIME_WINDOW,
                    caption = "سَاعَةُ السُّكُون",
                    text = "أَطفَأَتِ القِطَّةُ مِيمي مِصبَاحَ غُرفَتِهَا وَتَدَثَّرَت بِغِطَائِهَا الصُّوفِيِّ النَّاعِمِ. كَانَتِ السَّمَاءُ خَارِجَ النَّافِذَةِ تَلمَعُ كَلَوحَةٍ مَخمَلِيَّةٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.BEDTIME_MOON_BOAT,
                    caption = "الِإبحَارُ بِالقَمَر",
                    text = "تَخَيَّلَت مِيمي أَنَّ الهِلَالَ الذَّهَبِيَّ قَارِبٌ هَادِئٌ يَنسَابُ فِوقَ غُيُومِ المَسَاءِ، وَقَد رَكِبَت فِيهِ مَعَ دُميَتِهَا الصَّغِيرَةِ."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BEDTIME_STAR_COUNTING,
                    caption = "مَصَابِيحُ اللَّيل",
                    text = "كَانَت كُلُّ نَجمَةٍ تَغمِزُ بِحَنَانٍ وَتَعزِفُ نَغمَةً بَطِيئَةً، فَتَهدَأُ أَفكَارُ مِيمي وَتَرتَاحُ عَينَاهَا الصَّغِيرَتَانِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BEDTIME_HAMMOCK,
                    caption = "هَمسَةُ الرِّيحِ الدَّافِئَة",
                    text = "مَرَّت نَسَمَةُ لَيلٍ رَقِيقَةٌ غَنَّت لَهَا: «نَمِي يَا مِيمي بِأَمَانٍ، فَغَدًا يَومٌ جَدِيدٌ مَلِيءٌ بِاللَّعِبِ وَالأَلوَانِ»."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BEDTIME_SWEET_DREAMS,
                    caption = "نَومٌ هَنِيء",
                    text = "أَغمَضَت مِيمي عَينَيهَا بِابتِسَامَةٍ دَافِئَةٍ، وَأَرسَلَ الهِلَالُ نُورَهُ الفِضِّيَّ لِيَحرُسَ أَحلَامَهَا السَّعِيدَةَ حَتَّى الصَّبَاحِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا تَخَيَّلَت مِيمي أَنَّ الهِلَالَ الذَّهَبِيَّ يَكُونُ؟",
                    options = listOf("قَارِبًا هَادِئًا", "قِطَارًا صَاخِبًا", "طَبَقَ حَلْوَى"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "كَم عَدَدُ أَلوَانِ النَّغمَاتِ الَّتِي أَرَاحَت مِيمي قَبلَ النَّومِ؟",
                    options = listOf("نَغَمَاتٌ بَطِيئَةٌ هَادِئَةٌ", "أَصوَاتٌ عَالِيَةٌ جِدًّا", "ضَجِيجُ الأَسيَارَات"),
                    correctIndex = 0
                )
            )
        ),

        // 12. Heroes & Values (5-6 years, Featured Story, 5 pages)
        Story(
            id = "story_balloon_adventure",
            title = "مِنطَادُ الأَرنَبِ لُؤَيّ وَالثَّعلَبِ زَيد",
            subtitle = "رحلة ممتعة فوق التلال الخضراء والغيوم البيضاء",
            ageGroup = AgeGroup.AGE_5_6,
            category = StoryCategory.HEROES_VALUES,
            accent = StoryAccent.SKY_BLUE,
            mascot = MascotType.RABBIT,
            readingMinutes = 5,
            isFeatured = true,
            moral = "التعاون والصداقة يصنعان أجمل المغامرات",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.BALLOON_TAKEOFF,
                    caption = "بِدايَةُ الرِّحلَةِ الصَّبَاحِيَّة",
                    text = "فِي صَبَاحٍ رَبِيعِيٍّ مُشرِقٍ، جَهَّزَ الأَرنَبُ لُؤَيّ وَصَدِيقُهُ الثَّعلَبُ زَيد مِناطَادَهُمَا المُلوَّنَ الكَبِيرَ. لَوَّحَا لِأَصدِقَاءِ القَريَةِ بِابتِسَامَةٍ وَارتَفَعَ المِنطَادُ بِهُدُوءٍ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.BALLOON_CLOUDS,
                    caption = "بَينَ الغُيُومِ القُطنِيَّة",
                    text = "طَارَ المِنطَادُ فَوقَ التِّلَالِ الخَضرَاءِ وَالأَنهَارِ اللَّامِعَةِ. قَالَ لُؤَيّ بِدَهشَةٍ: «انظُر يَا زَيد! الغُيُومُ تَبدُو كَوَسَائِدَ مِنَ القُطنِ النَّاعِمِ!»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BALLOON_RAINBOW_STORM,
                    caption = "نَسَمَةُ رِيحٍ وَقَوسُ قُزَح",
                    text = "فَجأَةً، هَبَّت نَسَمَةٌ قَوِيَّةٌ وَأَرسَلَت غَيمَةٌ قَطَرَاتِ مَطَرٍ خَفِيفَةً. أَمسَكَ زَيد بِالحَبلِ بِثَبَاتٍ، وَقَادَ لُؤَيّ المِنطَادَ بِلُطفٍ حَتَّى ظَهَرَ قَوسُ قُزَحٍ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.BALLOON_VALLEY_RESCUE,
                    caption = "مُسَاعَدَةُ عُصفُورٍ صَغِير",
                    text = "عِندَ وَادِي الأَزهَارِ، سَمِعَا زَقزَقَةَ عُصفُورٍ صَغِيرٍ ضَاعَ عَن عُشِّهِ. هَبَطَ الصَّدِيقَانِ بِرِفقٍ، وَحَمَلَا العُصفُورَ إِلَى شَجَرَةِ التُّفَّاحِ حَيثُ تَنتَظِرُهُ أُمُّهُ."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.BALLOON_SUNSET_HOME,
                    caption = "العَودَةُ عِندَ الغُرُوب",
                    text = "وَمَعَ أَلوَانِ الغُرُوبِ الدَّافِئَةِ، عَادَ الصَّدِيقَانِ إِلَى القَريَةِ سُعَدَاءَ. تَعَلَّمَا أَنَّ أَجمَلَ المُغَامَرَاتِ هِيَ الَّتِي نَتَشَارَكُ فِيهَا اللُّطفَ وَالتَّعَاوُنَ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَن سَاعَدَ لُؤَيّ وَزَيد عِندَ وَادِي الأَزهَارِ؟",
                    options = listOf("عُصفُورًا صَغِيرًا ضَاعَ عَن عُشِّه", "حُوتًا أَزرَقَ", "سُلَحفَاةً نَائِمَةً"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا ظَهَرَ فِي السَّمَاءِ بَعدَ قَطَرَاتِ المَطَرِ الخَفِيفَةِ؟",
                    options = listOf("قَوسُ قُزَحٍ زَاهِي الأَلوَانِ", "عَاصِفَةٌ ثَلجِيَّةٌ", "ظَلَامٌ دَامِس"),
                    correctIndex = 0
                )
            )
        ),

        // 13. Heroes & Values (7-8 years, 5 pages)
        Story(
            id = "story_golden_lantern",
            title = "مِصبَاحُ الأَمَانَةِ الذَّهَبِيّ",
            subtitle = "درس لا يُنسى في الصدق والأمانة في قرية الفوانيس",
            ageGroup = AgeGroup.AGE_7_8,
            category = StoryCategory.HEROES_VALUES,
            accent = StoryAccent.SUNNY_YELLOW,
            mascot = MascotType.OWL,
            readingMinutes = 5,
            moral = "الأمانة تضيء القلوب أكثر من أي كنز",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.LANTERN_MARKET,
                    caption = "سُوقُ الفَوَانِيسِ المُلَوَّنَة",
                    text = "فِي قَريَةِ الفَوَانِيسِ الدَّافِئَةِ، كَانَتِ البُومَةُ الصَّغِيرَةُ نُورَةُ تَعودُ مِنَ السُّوقِ، فَرَأَت شَيئًا يَلمَعُ بِجَانِبِ نَافُورَةِ السَّاحَةِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.LANTERN_LOST_POUCH,
                    caption = "الأَمَانَةُ الضَّائِعَة",
                    text = "اقتَرَبَت نُورَةُ فَوَجَدَت صُندُوقًا صَغِيرًا مِنَ النُّحَاسِ المَذهَّبِ، بِدَاخِلِهِ مِصبَاحٌ يَدَوِيٌّ دَقِيقٌ. قَالَت: «لَا بُدَّ أَنَّ صَاحِبَهُ يَبحَثُ عَنهُ بِقَلَقٍ!»."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.BALLOON_VALLEY_RESCUE,
                    caption = "البَحثُ عَن صَاحِبِ المِصبَاح",
                    text = "سَأَلَت نُورَةُ الخَبَّازَ وَالنَّجَّارَ، فَأَخبَرَاهَا أَنَّ العَمَّ كَرِيمًا صَانِعَ الفَوَانِيسِ فَقَدَ مِصبَاحَ جَدِّهِ الأَثَرِيَّ هَذَا الصَّبَاحَ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.LANTERN_HONEST_RETURN,
                    caption = "فَرحَةُ العَمِّ كَرِيم",
                    text = "أَسرَعَت نُورَةُ إِلَى وَرشَةِ العَمِّ كَرِيمٍ وَسَلَّمَتهُ الصُّندُوقَ بِأَمَانَةٍ. قَالَ العَمُّ بِفَرَحٍ: «أَمَانَتُكِ أَغلَى وَأَنوَرُ مِن كُلِّ فَوَانِيسِ القَريَةِ!»."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.LANTERN_FESTIVAL_GLOW,
                    caption = "نُورُ الصِّدقِ فِي المِهرَجَان",
                    text = "فِي لَيلَةِ المِهرَجَانِ، أَهدَى العَمُّ كَرِيمٌ نُورَةَ فَانُوسًا ذَهَبِيًّا صَغِيرًا كُتِبَ عَلَيهِ «الأَمِينَةُ الصَّغِيرَةُ»، وَأَضَاءَتِ القَريَةُ بِالفَرَحِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَاذَا وَجَدَت نُورَةُ بِجَانِبِ نَافُورَةِ السَّاحَةِ؟",
                    options = listOf("صُندُوقًا نُحَاسِيًّا بِدَاخِلِهِ مِصبَاحٌ", "سَاعَةً رَملِيَّةً", "سَلَّةَ تَمْرٍ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "إِلَى مَن أَعَادَت نُورَةُ المِصبَاحَ بِأَمَانَةٍ؟",
                    options = listOf("إِلَى العَمِّ كَرِيمٍ صَانِعِ الفَوَانِيس", "إِلَى حَارِسِ الغَابَة", "إِلَى الرُّوبُوتِ القَمَرِيّ"),
                    correctIndex = 0
                )
            )
        ),

        // 14. Heroes & Values / Joy (3-4 years, 5 pages)
        Story(
            id = "story_mimi_rainbow",
            title = "مُغَامَرَةُ القِطَّةِ مِيمي فِي جَزِيرَةِ القُزَح",
            subtitle = "رحلة مبهجة لاكتشاف الألوان والمشاركة مع القطة ميمي",
            ageGroup = AgeGroup.AGE_3_4,
            category = StoryCategory.HEROES_VALUES,
            accent = StoryAccent.CORAL_PINK,
            mascot = MascotType.CAT,
            readingMinutes = 3,
            moral = "المشاركة تضاعف بهجة اللعب والألوان",
            pages = listOf(
                StoryPage(
                    pageNumber = 1,
                    sceneType = SceneType.ISLAND_BOAT,
                    caption = "قَارِبُ الوَرقِ المُلَوَّن",
                    text = "رَكِبَتِ القِطَّةُ اللَّطِيفَةُ مِيمي قَارِبَهَا الوَردِيَّ الصَّغِيرَ، وَأَبحَرَت فِي بُحَيرَةٍ صَافِيَةٍ نَحوَ جَزِيرَةِ القُزَحِ المَليئَةِ بِالأَلوَانِ."
                ),
                StoryPage(
                    pageNumber = 2,
                    sceneType = SceneType.ISLAND_COLOR_FLOWERS,
                    caption = "حَدِيقَةُ الأَزهَارِ الضَّاحِكَة",
                    text = "عَلَى الجَزِيرَةِ، رَأَت مِيمي زَهرَةً حَمرَاءَ وَأُخرَى صَفرَاءَ وَفَرَاشَةً زَرقَاءَ تَرقُصُ فِي الهَوَاءِ. ضَحِكَت وَجَمَعَت بَاقَةً مُلَوَّنَةً."
                ),
                StoryPage(
                    pageNumber = 3,
                    sceneType = SceneType.ISLAND_WATERFALL,
                    caption = "شَلَّالُ القَطَرَاتِ اللَّامِعَة",
                    text = "سَمِعَت مِيمي صَوتَ شَلَّالٍ عَذبٍ يَتَسَاقَطُ كَاللُّؤلُؤِ! وَهُنَاكَ التَقَت بِبَطَّةٍ صَغِيرَةٍ وَتَشَارَكَتَا اللَّعِبَ بِفُقَّاعَاتِ المَاءِ."
                ),
                StoryPage(
                    pageNumber = 4,
                    sceneType = SceneType.FOREST_HELPING_FRIENDS,
                    caption = "مُشَارَكَةُ الأَلوَان",
                    text = "فَقَدَ الأَرنَبُ الصَّغِيرُ أَلوَانَ رَسمِهِ فِي العُشبِ، فَأَسرَعَت مِيمي وَأَعطَتهُ مِن أَلوَانِ زُهُورِهَا لِيَرسُمَ لوحَةً جَمِيلَةً."
                ),
                StoryPage(
                    pageNumber = 5,
                    sceneType = SceneType.ISLAND_RAINBOW_PARTY,
                    caption = "حَفلُ قَوسِ القُزَح",
                    text = "أَهدَت مِيمي كُلَّ صَدِيقٍ زَهرَةً مُلَوَّنَةً، فَارتَسَمَ فِي السَّمَاءِ قَوسُ قُزَحٍ كَبِيرٌ، وَغَنَّى الجَمِيعُ مَعًا أُغنِيَةَ الصَّدَاقَةِ."
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    question = "مَا لونُ قَارِبِ القِطَّةِ مِيمي الصَّغِيرِ؟",
                    options = listOf("قَارِبٌ وَردِيٌّ", "قَارِبٌ أَسوَدُ", "قَارِبٌ رَمَادِيّ"),
                    correctIndex = 0
                ),
                QuizQuestion(
                    question = "مَاذَا أَهدَت مِيمي لِكُلِّ صَدِيقٍ فِي الحَفلِ؟",
                    options = listOf("زَهرَةً مُلَوَّنَةً", "حَجَرًا ثَقِيلًا", "قُفَّازًا شَتَوِيًّا"),
                    correctIndex = 0
                )
            )
        )
    )
}
