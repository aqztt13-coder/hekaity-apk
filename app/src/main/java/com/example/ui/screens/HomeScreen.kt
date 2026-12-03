package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AltRoute
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AgeGroup
import com.example.data.BadgeItem
import com.example.data.ChildProfile
import com.example.data.MascotType
import com.example.data.SceneType
import com.example.data.Story
import com.example.ui.illustrations.MascotAvatar
import com.example.ui.illustrations.StorySceneIllustration
import com.example.ui.theme.CoralPink
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleLight
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SoftNavy
import com.example.ui.theme.StarGold
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmOrange

@Composable
fun HomeScreen(
    profile: ChildProfile,
    allStories: List<Story>,
    featuredStory: Story,
    badges: List<BadgeItem>,
    onAgeGroupClick: (AgeGroup) -> Unit,
    onOpenInteractiveLibrary: () -> Unit,
    onStoryClick: (Story) -> Unit,
    onOpenProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactiveStories = allStories.filter { it.isInteractive }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBackground)
            .testTag("home_screen_list"),
        contentPadding = PaddingValues(top = 12.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        // 1. Playful Hero Greeting + Circular Mascot Avatars
        item {
            HeroGreetingSection(
                childName = profile.name,
                onMascotClick = { mascot ->
                    val matchingStory = allStories.firstOrNull { it.mascot == mascot } ?: featuredStory
                    onStoryClick(matchingStory)
                }
            )
        }

        // 2. Quick Stats Pill Bar
        item {
            QuickStatsPillBar(
                storiesCompleted = profile.storiesCompleted,
                starsEarned = profile.starsEarned,
                streakDays = profile.streakDays,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // 3. Dedicated "مغامرة تفاعلية" Choose-Your-Own-Adventure Section
        if (interactiveStories.isNotEmpty()) {
            item {
                InteractiveAdventuresSection(
                    stories = interactiveStories,
                    onStoryClick = onStoryClick,
                    onSeeAllClick = onOpenInteractiveLibrary
                )
            }
        }

        // 4. Featured Story Banner ("كل أسبوع مغامرة جديدة")
        item {
            FeaturedStoryBanner(
                story = featuredStory,
                onOpenStory = { onStoryClick(featuredStory) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // 5. "قصص لكل عمر" Section (4 colorful vertical cards)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = stringResource(R.string.home_age_section_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = DeepNavy
                    )
                    Text(
                        text = stringResource(R.string.home_age_section_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftNavy
                    )
                }

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(AgeGroup.entries) { group ->
                        val count = allStories.count { it.ageGroup == group }
                        AgeGroupVerticalCard(
                            ageGroup = group,
                            storyCount = count,
                            onClick = { onAgeGroupClick(group) }
                        )
                    }
                }
            }
        }

        // 6. Deep Purple Parent Progress Card ("تطبيق واحد يتابع كل إنجاز صغير")
        item {
            ParentProgressCard(
                profile = profile,
                totalStoriesCount = allStories.size.coerceAtLeast(14),
                badges = badges,
                onClick = onOpenProgress,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun HeroGreetingSection(
    childName: String,
    onMascotClick: (MascotType) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            color = SunnyYellow.copy(alpha = 0.25f),
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, SunnyYellow.copy(alpha = 0.6f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = WarmOrange,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "${stringResource(R.string.home_welcome_prefix)} $childName!",
                    style = MaterialTheme.typography.labelLarge,
                    color = DeepNavy
                )
            }
        }

        Text(
            text = stringResource(R.string.home_hero_tagline),
            style = MaterialTheme.typography.displayMedium,
            color = DeepNavy
        )

        // Circular colorful animal mascot avatars row
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(MascotType.entries) { mascot ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onMascotClick(mascot) }
                        .padding(4.dp)
                        .testTag("hero_mascot_${mascot.name.lowercase()}")
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .border(3.dp, PureWhite, CircleShape)
                    ) {
                        MascotAvatar(
                            mascot = mascot,
                            size = 64.dp,
                            backgroundColor = mascot.accent.primary
                        )
                    }
                    Text(
                        text = mascot.arabicName.substringAfter(" "),
                        style = MaterialTheme.typography.labelSmall,
                        color = DeepNavy,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun InteractiveAdventuresSection(
    stories: List<Story>,
    onStoryClick: (Story) -> Unit,
    onSeeAllClick: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AltRoute,
                        contentDescription = null,
                        tint = FreshGreen,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = stringResource(R.string.home_interactive_section_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = DeepNavy
                    )
                }
                Text(
                    text = stringResource(R.string.home_interactive_section_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftNavy
                )
            }

            Surface(
                color = FreshGreen.copy(alpha = 0.14f),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable(onClick = onSeeAllClick)
                    .testTag("home_interactive_see_all")
            ) {
                Text(
                    text = "عرض الكل",
                    style = MaterialTheme.typography.labelLarge,
                    color = FreshGreen,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(stories, key = { it.id }) { story ->
                val scene = story.pages.firstOrNull()?.sceneType ?: SceneType.SPACE_LAUNCHPAD
                Card(
                    modifier = Modifier
                        .width(248.dp)
                        .height(228.dp)
                        .clip(RoundedCornerShape(26.dp))
                        .clickable { onStoryClick(story) }
                        .testTag("interactive_card_${story.id}"),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = CreamSurface),
                    border = BorderStroke(2.dp, story.accent.primary.copy(alpha = 0.35f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(124.dp)
                        ) {
                            StorySceneIllustration(
                                sceneType = scene,
                                mascot = story.mascot,
                                contentDescriptionText = story.title,
                                modifier = Modifier.fillMaxSize()
                            )
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(10.dp),
                                color = SunnyYellow,
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AltRoute,
                                        contentDescription = null,
                                        tint = DeepNavy,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = "اختر طريقك",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DeepNavy,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = story.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = DeepNavy,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = story.accent.soft,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = story.category.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DeepNavy,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Text(
                                    text = story.ageGroup.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SoftNavy
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickStatsPillBar(
    storiesCompleted: Int,
    starsEarned: Int,
    streakDays: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = CreamSurface,
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, CreamBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatPillItem(
                icon = Icons.Filled.AutoStories,
                iconBg = SkyBlue.copy(alpha = 0.16f),
                iconTint = SkyBlue,
                value = storiesCompleted.toString(),
                label = stringResource(R.string.home_stats_stories)
            )
            StatPillItem(
                icon = Icons.Filled.Star,
                iconBg = SunnyYellow.copy(alpha = 0.25f),
                iconTint = WarmOrange,
                value = starsEarned.toString(),
                label = stringResource(R.string.home_stats_stars)
            )
            StatPillItem(
                icon = Icons.Filled.LocalFireDepartment,
                iconBg = CoralPink.copy(alpha = 0.16f),
                iconTint = CoralPink,
                value = streakDays.toString(),
                label = stringResource(R.string.home_stats_streak)
            )
        }
    }
}

@Composable
private fun StatPillItem(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    value: String,
    label: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
        }
        Column {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = DeepNavy
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = SoftNavy
            )
        }
    }
}

@Composable
private fun FeaturedStoryBanner(
    story: Story,
    onOpenStory: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .clickable(onClick = onOpenStory)
            .testTag("featured_story_banner"),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = SkyBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(172.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_featured_banner_1796240469791),
                    contentDescription = story.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Black.copy(alpha = 0.12f),
                                    Color.Transparent,
                                    DeepNavy.copy(alpha = 0.45f)
                                )
                            )
                        )
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(14.dp),
                    color = SunnyYellow,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = stringResource(R.string.home_featured_badge),
                        style = MaterialTheme.typography.labelMedium,
                        color = DeepNavy,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            listOf(SkyBlue, Color(0xFF4285E8))
                        )
                    )
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = PureWhite,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = story.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = PureWhite.copy(alpha = 0.92f),
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(4.dp))
                Button(
                    onClick = onOpenStory,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PureWhite,
                        contentColor = DeepNavy
                    ),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                    modifier = Modifier.testTag("featured_story_read_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = null,
                        tint = SkyBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.home_featured_cta),
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepNavy
                    )
                }
            }
        }
    }
}

@Composable
private fun AgeGroupVerticalCard(
    ageGroup: AgeGroup,
    storyCount: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(146.dp)
            .height(198.dp)
            .clip(RoundedCornerShape(26.dp))
            .clickable(onClick = onClick)
            .testTag("age_card_${ageGroup.name.lowercase()}"),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = ageGroup.accent.primary),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(PureWhite.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center
            ) {
                MascotAvatar(
                    mascot = ageGroup.mascot,
                    size = 56.dp,
                    backgroundColor = PureWhite.copy(alpha = 0.35f)
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = ageGroup.label,
                    style = MaterialTheme.typography.titleMedium,
                    color = PureWhite,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = ageGroup.tagline,
                    style = MaterialTheme.typography.labelSmall,
                    color = PureWhite.copy(alpha = 0.92f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )
            }

            Surface(
                color = PureWhite.copy(alpha = 0.24f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "$storyCount قصص",
                    style = MaterialTheme.typography.labelMedium,
                    color = PureWhite,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun ParentProgressCard(
    profile: ChildProfile,
    totalStoriesCount: Int,
    badges: List<BadgeItem>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val unlockedBadges = badges.filter { it.isUnlocked }
    val progressRatio = (profile.storiesCompleted.toFloat() / totalStoriesCount.coerceAtLeast(1).toFloat())
        .coerceIn(0f, 1f)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .clickable(onClick = onClick)
            .testTag("parent_progress_card"),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = DeepPurple),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(DeepPurple, DeepPurpleLight)
                    )
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.home_parent_card_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = PureWhite
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "أنجز ${profile.name} ${profile.storiesCompleted} من $totalStoriesCount قصص ممتعة",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PureWhite.copy(alpha = 0.88f)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(SunnyYellow.copy(alpha = 0.25f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = StarGold,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                LinearProgressIndicator(
                    progress = { progressRatio.coerceAtLeast(0.08f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(50)),
                    color = SunnyYellow,
                    trackColor = PureWhite.copy(alpha = 0.22f),
                    strokeCap = StrokeCap.Round
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "تقدم القراءة: ${(progressRatio * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = PureWhite.copy(alpha = 0.9f)
                    )
                    Text(
                        text = "${unlockedBadges.size} / ${badges.size} أوسمة",
                        style = MaterialTheme.typography.labelMedium,
                        color = StarGold
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val previewBadges = if (unlockedBadges.isNotEmpty()) {
                    unlockedBadges.take(2)
                } else {
                    badges.take(2)
                }
                previewBadges.forEach { badge ->
                    Surface(
                        color = PureWhite.copy(alpha = if (badge.isUnlocked) 0.22f else 0.12f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = if (badge.isUnlocked) StarGold else PureWhite.copy(alpha = 0.5f),
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = badge.title,
                                style = MaterialTheme.typography.labelSmall,
                                color = PureWhite
                            )
                        }
                    }
                }
            }

            Surface(
                color = PureWhite,
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable(onClick = onClick)
                    .testTag("parent_progress_cta")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.home_parent_card_cta),
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepPurple
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = DeepPurple,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
