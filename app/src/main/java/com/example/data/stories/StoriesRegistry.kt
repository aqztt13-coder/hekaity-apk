package com.example.data.stories

import com.example.data.Story

/**
 * Central modular registry merging all story collections inside data/stories/.
 * Scales smoothly to 40+ stories by appending new themed packs here.
 */
object StoriesRegistry {

    val all: List<Story> =
        CoreSpaceSeaStories.all +
            CoreForestMysteryStories.all +
            CoreBedtimeValuesStories.all +
            SpaceAdventuresPack.all +
            DeepSeaMysteriesPack.all +
            ForestAdventuresPack.all +
            AnimalWorldPack.all +
            BedtimeStoriesPack.all +
            HeroesValuesPack.all +
            InteractiveAdventuresPackA.all +
            InteractiveAdventuresPackB.all +
            DinosaursPack.all +
            TimeTravelPack.all +
            LittleInventorsPack.all +
            ScienceAndNaturePack.all +
            HeritageTalesPack.all +
            HealthyHabitsPack.all
}
