package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.CoralPink
import com.example.ui.theme.CoralPinkSoft
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleSoft
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.FreshGreenSoft
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.SunnyYellowSoft
import com.example.ui.theme.WarmOrange
import com.example.ui.theme.WarmOrangeSoft

enum class StoryAccent(val primary: Color, val soft: Color) {
    SKY_BLUE(SkyBlue, SkyBlueSoft),
    FRESH_GREEN(FreshGreen, FreshGreenSoft),
    CORAL_PINK(CoralPink, CoralPinkSoft),
    SUNNY_YELLOW(SunnyYellow, SunnyYellowSoft),
    DEEP_PURPLE(DeepPurple, DeepPurpleSoft),
    WARM_ORANGE(WarmOrange, WarmOrangeSoft)
}

enum class AgeGroup(
    val label: String,
    val shortLabel: String,
    val tagline: String,
    val accent: StoryAccent,
    val mascot: MascotType
) {
    AGE_3_4(
        label = "3-4 سنوات",
        shortLabel = "3-4",
        tagline = "كلمات لطيفة وألوان مبهجة",
        accent = StoryAccent.CORAL_PINK,
        mascot = MascotType.CAT
    ),
    AGE_5_6(
        label = "5-6 سنوات",
        shortLabel = "5-6",
        tagline = "مغامرات مرحة وخيال واسع",
        accent = StoryAccent.SKY_BLUE,
        mascot = MascotType.RABBIT
    ),
    AGE_7_8(
        label = "7-8 سنوات",
        shortLabel = "7-8",
        tagline = "قيم نبيلة وألغاز شيّقة",
        accent = StoryAccent.FRESH_GREEN,
        mascot = MascotType.OWL
    ),
    AGE_9_10(
        label = "9-10 سنوات",
        shortLabel = "9-10",
        tagline = "رحلات استكشاف وإلهام",
        accent = StoryAccent.WARM_ORANGE,
        mascot = MascotType.FOX
    )
}

enum class StoryCategory(val label: String, val accent: StoryAccent) {
    SPACE("مغامرات الفضاء", StoryAccent.DEEP_PURPLE),
    DEEP_SEA("أسرار أعماق البحار", StoryAccent.SKY_BLUE),
    MYSTERY_FOREST("غابة الألغاز", StoryAccent.FRESH_GREEN),
    ANIMALS("عالم الحيوانات", StoryAccent.SUNNY_YELLOW),
    DINOSAURS("عالم الديناصورات", StoryAccent.FRESH_GREEN),
    TIME_TRAVEL("رحلات عبر الزمن", StoryAccent.DEEP_PURPLE),
    INVENTORS("المخترع الصغير", StoryAccent.SKY_BLUE),
    SCIENCE_NATURE("عجائب الطبيعة", StoryAccent.FRESH_GREEN),
    BEDTIME("حكايات قبل النوم", StoryAccent.CORAL_PINK),
    HEROES_VALUES("أبطال وقيم", StoryAccent.WARM_ORANGE),
    HERITAGE_TALES("حكايات تراثية", StoryAccent.WARM_ORANGE),
    HEALTHY_HABITS("عادات صحية", StoryAccent.FRESH_GREEN)
}

enum class MascotType(val arabicName: String, val accent: StoryAccent) {
    RABBIT("الأرنب لؤي", StoryAccent.SKY_BLUE),
    FOX("الثعلب زيد", StoryAccent.WARM_ORANGE),
    OWL("البومة نورة", StoryAccent.DEEP_PURPLE),
    BEAR("الدب كوكو", StoryAccent.SUNNY_YELLOW),
    TURTLE("السلحفاة سلمى", StoryAccent.FRESH_GREEN),
    CAT("القطة ميمي", StoryAccent.CORAL_PINK)
}

enum class SceneType {
    // Space Adventures
    SPACE_LAUNCHPAD,
    SPACE_ROCKET_FLIGHT,
    SPACE_MOON_CRATER,
    SPACE_NEBULA_STARS,
    SPACE_PLANET_GARDEN,
    SPACE_STAR_STATION,
    SPACE_COLOR_PLANET,
    SPACE_METEOR_SHOWER,
    SPACE_ASTRONAUT_WALK,

    // Deep Sea Mysteries
    SEA_SUBMARINE_DIVE,
    SEA_CORAL_PALACE,
    SEA_PEARL_CAVE,
    SEA_SUNKEN_SHIP,
    SEA_WHALE_SONG,
    SEA_TREASURE_GARDEN,
    SEA_DOLPHIN_JUMP,
    SEA_CORAL_CITY,
    SEA_GLOWING_JELLYFISH,

    // Mystery Forest & Animal World
    FOREST_MORNING,
    FOREST_RIVER_STONES,
    FOREST_HELPING_FRIENDS,
    FOREST_GLOW_MUSHROOMS,
    FOREST_FOG_BRIDGE,
    FOREST_CRYSTAL_CAVE,
    FOREST_TREEHOUSE,
    FOREST_PICNIC_CELEBRATION,
    FOREST_TREASURE_MAP,
    FOREST_TALKING_TREE,
    FOREST_MYSTERY_TRACKS,
    ANIMAL_MEADOW_RACE,
    ANIMAL_BEE_HIVE,

    // Bedtime Stories
    BEDTIME_WINDOW,
    BEDTIME_CLOUD_RIDE,
    BEDTIME_STAR_COUNTING,
    BEDTIME_MOON_BOAT,
    BEDTIME_HAMMOCK,
    BEDTIME_SWEET_DREAMS,
    BEDTIME_SLEEP_TRAIN,
    BEDTIME_MAGIC_PILLOW,

    // Heroes & Values + Classic
    VALUES_ART_CLASS,
    VALUES_NEIGHBORHOOD_GARDEN,
    BALLOON_TAKEOFF,
    BALLOON_CLOUDS,
    BALLOON_RAINBOW_STORM,
    BALLOON_VALLEY_RESCUE,
    BALLOON_SUNSET_HOME,
    LANTERN_MARKET,
    LANTERN_LOST_POUCH,
    LANTERN_WISE_SEARCH,
    LANTERN_HONEST_RETURN,
    LANTERN_FESTIVAL_GLOW,
    DESERT_TENT,
    DESERT_COMPASS_GLOW,
    DESERT_DUNES_JOURNEY,
    DESERT_OBSERVATORY,
    DESERT_CONSTELLATIONS,
    ISLAND_BOAT,
    ISLAND_COLOR_FLOWERS,
    ISLAND_WATERFALL,
    ISLAND_RAINBOW_PARTY,

    // Custom / Generated Story Setting Scenes
    MAGIC_FOREST,
    CLOUD_CITY,
    OCEAN_REEF,
    STAR_CASTLE,
    TIME_MACHINE_PORTAL,
    BUTTERFLY_VALLEY,
    SECRET_LIBRARY_HALL,

    // Dinosaurs & Time Travel
    DINO_GREEN_VALLEY,
    DINO_COLORFUL_EGGS,
    DINO_TRICERATOPS_FRIEND,
    DINO_RACING_TRACK,
    TIME_GRANDPA_CLOCK,
    TIME_BABYLON_GARDENS,
    TIME_DESERT_CARAVAN,
    TIME_ANCIENT_CITADEL,

    // Little Inventors & Nature Wonders
    INVENTOR_PAINT_ROBOT,
    INVENTOR_PAPER_PLANE,
    INVENTOR_SCIENCE_LAB,
    INVENTOR_FLYING_BIKE,
    NATURE_WATER_CYCLE,
    NATURE_RAINBOW_PRISM,
    NATURE_SEED_SPROUT,

    // Heritage Tales & Healthy Habits
    HERITAGE_FLYING_CARPET,
    HERITAGE_GOLD_FISH_SEA,
    HERITAGE_BRASS_LANTERN,
    HABIT_BRUSH_SPARKLE,
    HABIT_COLORFUL_FRUITS,
    HABIT_SOAP_BUBBLES
}

data class StoryChoice(
    val label: String,
    val targetPageId: String,
    val accent: StoryAccent = StoryAccent.SKY_BLUE
)

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

data class StoryPage(
    val pageNumber: Int,
    val text: String,
    val sceneType: SceneType,
    val caption: String = "",
    val pageId: String = "p$pageNumber",
    val nextPageId: String? = null,
    val choices: List<StoryChoice> = emptyList(),
    val isEnding: Boolean = false
)

data class Story(
    val id: String,
    val title: String,
    val subtitle: String,
    val ageGroup: AgeGroup,
    val category: StoryCategory,
    val accent: StoryAccent,
    val mascot: MascotType,
    val readingMinutes: Int,
    val isFeatured: Boolean = false,
    val isCustom: Boolean = false,
    val isInteractive: Boolean = false,
    val moral: String = "",
    val pages: List<StoryPage>,
    val quiz: List<QuizQuestion> = emptyList()
)

data class ChildProfile(
    val name: String = "سارة",
    val age: Int = 6,
    val storiesCompleted: Int = 0,
    val totalMinutes: Int = 0,
    val starsEarned: Int = 20,
    val streakDays: Int = 1,
    val soundEffectsEnabled: Boolean = true,
    val bedtimeModeEnabled: Boolean = false,
    val quizzesPassedCount: Int = 0
)

enum class BadgeIconType {
    BOOK, COMPASS, MOON, MAGIC_WAND, PAW, HEART, ROCKET, QUIZ, BRANCH
}

data class BadgeItem(
    val id: String,
    val title: String,
    val description: String,
    val isUnlocked: Boolean,
    val accent: StoryAccent,
    val iconType: BadgeIconType
)

data class MakerHeroOption(
    val id: String,
    val title: String,
    val trait: String,
    val mascot: MascotType,
    val accent: StoryAccent
)

data class MakerSettingOption(
    val id: String,
    val title: String,
    val subtitle: String,
    val sceneType: SceneType,
    val accent: StoryAccent
)

data class MakerMoralOption(
    val id: String,
    val title: String,
    val description: String,
    val accent: StoryAccent
)
