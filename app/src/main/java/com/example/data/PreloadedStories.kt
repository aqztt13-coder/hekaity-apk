package com.example.data

import com.example.data.stories.StoriesRegistry

/**
 * Clean central stories catalog aggregating all themed collections and Story Maker options.
 * New story packs can be registered in [StoriesRegistry] to scale cleanly.
 */
object PreloadedStories {

    val all: List<Story> = StoriesRegistry.all

    val interactiveStories: List<Story>
        get() = all.filter { it.isInteractive }

    val makerHeroes: List<MakerHeroOption> = listOf(
        MakerHeroOption("rabbit", "الأرنب الشجاع", "سريع ومحب للمغامرة", MascotType.RABBIT, StoryAccent.SKY_BLUE),
        MakerHeroOption("fox", "الثعلب الذكي", "فضولي ويحب الألغاز", MascotType.FOX, StoryAccent.WARM_ORANGE),
        MakerHeroOption("owl", "البومة الحكيمة", "قارئة وتحب النجوم", MascotType.OWL, StoryAccent.DEEP_PURPLE),
        MakerHeroOption("bear", "الدب اللطيف", "حنون وصديق للجميع", MascotType.BEAR, StoryAccent.SUNNY_YELLOW),
        MakerHeroOption("turtle", "السلحفاة الصبورة", "هادئة ومبدعة", MascotType.TURTLE, StoryAccent.FRESH_GREEN),
        MakerHeroOption("cat", "القطة المرحة", "تحب الألوان والضحك", MascotType.CAT, StoryAccent.CORAL_PINK)
    )

    val makerSettings: List<MakerSettingOption> = listOf(
        MakerSettingOption("forest", "غابة الألغاز", "أشجار شاهقة وأنهار صافية", SceneType.MAGIC_FOREST, StoryAccent.FRESH_GREEN),
        MakerSettingOption("space", "مغامرة الفضاء", "كواكب ملونة ونجوم لامعة", SceneType.SPACE_NEBULA_STARS, StoryAccent.DEEP_PURPLE),
        MakerSettingOption("sea", "أعماق البحار", "شعاب مرجانية ولآلئ مضيئة", SceneType.SEA_CORAL_PALACE, StoryAccent.SKY_BLUE),
        MakerSettingOption("rainbow", "جزيرة القزح", "زهور ملونة وشلالات ساحرة", SceneType.ISLAND_RAINBOW_PARTY, StoryAccent.CORAL_PINK),
        MakerSettingOption("desert", "الصحراء الذهبية", "كثبان لامعة ومراصد فلكية", SceneType.DESERT_CONSTELLATIONS, StoryAccent.WARM_ORANGE),
        MakerSettingOption("castle", "قلعة النجوم", "مكتبة سحرية وأبراج مضيئة", SceneType.STAR_CASTLE, StoryAccent.SUNNY_YELLOW)
    )

    val makerMorals: List<MakerMoralOption> = listOf(
        MakerMoralOption("courage", "الشجاعة", "مواجهة التحديات بقلب واثق", StoryAccent.WARM_ORANGE),
        MakerMoralOption("friendship", "الصداقة", "اللطف والوقوف بجانب الأصدقاء", StoryAccent.CORAL_PINK),
        MakerMoralOption("honesty", "الأمانة والصدق", "قول الحق وحفظ الأمانات", StoryAccent.SUNNY_YELLOW),
        MakerMoralOption("teamwork", "التعاون", "العمل معاً يصنع المعجزات", StoryAccent.SKY_BLUE),
        MakerMoralOption("patience", "الصبر", "الهدوء والمثابرة حتى النجاح", StoryAccent.FRESH_GREEN),
        MakerMoralOption("kindness", "اللطف والرحمة", "نشر البسمة ومساعدة المحتاج", StoryAccent.DEEP_PURPLE)
    )
}
