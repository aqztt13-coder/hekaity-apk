package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.MusicOff
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ai.configureAppCheck
import com.example.data.PreloadedStories
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.StoryMakerScreen
import com.example.ui.screens.StoryReaderScreen
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleSoft
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.HekayatiTheme
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftNavy
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmOrange
import com.example.viewmodel.BottomTab
import com.example.viewmodel.HekayatiViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent before UI, ViewModels, or AI calls
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        setContent {
            HekayatiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = CreamBackground
                ) {
                    HekayatiAppRoot()
                }
            }
        }
    }
}

private data class NavItemSpec(
    val tab: BottomTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
private fun HekayatiAppRoot(
    viewModel: HekayatiViewModel = viewModel()
) {
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val activeStory by viewModel.activeStory.collectAsStateWithLifecycle()
    val allStories by viewModel.allStories.collectAsStateWithLifecycle()
    val filteredStories by viewModel.filteredStories.collectAsStateWithLifecycle()
    val storyStates by viewModel.storyStates.collectAsStateWithLifecycle()
    val filterState by viewModel.libraryFilter.collectAsStateWithLifecycle()
    val libraryVisibleLimit by viewModel.libraryVisibleLimit.collectAsStateWithLifecycle()
    val profile by viewModel.childProfile.collectAsStateWithLifecycle()
    val badges by viewModel.badges.collectAsStateWithLifecycle()
    val makerState by viewModel.makerState.collectAsStateWithLifecycle()

    val featuredStory = allStories.firstOrNull { it.isFeatured } ?: PreloadedStories.all.first()

    val openStory = activeStory
    if (openStory != null) {
        StoryReaderScreen(
            story = openStory,
            childName = profile.name,
            isBookmarked = storyStates[openStory.id]?.isBookmarked == true,
            bedtimeModeEnabled = profile.bedtimeModeEnabled,
            soundEffectsEnabled = profile.soundEffectsEnabled,
            soundEffects = viewModel.soundEffects,
            onToggleBedtimeMode = viewModel::toggleBedtimeMode,
            onToggleSoundEffects = viewModel::toggleSoundEffects,
            onToggleBookmark = { viewModel.toggleBookmark(openStory.id) },
            onCompleteStory = { viewModel.completeStory(openStory) },
            onSubmitQuizResult = { storyId, correct -> viewModel.submitQuizResult(storyId, correct) },
            onClose = { viewModel.closeStoryReader() }
        )
        return
    }

    val navItems = listOf(
        NavItemSpec(
            tab = BottomTab.HOME,
            labelRes = R.string.nav_home,
            selectedIcon = Icons.Filled.Home,
            unselectedIcon = Icons.Outlined.Home,
            testTag = "nav_tab_home"
        ),
        NavItemSpec(
            tab = BottomTab.LIBRARY,
            labelRes = R.string.nav_library,
            selectedIcon = Icons.Filled.AutoStories,
            unselectedIcon = Icons.Outlined.AutoStories,
            testTag = "nav_tab_library"
        ),
        NavItemSpec(
            tab = BottomTab.MAKER,
            labelRes = R.string.nav_maker,
            selectedIcon = Icons.Filled.AutoAwesome,
            unselectedIcon = Icons.Outlined.AutoAwesome,
            testTag = "nav_tab_maker"
        ),
        NavItemSpec(
            tab = BottomTab.PROGRESS,
            labelRes = R.string.nav_progress,
            selectedIcon = Icons.Filled.EmojiEvents,
            unselectedIcon = Icons.Outlined.EmojiEvents,
            testTag = "nav_tab_progress"
        )
    )

    Scaffold(
        containerColor = CreamBackground,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            HekayatiTopBar(
                starsCount = profile.starsEarned,
                soundEnabled = profile.soundEffectsEnabled,
                onToggleSound = viewModel::toggleSoundEffects
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = CreamSurface,
                tonalElevation = 0.dp,
                modifier = Modifier
                    .shadow(12.dp, RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                    .clip(RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
            ) {
                navItems.forEach { item ->
                    val selected = currentTab == item.tab
                    val label = stringResource(item.labelRes)
                    NavigationBarItem(
                        selected = selected,
                        onClick = { viewModel.selectTab(item.tab) },
                        icon = {
                            Icon(
                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = label
                            )
                        },
                        label = {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = DeepPurple,
                            selectedTextColor = DeepPurple,
                            indicatorColor = DeepPurpleSoft,
                            unselectedIconColor = SoftNavy,
                            unselectedTextColor = SoftNavy
                        ),
                        modifier = Modifier.testTag(item.testTag)
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                BottomTab.HOME -> HomeScreen(
                    profile = profile,
                    allStories = allStories,
                    featuredStory = featuredStory,
                    badges = badges,
                    onAgeGroupClick = { group -> viewModel.openLibraryForAgeGroup(group) },
                    onOpenInteractiveLibrary = { viewModel.openLibraryInteractive() },
                    onStoryClick = { story -> viewModel.openStory(story) },
                    onOpenProgress = { viewModel.selectTab(BottomTab.PROGRESS) }
                )

                BottomTab.LIBRARY -> LibraryScreen(
                    stories = filteredStories,
                    visibleCount = libraryVisibleLimit,
                    storyStates = storyStates,
                    filterState = filterState,
                    onSearchChange = viewModel::updateSearchQuery,
                    onAgeSelect = viewModel::toggleAgeFilter,
                    onCategorySelect = viewModel::toggleCategoryFilter,
                    onToggleBookmarksOnly = viewModel::toggleBookmarksOnly,
                    onToggleInteractiveOnly = viewModel::toggleInteractiveOnly,
                    onClearFilters = viewModel::clearFilters,
                    onLoadMore = viewModel::loadMoreLibraryStories,
                    onStoryClick = viewModel::openStory,
                    onToggleBookmark = viewModel::toggleBookmark
                )

                BottomTab.MAKER -> StoryMakerScreen(
                    makerState = makerState,
                    defaultChildName = profile.name,
                    onStepChange = viewModel::setMakerStep,
                    onSelectHero = viewModel::selectMakerHero,
                    onSelectSetting = viewModel::selectMakerSetting,
                    onSelectMoral = viewModel::selectMakerMoral,
                    onChildNameChange = viewModel::updateMakerChildName,
                    onGenerateClick = viewModel::generatePersonalizedStory,
                    onGenerateOfflineClick = viewModel::generateOfflineStoryNow,
                    onSaveStory = viewModel::saveGeneratedStoryToLibrary,
                    onReadStory = viewModel::openStory,
                    onResetMaker = viewModel::resetMaker
                )

                BottomTab.PROGRESS -> ProgressScreen(
                    profile = profile,
                    badges = badges,
                    allStories = allStories,
                    storyStates = storyStates,
                    onUpdateProfile = viewModel::updateChildProfile,
                    onOpenStory = viewModel::openStory,
                    onDeleteCustomStory = viewModel::deleteCustomStory
                )
            }
        }
    }
}

@Composable
private fun HekayatiTopBar(
    starsCount: Int,
    soundEnabled: Boolean,
    onToggleSound: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            color = DeepPurple,
            shape = RoundedCornerShape(50)
        ) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleMedium,
                color = PureWhite,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = SunnyYellow.copy(alpha = 0.25f),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, SunnyYellow.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = WarmOrange,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = starsCount.toString(),
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepNavy
                    )
                }
            }

            Surface(
                color = if (soundEnabled) FreshGreen.copy(alpha = 0.14f) else CreamSurface,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, if (soundEnabled) FreshGreen else CreamBorder),
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable(onClick = onToggleSound)
                    .testTag("top_bar_sound_toggle")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (soundEnabled) Icons.Filled.MusicNote else Icons.Filled.MusicOff,
                        contentDescription = stringResource(
                            if (soundEnabled) R.string.reader_sound_on else R.string.reader_sound_off
                        ),
                        tint = if (soundEnabled) FreshGreen else SoftNavy,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (soundEnabled) "صوت" else "صامت",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (soundEnabled) FreshGreen else SoftNavy
                    )
                }
            }
        }
    }
}
