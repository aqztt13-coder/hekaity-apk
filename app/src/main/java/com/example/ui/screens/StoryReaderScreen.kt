package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AltRoute
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.MusicOff
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TextDecrease
import androidx.compose.material.icons.filled.TextIncrease
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.audio.ArabicTtsController
import com.example.audio.SoundEffectsController
import com.example.data.QuizQuestion
import com.example.data.Story
import com.example.ui.illustrations.MascotAvatar
import com.example.ui.illustrations.StorySceneIllustration
import com.example.ui.theme.BlabelooFontFamily
import com.example.ui.theme.CoralPink
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftNavy
import com.example.ui.theme.StarGold
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmOrange
import kotlinx.coroutines.launch

@Composable
fun StoryReaderScreen(
    story: Story,
    childName: String,
    isBookmarked: Boolean,
    bedtimeModeEnabled: Boolean,
    soundEffectsEnabled: Boolean,
    soundEffects: SoundEffectsController,
    onToggleBedtimeMode: () -> Unit,
    onToggleSoundEffects: () -> Unit,
    onToggleBookmark: () -> Unit,
    onCompleteStory: () -> Unit,
    onSubmitQuizResult: suspend (String, Int) -> Int,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val ttsController = remember { ArabicTtsController(context) }
    val isSpeaking by ttsController.isSpeaking.collectAsStateWithLifecycle()
    val isArabicSupported by ttsController.isArabicSupported.collectAsStateWithLifecycle()

    // Linear page index & interactive branching stack
    var currentPageIndex by remember(story.id) { mutableIntStateOf(0) }
    val pathStack = remember(story.id) {
        mutableStateListOf(story.pages.firstOrNull()?.pageId ?: "p1")
    }

    var fontSizeSp by remember { mutableFloatStateOf(21f) }
    var showQuizDialog by remember { mutableStateOf(false) }
    var showCelebration by remember { mutableStateOf(false) }
    var hasRecordedCompletion by remember(story.id) { mutableStateOf(false) }
    var quizBonusEarned by remember(story.id) { mutableIntStateOf(0) }
    var ttsNotice by remember { mutableStateOf<String?>(null) }

    // Smooth Bedtime Dark-Navy Theme colors
    val bgColor by animateColorAsState(
        targetValue = if (bedtimeModeEnabled) Color(0xFF141829) else CreamBackground,
        label = "reader_bg"
    )
    val surfaceColor by animateColorAsState(
        targetValue = if (bedtimeModeEnabled) Color(0xFF1E243B) else CreamSurface,
        label = "reader_surface"
    )
    val borderColor by animateColorAsState(
        targetValue = if (bedtimeModeEnabled) Color(0xFF333D61) else CreamBorder,
        label = "reader_border"
    )
    val primaryTextColor by animateColorAsState(
        targetValue = if (bedtimeModeEnabled) Color(0xFFF5EFE2) else DeepNavy,
        label = "reader_text"
    )
    val secondaryTextColor by animateColorAsState(
        targetValue = if (bedtimeModeEnabled) Color(0xFFB3BBD4) else SoftNavy,
        label = "reader_subtext"
    )

    val pages = story.pages
    val currentPage = if (story.isInteractive) {
        val currentId = pathStack.lastOrNull()
        pages.firstOrNull { it.pageId == currentId } ?: pages.firstOrNull()
    } else {
        val safeIdx = currentPageIndex.coerceIn(0, (pages.size - 1).coerceAtLeast(0))
        pages.getOrNull(safeIdx)
    }

    val isAtStart = if (story.isInteractive) pathStack.size <= 1 else currentPageIndex <= 0
    val isEnding = if (story.isInteractive) {
        currentPage?.isEnding == true ||
            (currentPage?.choices.isNullOrEmpty() && currentPage?.nextPageId == null)
    } else {
        currentPageIndex >= pages.lastIndex
    }

    val activeStepNumber = if (story.isInteractive) pathStack.size else currentPageIndex + 1
    val estimatedTotalSteps = if (story.isInteractive) 4 else pages.size.coerceAtLeast(1)

    LaunchedEffect(currentPage?.pageId, currentPageIndex) {
        ttsController.stop()
        ttsNotice = null
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsController.release()
        }
    }

    BackHandler {
        ttsController.stop()
        if (story.isInteractive && pathStack.size > 1) {
            pathStack.removeAt(pathStack.lastIndex)
            soundEffects.playPageTurn()
        } else {
            onClose()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top Controls Bar with Close, Font Size, Bedtime Moon/Sun, Sound Mute/Unmute, and Bookmark
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = {
                    ttsController.stop()
                    onClose()
                },
                modifier = Modifier.testTag("reader_close_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "إغلاق القارئ",
                    tint = primaryTextColor
                )
            }

            Text(
                text = story.title,
                style = MaterialTheme.typography.titleSmall,
                color = primaryTextColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                textAlign = TextAlign.Center
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { fontSizeSp = (fontSizeSp - 2f).coerceAtLeast(17f) },
                    modifier = Modifier.testTag("reader_font_decrease")
                ) {
                    Icon(
                        imageVector = Icons.Filled.TextDecrease,
                        contentDescription = "تصغير الخط",
                        tint = primaryTextColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(
                    onClick = { fontSizeSp = (fontSizeSp + 2f).coerceAtMost(28f) },
                    modifier = Modifier.testTag("reader_font_increase")
                ) {
                    Icon(
                        imageVector = Icons.Filled.TextIncrease,
                        contentDescription = "تكبير الخط",
                        tint = primaryTextColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(
                    onClick = onToggleBedtimeMode,
                    modifier = Modifier.testTag("reader_bedtime_toggle")
                ) {
                    Icon(
                        imageVector = if (bedtimeModeEnabled) Icons.Filled.WbSunny else Icons.Filled.Bedtime,
                        contentDescription = stringResource(R.string.reader_bedtime_mode),
                        tint = if (bedtimeModeEnabled) SunnyYellow else DeepPurple,
                        modifier = Modifier.size(21.dp)
                    )
                }
                IconButton(
                    onClick = onToggleSoundEffects,
                    modifier = Modifier.testTag("reader_sound_toggle")
                ) {
                    Icon(
                        imageVector = if (soundEffectsEnabled) Icons.Filled.MusicNote else Icons.Filled.MusicOff,
                        contentDescription = stringResource(
                            if (soundEffectsEnabled) R.string.reader_sound_on else R.string.reader_sound_off
                        ),
                        tint = if (soundEffectsEnabled) FreshGreen else secondaryTextColor,
                        modifier = Modifier.size(21.dp)
                    )
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("reader_bookmark_button")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "المفضلة",
                        tint = if (isBookmarked) CoralPink else primaryTextColor,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
        }

        // Progress Bar & Step Counter
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val progress = (activeStepNumber.toFloat() / estimatedTotalSteps.toFloat()).coerceIn(0.1f, 1f)
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50)),
                color = if (bedtimeModeEnabled) SunnyYellow else story.accent.primary,
                trackColor = if (bedtimeModeEnabled) Color(0xFF283150) else story.accent.soft,
                strokeCap = StrokeCap.Round
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (story.isInteractive) "المشهد $activeStepNumber" else "صفحة $activeStepNumber من ${pages.size}",
                    style = MaterialTheme.typography.labelMedium,
                    color = secondaryTextColor
                )
                if (!currentPage?.caption.isNullOrBlank()) {
                    Text(
                        text = currentPage?.caption.orEmpty(),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (bedtimeModeEnabled) SunnyYellow else story.accent.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Main Scrollable Storybook Area
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (currentPage != null) {
                AnimatedContent(
                    targetState = currentPage,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "story_page_scene"
                ) { page ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(236.dp),
                        shape = RoundedCornerShape(28.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        StorySceneIllustration(
                            sceneType = page.sceneType,
                            mascot = story.mascot,
                            contentDescriptionText = page.caption.ifBlank { story.title },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                // Arabic Audio Narration Button
                val unavailableText = stringResource(R.string.reader_tts_unavailable)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Button(
                        onClick = {
                            if (isSpeaking) {
                                ttsController.stop()
                            } else {
                                if (!isArabicSupported) {
                                    ttsNotice = unavailableText
                                }
                                ttsController.speak(currentPage.text)
                            }
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSpeaking) CoralPink else DeepPurple,
                            contentColor = PureWhite
                        ),
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 11.dp),
                        modifier = Modifier.testTag("reader_listen_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Filled.Pause else Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isSpeaking) stringResource(R.string.reader_pause) else stringResource(R.string.reader_listen),
                            style = MaterialTheme.typography.labelLarge,
                            color = PureWhite
                        )
                    }
                }

                if (ttsNotice != null) {
                    Text(
                        text = ttsNotice.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = WarmOrange,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // Story Text Paper Card (Uses BlabelooFontFamily ONLY here)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = surfaceColor,
                    border = BorderStroke(1.5.dp, borderColor),
                    shadowElevation = 2.dp
                ) {
                    Text(
                        text = currentPage.text,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontFamily = BlabelooFontFamily,
                            fontSize = fontSizeSp.sp,
                            lineHeight = (fontSizeSp * 1.72f).sp,
                            fontWeight = FontWeight.Medium
                        ),
                        color = primaryTextColor,
                        modifier = Modifier
                            .padding(20.dp)
                            .testTag("reader_page_text")
                    )
                }

                // Replay button on interactive endings right below text for quick replay
                if (story.isInteractive && isEnding) {
                    OutlinedButton(
                        onClick = {
                            soundEffects.playChoiceSelected()
                            pathStack.clear()
                            pathStack.add(pages.firstOrNull()?.pageId ?: "start")
                        },
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.5.dp, FreshGreen),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("reader_replay_inline_btn")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, tint = FreshGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.reader_replay_adventure),
                            style = MaterialTheme.typography.labelLarge,
                            color = FreshGreen
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))
            }
        }

        // Bottom Area: 2 Colorful Choice Buttons OR Standard Page Navigation
        Surface(
            color = surfaceColor,
            shadowElevation = 8.dp,
            border = BorderStroke(1.dp, borderColor)
        ) {
            val choices = currentPage?.choices.orEmpty()
            if (story.isInteractive && choices.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AltRoute,
                                contentDescription = null,
                                tint = FreshGreen,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "اختر ماذا يفعل البطل:",
                                style = MaterialTheme.typography.labelLarge,
                                color = primaryTextColor
                            )
                        }
                        if (!isAtStart) {
                            Text(
                                text = "رجوع",
                                style = MaterialTheme.typography.labelMedium,
                                color = secondaryTextColor,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .clickable {
                                        soundEffects.playPageTurn()
                                        pathStack.removeAt(pathStack.lastIndex)
                                    }
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    choices.forEachIndexed { idx, choice ->
                        Button(
                            onClick = {
                                soundEffects.playChoiceSelected()
                                pathStack.add(choice.targetPageId)
                            },
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = choice.accent.primary,
                                contentColor = PureWhite
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 13.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reader_choice_$idx")
                        ) {
                            Text(
                                text = choice.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = PureWhite,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = {
                            soundEffects.playPageTurn()
                            if (story.isInteractive) {
                                if (pathStack.size > 1) {
                                    pathStack.removeAt(pathStack.lastIndex)
                                }
                            } else if (currentPageIndex > 0) {
                                currentPageIndex -= 1
                            }
                        },
                        enabled = !isAtStart,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.5.dp, if (!isAtStart) primaryTextColor else borderColor),
                        contentPadding = PaddingValues(vertical = 14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("reader_previous_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = if (!isAtStart) primaryTextColor else secondaryTextColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.reader_previous),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (!isAtStart) primaryTextColor else secondaryTextColor
                        )
                    }

                    Button(
                        onClick = {
                            if (isEnding) {
                                ttsController.stop()
                                soundEffects.playStoryComplete()
                                if (!hasRecordedCompletion) {
                                    hasRecordedCompletion = true
                                    onCompleteStory()
                                }
                                if (story.quiz.isNotEmpty()) {
                                    showQuizDialog = true
                                } else {
                                    showCelebration = true
                                }
                            } else {
                                soundEffects.playPageTurn()
                                if (story.isInteractive) {
                                    val nextId = currentPage?.nextPageId
                                    if (nextId != null) pathStack.add(nextId)
                                } else {
                                    currentPageIndex += 1
                                }
                            }
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isEnding) FreshGreen else story.accent.primary,
                            contentColor = PureWhite
                        ),
                        contentPadding = PaddingValues(vertical = 14.dp),
                        modifier = Modifier
                            .weight(1.3f)
                            .testTag("reader_next_button")
                    ) {
                        Text(
                            text = when {
                                isEnding && story.isInteractive -> stringResource(R.string.reader_finish_adventure)
                                isEnding -> stringResource(R.string.reader_finish)
                                else -> stringResource(R.string.reader_next)
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = PureWhite
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = if (isEnding) Icons.Filled.Celebration else Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }

    if (showQuizDialog && story.quiz.isNotEmpty()) {
        StoryMiniQuizDialog(
            story = story,
            soundEffects = soundEffects,
            onDismissToCelebration = { correctCount ->
                showQuizDialog = false
                coroutineScope.launch {
                    val bonus = onSubmitQuizResult(story.id, correctCount)
                    quizBonusEarned = bonus
                    soundEffects.playStoryComplete()
                    showCelebration = true
                }
            }
        )
    }

    if (showCelebration) {
        StoryCelebrationDialog(
            story = story,
            childName = childName,
            quizBonusStars = quizBonusEarned,
            onReadAgain = {
                showCelebration = false
                quizBonusEarned = 0
                if (story.isInteractive) {
                    pathStack.clear()
                    pathStack.add(pages.firstOrNull()?.pageId ?: "start")
                } else {
                    currentPageIndex = 0
                }
            },
            onBackToLibrary = {
                showCelebration = false
                onClose()
            }
        )
    }
}

@Composable
private fun StoryMiniQuizDialog(
    story: Story,
    soundEffects: SoundEffectsController,
    onDismissToCelebration: (Int) -> Unit
) {
    val questions = remember(story.id) {
        story.quiz.take(2).map { q ->
            // Deterministically shuffle options so correct answer position varies naturally
            val indexed = q.options.mapIndexed { idx, opt -> opt to (idx == q.correctIndex) }.shuffled()
            val newCorrectIdx = indexed.indexOfFirst { it.second }.coerceAtLeast(0)
            QuizQuestion(
                question = q.question,
                options = indexed.map { it.first },
                correctIndex = newCorrectIdx
            )
        }
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var correctCount by remember { mutableIntStateOf(0) }

    val activeQuestion = questions.getOrNull(currentIndex)
    val isLastQuestion = currentIndex >= questions.lastIndex

    Dialog(onDismissRequest = { onDismissToCelebration(correctCount) }) {
        Surface(
            shape = RoundedCornerShape(30.dp),
            color = CreamSurface,
            shadowElevation = 10.dp
        ) {
            if (activeQuestion != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(SunnyYellow.copy(alpha = 0.3f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Quiz,
                                    contentDescription = null,
                                    tint = WarmOrange,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Text(
                                text = stringResource(R.string.reader_quiz_title),
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepNavy
                            )
                        }
                        Surface(
                            color = DeepPurple.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "${currentIndex + 1} / ${questions.size}",
                                style = MaterialTheme.typography.labelMedium,
                                color = DeepPurple,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Text(
                        text = stringResource(R.string.reader_quiz_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftNavy
                    )

                    Text(
                        text = activeQuestion.question,
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepNavy
                    )

                    activeQuestion.options.forEachIndexed { optIdx, optionText ->
                        val answered = selectedOption != null
                        val isChosen = selectedOption == optIdx
                        val isCorrect = optIdx == activeQuestion.correctIndex

                        val cardBg = when {
                            answered && isCorrect -> FreshGreen.copy(alpha = 0.16f)
                            answered && isChosen && !isCorrect -> CoralPink.copy(alpha = 0.16f)
                            else -> CreamBackground
                        }
                        val cardBorder = when {
                            answered && isCorrect -> FreshGreen
                            answered && isChosen && !isCorrect -> CoralPink
                            else -> CreamBorder
                        }

                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = cardBg,
                            border = BorderStroke(1.5.dp, cardBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(enabled = !answered) {
                                    selectedOption = optIdx
                                    if (isCorrect) {
                                        correctCount += 1
                                        soundEffects.playQuizCorrect()
                                    } else {
                                        soundEffects.playQuizWrong()
                                    }
                                }
                                .testTag("quiz_option_$optIdx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DeepNavy,
                                    fontWeight = if (answered && isCorrect) FontWeight.Bold else FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                                if (answered && isCorrect) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "إجابة صحيحة",
                                        tint = FreshGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (selectedOption != null) {
                        val wasRight = selectedOption == activeQuestion.correctIndex
                        Text(
                            text = if (wasRight) "إجابة رائعة! أحسنت يا بطل 🌟" else "قريب جداً! الإجابة الصحيحة موضحة بالأخضر.",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (wasRight) FreshGreen else WarmOrange,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Button(
                            onClick = {
                                if (isLastQuestion) {
                                    onDismissToCelebration(correctCount)
                                } else {
                                    currentIndex += 1
                                    selectedOption = null
                                }
                            },
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(containerColor = DeepPurple),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quiz_next_button")
                        ) {
                            Text(
                                text = if (isLastQuestion) stringResource(R.string.reader_quiz_finish) else stringResource(R.string.reader_quiz_next),
                                style = MaterialTheme.typography.labelLarge,
                                color = PureWhite
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryCelebrationDialog(
    story: Story,
    childName: String,
    quizBonusStars: Int,
    onReadAgain: () -> Unit,
    onBackToLibrary: () -> Unit
) {
    Dialog(onDismissRequest = onBackToLibrary) {
        Surface(
            shape = RoundedCornerShape(30.dp),
            color = CreamSurface,
            shadowElevation = 10.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(30.dp))
                    Icon(Icons.Filled.Star, contentDescription = null, tint = SunnyYellow, modifier = Modifier.size(42.dp))
                    Icon(Icons.Filled.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(30.dp))
                }

                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(story.accent.soft),
                    contentAlignment = Alignment.Center
                ) {
                    MascotAvatar(mascot = story.mascot, size = 72.dp)
                }

                Text(
                    text = "أحسنت يا $childName!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DeepNavy,
                    textAlign = TextAlign.Center
                )

                Surface(
                    color = SunnyYellow.copy(alpha = 0.28f),
                    shape = RoundedCornerShape(50)
                ) {
                    val starsSummary = if (quizBonusStars > 0) {
                        "كسبت 15 نجمة للقراءة + $quizBonusStars نجوم للتحدي!"
                    } else {
                        stringResource(R.string.reader_celebration_stars)
                    }
                    Text(
                        text = starsSummary,
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepNavy,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }

                if (story.moral.isNotBlank()) {
                    Surface(
                        color = DeepPurple.copy(alpha = 0.08f),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "حكمة الحكاية:",
                                style = MaterialTheme.typography.labelMedium,
                                color = DeepPurple
                            )
                            Text(
                                text = story.moral,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepNavy,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Button(
                    onClick = onBackToLibrary,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = DeepPurple),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("celebration_back_button")
                ) {
                    Text(
                        text = stringResource(R.string.reader_celebration_back),
                        style = MaterialTheme.typography.labelLarge,
                        color = PureWhite,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }

                OutlinedButton(
                    onClick = onReadAgain,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.5.dp, if (story.isInteractive) FreshGreen else CreamBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("celebration_again_button")
                ) {
                    Text(
                        text = if (story.isInteractive) stringResource(R.string.reader_replay_adventure) else stringResource(R.string.reader_celebration_again),
                        style = MaterialTheme.typography.labelLarge,
                        color = if (story.isInteractive) FreshGreen else DeepNavy
                    )
                }
            }
        }
    }
}
