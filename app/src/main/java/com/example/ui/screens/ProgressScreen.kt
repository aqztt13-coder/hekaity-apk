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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AltRoute
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.data.BadgeIconType
import com.example.data.BadgeItem
import com.example.data.ChildProfile
import com.example.data.MascotType
import com.example.data.Story
import com.example.data.StoryStateEntity
import com.example.ui.illustrations.MascotAvatar
import com.example.ui.theme.CoralPink
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleLight
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.MutedNavy
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SoftNavy
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmOrange

@Composable
fun ProgressScreen(
    profile: ChildProfile,
    badges: List<BadgeItem>,
    allStories: List<Story>,
    storyStates: Map<String, StoryStateEntity>,
    onUpdateProfile: (String, Int) -> Unit,
    onOpenStory: (Story) -> Unit,
    onDeleteCustomStory: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showEditDialog by remember { mutableStateOf(false) }
    val customStories = remember(allStories) { allStories.filter { it.isCustom } }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBackground)
            .testTag("progress_screen_list"),
        contentPadding = PaddingValues(16.dp, 16.dp, 16.dp, 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Text(
                text = stringResource(R.string.progress_title),
                style = MaterialTheme.typography.headlineLarge,
                color = DeepNavy
            )
        }

        // Child Profile Card with Parent Edit Action
        item {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = DeepPurple),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(listOf(DeepPurple, DeepPurpleLight)))
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(PureWhite.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        MascotAvatar(
                            mascot = MascotType.RABBIT,
                            size = 64.dp,
                            backgroundColor = SunnyYellow
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = profile.name,
                            style = MaterialTheme.typography.headlineMedium,
                            color = PureWhite
                        )
                        Text(
                            text = "العمر: ${profile.age} سنوات • قارئ مبدع",
                            style = MaterialTheme.typography.bodyMedium,
                            color = PureWhite.copy(alpha = 0.88f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            color = PureWhite.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { showEditDialog = true }
                                .testTag("edit_child_profile_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Edit,
                                    contentDescription = stringResource(R.string.progress_edit_profile),
                                    tint = PureWhite,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = stringResource(R.string.progress_edit_profile),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PureWhite
                                )
                            }
                        }
                    }
                }
            }
        }

        // 2x2 Vibrant Stats Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ProgressStatCard(
                        title = stringResource(R.string.progress_completed_stories),
                        value = profile.storiesCompleted.toString(),
                        color = SkyBlue,
                        icon = Icons.Filled.AutoStories,
                        modifier = Modifier.weight(1f)
                    )
                    ProgressStatCard(
                        title = stringResource(R.string.progress_reading_minutes),
                        value = "${profile.totalMinutes} د",
                        color = FreshGreen,
                        icon = Icons.Filled.Schedule,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ProgressStatCard(
                        title = stringResource(R.string.progress_stars_earned),
                        value = profile.starsEarned.toString(),
                        color = WarmOrange,
                        icon = Icons.Filled.Star,
                        modifier = Modifier.weight(1f)
                    )
                    ProgressStatCard(
                        title = stringResource(R.string.progress_streak_days),
                        value = "${profile.streakDays} يوم",
                        color = CoralPink,
                        icon = Icons.Filled.LocalFireDepartment,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Badges Section
        item {
            val unlockedCount = badges.count { it.isUnlocked }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.progress_badges_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = DeepNavy
                )
                Surface(
                    color = SunnyYellow.copy(alpha = 0.25f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "$unlockedCount من ${badges.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepNavy,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }
        }

        items(badges.chunked(2)) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { badge ->
                    BadgeCard(
                        badge = badge,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Custom Saved Stories Section
        if (customStories.isNotEmpty()) {
            item {
                Text(
                    text = "قصصي المبتكرة (${customStories.size})",
                    style = MaterialTheme.typography.headlineSmall,
                    color = DeepNavy
                )
            }
            items(customStories, key = { it.id }) { story ->
                val isDone = storyStates[story.id]?.isCompleted == true
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = CreamSurface,
                    border = BorderStroke(1.dp, CreamBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { onOpenStory(story) }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MascotAvatar(mascot = story.mascot, size = 48.dp)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = story.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = DeepNavy,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (isDone) "تمت قراءتها • ${story.pages.size} صفحات" else "${story.pages.size} صفحات مصورة",
                                style = MaterialTheme.typography.labelSmall,
                                color = SoftNavy
                            )
                        }
                        IconButton(onClick = { onDeleteCustomStory(story.id) }) {
                            Icon(
                                imageVector = Icons.Filled.DeleteOutline,
                                contentDescription = "حذف القصة",
                                tint = MutedNavy
                            )
                        }
                    }
                }
            }
        }
    }

    if (showEditDialog) {
        EditChildProfileDialog(
            initialName = profile.name,
            initialAge = profile.age,
            onDismiss = { showEditDialog = false },
            onSave = { newName, newAge ->
                onUpdateProfile(newName, newAge)
                showEditDialog = false
            }
        )
    }
}

@Composable
private fun ProgressStatCard(
    title: String,
    value: String,
    color: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(PureWhite.copy(alpha = 0.24f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = PureWhite,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = PureWhite,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = PureWhite.copy(alpha = 0.92f)
            )
        }
    }
}

@Composable
private fun BadgeCard(
    badge: BadgeItem,
    modifier: Modifier = Modifier
) {
    val iconVector = when (badge.iconType) {
        BadgeIconType.BOOK -> Icons.Filled.AutoStories
        BadgeIconType.COMPASS -> Icons.Filled.Explore
        BadgeIconType.MOON -> Icons.Filled.Bedtime
        BadgeIconType.MAGIC_WAND -> Icons.Filled.AutoAwesome
        BadgeIconType.PAW -> Icons.Filled.Pets
        BadgeIconType.HEART -> Icons.Filled.Favorite
        BadgeIconType.ROCKET -> Icons.Filled.RocketLaunch
        BadgeIconType.QUIZ -> Icons.Filled.Quiz
        BadgeIconType.BRANCH -> Icons.Filled.AltRoute
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = if (badge.isUnlocked) CreamSurface else CreamSurface.copy(alpha = 0.65f),
        border = BorderStroke(
            width = if (badge.isUnlocked) 2.dp else 1.dp,
            color = if (badge.isUnlocked) badge.accent.primary else CreamBorder
        ),
        shadowElevation = if (badge.isUnlocked) 3.dp else 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(
                        if (badge.isUnlocked) badge.accent.primary else CreamBorder.copy(alpha = 0.6f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (badge.isUnlocked) iconVector else Icons.Filled.Lock,
                    contentDescription = badge.title,
                    tint = if (badge.isUnlocked) PureWhite else MutedNavy,
                    modifier = Modifier.size(26.dp)
                )
            }

            Text(
                text = badge.title,
                style = MaterialTheme.typography.titleSmall,
                color = if (badge.isUnlocked) DeepNavy else MutedNavy,
                textAlign = TextAlign.Center
            )
            Text(
                text = badge.description,
                style = MaterialTheme.typography.labelSmall,
                color = if (badge.isUnlocked) SoftNavy else MutedNavy,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}

@Composable
private fun EditChildProfileDialog(
    initialName: String,
    initialAge: Int,
    onDismiss: () -> Unit,
    onSave: (String, Int) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var age by remember { mutableIntStateOf(initialAge.coerceIn(3, 10)) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = CreamSurface,
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.progress_edit_profile),
                    style = MaterialTheme.typography.headlineSmall,
                    color = DeepNavy
                )

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(stringResource(R.string.maker_child_name_label)) },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DeepPurple,
                        unfocusedBorderColor = CreamBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("profile_name_input")
                )

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.progress_age_label),
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepNavy
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = CreamBackground,
                            shape = CircleShape,
                            border = BorderStroke(1.dp, CreamBorder)
                        ) {
                            IconButton(
                                onClick = { age = (age - 1).coerceAtLeast(3) },
                                modifier = Modifier.testTag("profile_age_minus")
                            ) {
                                Icon(Icons.Filled.Remove, contentDescription = "تقليل العمر", tint = DeepNavy)
                            }
                        }

                        Text(
                            text = "$age سنوات",
                            style = MaterialTheme.typography.headlineMedium,
                            color = DeepPurple
                        )

                        Surface(
                            color = CreamBackground,
                            shape = CircleShape,
                            border = BorderStroke(1.dp, CreamBorder)
                        ) {
                            IconButton(
                                onClick = { age = (age + 1).coerceAtMost(10) },
                                modifier = Modifier.testTag("profile_age_plus")
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = "زيادة العمر", tint = DeepNavy)
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = stringResource(R.string.progress_cancel), color = DeepNavy)
                    }
                    Button(
                        onClick = { onSave(name, age) },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepPurple),
                        modifier = Modifier
                            .weight(1.2f)
                            .testTag("profile_save_button")
                    ) {
                        Text(text = stringResource(R.string.progress_save_profile), color = PureWhite)
                    }
                }
            }
        }
    }
}
