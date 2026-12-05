package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AltRoute
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AgeGroup
import com.example.data.MascotType
import com.example.data.SceneType
import com.example.data.Story
import com.example.data.StoryCategory
import com.example.data.StoryStateEntity
import com.example.ui.illustrations.MascotAvatar
import com.example.ui.illustrations.StorySceneIllustration
import com.example.ui.theme.CoralPink
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftNavy
import com.example.ui.theme.SunnyYellow
import com.example.viewmodel.LibraryFilterState

@Composable
fun LibraryScreen(
    stories: List<Story>,
    visibleCount: Int,
    storyStates: Map<String, StoryStateEntity>,
    filterState: LibraryFilterState,
    onSearchChange: (String) -> Unit,
    onAgeSelect: (AgeGroup?) -> Unit,
    onCategorySelect: (StoryCategory?) -> Unit,
    onToggleBookmarksOnly: () -> Unit,
    onToggleInteractiveOnly: () -> Unit,
    onClearFilters: () -> Unit,
    onLoadMore: () -> Unit,
    onStoryClick: (Story) -> Unit,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleStories = remember(stories, visibleCount) {
        stories.take(visibleCount)
    }
    val remainingCount = (stories.size - visibleStories.size).coerceAtLeast(0)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBackground)
            .testTag("library_screen_list"),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header + Interactive & Favorites Toggles
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.library_title),
                        style = MaterialTheme.typography.headlineLarge,
                        color = DeepNavy
                    )
                    Text(
                        text = if (remainingCount > 0) {
                            "${visibleStories.size} من ${stories.size} قصة"
                        } else {
                            "${stories.size} قصة"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = SoftNavy
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Interactive Adventures Filter Pill
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (filterState.interactiveOnly) FreshGreen else CreamSurface,
                        border = BorderStroke(
                            1.dp,
                            if (filterState.interactiveOnly) FreshGreen else CreamBorder
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable(onClick = onToggleInteractiveOnly)
                            .testTag("library_interactive_filter")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AltRoute,
                                contentDescription = stringResource(R.string.library_interactive_only),
                                tint = if (filterState.interactiveOnly) PureWhite else FreshGreen,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.library_interactive_only),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (filterState.interactiveOnly) PureWhite else DeepNavy
                            )
                        }
                    }

                    // Bookmarks Filter Pill
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (filterState.bookmarksOnly) CoralPink else CreamSurface,
                        border = BorderStroke(
                            1.dp,
                            if (filterState.bookmarksOnly) CoralPink else CreamBorder
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable(onClick = onToggleBookmarksOnly)
                            .testTag("library_bookmarks_filter")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (filterState.bookmarksOnly) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = stringResource(R.string.library_favorites_only),
                                tint = if (filterState.bookmarksOnly) PureWhite else CoralPink,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.library_favorites_only),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (filterState.bookmarksOnly) PureWhite else DeepNavy
                            )
                        }
                    }
                }
            }
        }

        // Search Bar
        item {
            OutlinedTextField(
                value = filterState.searchQuery,
                onValueChange = onSearchChange,
                placeholder = {
                    Text(
                        text = stringResource(R.string.library_search_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftNavy
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = DeepPurple
                    )
                },
                trailingIcon = {
                    if (filterState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "مسح البحث",
                                tint = SoftNavy
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(22.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CreamSurface,
                    unfocusedContainerColor = CreamSurface,
                    focusedBorderColor = DeepPurple,
                    unfocusedBorderColor = CreamBorder,
                    focusedTextColor = DeepNavy,
                    unfocusedTextColor = DeepNavy
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("library_search_input")
            )
        }

        // Age Group Filter Pills
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterPill(
                        label = stringResource(R.string.library_filter_all),
                        isSelected = filterState.selectedAgeGroup == null,
                        activeColor = DeepNavy,
                        onClick = { onAgeSelect(null) },
                        testTag = "age_filter_all"
                    )
                }
                items(AgeGroup.entries) { group ->
                    FilterPill(
                        label = group.label,
                        isSelected = filterState.selectedAgeGroup == group,
                        activeColor = group.accent.primary,
                        onClick = { onAgeSelect(group) },
                        testTag = "age_filter_${group.name.lowercase()}"
                    )
                }
            }
        }

        // Category Filter Pills
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterPill(
                        label = "كل التصنيفات",
                        isSelected = filterState.selectedCategory == null,
                        activeColor = DeepPurple,
                        onClick = { onCategorySelect(null) },
                        testTag = "cat_filter_all"
                    )
                }
                items(StoryCategory.entries) { cat ->
                    FilterPill(
                        label = cat.label,
                        isSelected = filterState.selectedCategory == cat,
                        activeColor = cat.accent.primary,
                        onClick = { onCategorySelect(cat) },
                        testTag = "cat_filter_${cat.name.lowercase()}"
                    )
                }
            }
        }

        // Story Cards or Friendly Empty State
        if (stories.isEmpty()) {
            item {
                LibraryEmptyState(
                    onClearFilters = onClearFilters,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 20.dp)
                )
            }
        } else {
            items(visibleStories, key = { it.id }) { story ->
                val state = storyStates[story.id]
                StoryLibraryCard(
                    story = story,
                    isBookmarked = state?.isBookmarked == true,
                    isCompleted = state?.isCompleted == true,
                    onOpen = { onStoryClick(story) },
                    onToggleBookmark = { onToggleBookmark(story.id) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            if (remainingCount > 0) {
                item(key = "library_load_more_footer") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        shape = RoundedCornerShape(24.dp),
                        color = CreamSurface,
                        border = BorderStroke(1.dp, CreamBorder)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "عرض ${visibleStories.size} من أصل ${stories.size} قصة • تبقى $remainingCount",
                                style = MaterialTheme.typography.labelLarge,
                                color = SoftNavy
                            )
                            Button(
                                onClick = onLoadMore,
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DeepPurple,
                                    contentColor = PureWhite
                                ),
                                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 50.dp)
                                    .testTag("library_load_more_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ExpandMore,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(
                                    text = stringResource(R.string.library_load_more),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            } else if (stories.size > 12) {
                item(key = "library_end_footer") {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "تم عرض جميع القصص (${stories.size} قصة)",
                            style = MaterialTheme.typography.labelMedium,
                            color = SoftNavy
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterPill(
    label: String,
    isSelected: Boolean,
    activeColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (isSelected) activeColor else CreamSurface,
        border = BorderStroke(1.dp, if (isSelected) activeColor else CreamBorder),
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (isSelected) PureWhite else DeepNavy,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
        )
    }
}

@Composable
private fun StoryLibraryCard(
    story: Story,
    isBookmarked: Boolean,
    isCompleted: Boolean,
    onOpen: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    val firstScene = story.pages.firstOrNull()?.sceneType ?: SceneType.BALLOON_TAKEOFF

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .clickable(onClick = onOpen)
            .testTag("story_card_${story.id}"),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = CreamSurface),
        border = BorderStroke(1.5.dp, story.accent.primary.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(148.dp)
            ) {
                StorySceneIllustration(
                    sceneType = firstScene,
                    mascot = story.mascot,
                    contentDescriptionText = story.title,
                    modifier = Modifier.fillMaxSize()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            color = story.accent.primary,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = story.category.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = PureWhite,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                        if (story.isInteractive) {
                            Surface(
                                color = SunnyYellow,
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AltRoute,
                                        contentDescription = null,
                                        tint = DeepNavy,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Text(
                                        text = stringResource(R.string.library_interactive_badge),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = DeepNavy,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }
                        if (story.isCustom) {
                            Surface(
                                color = SunnyYellow,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = stringResource(R.string.library_custom_badge),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DeepNavy,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    Surface(
                        color = PureWhite.copy(alpha = 0.92f),
                        shape = CircleShape,
                        modifier = Modifier.size(44.dp)
                    ) {
                        IconButton(
                            onClick = onToggleBookmark,
                            modifier = Modifier.testTag("bookmark_btn_${story.id}")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = if (isBookmarked) "إزالة من المفضلة" else "إضافة للمفضلة",
                                tint = if (isBookmarked) CoralPink else DeepNavy
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavy,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = story.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftNavy,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = story.ageGroup.accent.soft,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = story.ageGroup.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = DeepNavy,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Schedule,
                                contentDescription = null,
                                tint = SoftNavy,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (story.isInteractive) {
                                    "${story.readingMinutes} دقائق • مسارات متعددة"
                                } else {
                                    "${story.readingMinutes} دقائق • ${story.pages.size} صفحات"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = SoftNavy
                            )
                        }
                    }

                    if (isCompleted) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = stringResource(R.string.library_completed_badge),
                                tint = FreshGreen,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.library_completed_badge),
                                style = MaterialTheme.typography.labelMedium,
                                color = FreshGreen
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LibraryEmptyState(
    onClearFilters: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = CreamSurface,
        border = BorderStroke(1.dp, CreamBorder)
    ) {
        Column(
            modifier = Modifier.padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MascotAvatar(mascot = MascotType.OWL, size = 76.dp)
            Text(
                text = stringResource(R.string.library_empty_title),
                style = MaterialTheme.typography.headlineSmall,
                color = DeepNavy
            )
            Text(
                text = stringResource(R.string.library_empty_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = SoftNavy
            )
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = onClearFilters,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = DeepPurple)
            ) {
                Text(text = "عرض كل القصص", color = PureWhite)
            }
        }
    }
}
