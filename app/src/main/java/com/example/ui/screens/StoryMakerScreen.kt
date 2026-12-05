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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdded
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.MakerHeroOption
import com.example.data.MakerMoralOption
import com.example.data.MakerSettingOption
import com.example.data.PreloadedStories
import com.example.data.Story
import com.example.ui.illustrations.MascotAvatar
import com.example.ui.illustrations.StorySceneIllustration
import com.example.ui.theme.CoralPink
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleSoft
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SoftNavy
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmOrange
import com.example.viewmodel.StoryMakerGenState
import com.example.viewmodel.StoryMakerUiState

@Composable
fun StoryMakerScreen(
    makerState: StoryMakerUiState,
    defaultChildName: String,
    onStepChange: (Int) -> Unit,
    onSelectHero: (MakerHeroOption) -> Unit,
    onSelectSetting: (MakerSettingOption) -> Unit,
    onSelectMoral: (MakerMoralOption) -> Unit,
    onChildNameChange: (String) -> Unit,
    onGenerateClick: () -> Unit,
    onGenerateOfflineClick: () -> Unit,
    onSaveStory: () -> Unit,
    onReadStory: (Story) -> Unit,
    onResetMaker: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBackground)
            .testTag("story_maker_screen"),
        contentPadding = PaddingValues(16.dp, 16.dp, 16.dp, 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Header
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(R.string.maker_title),
                    style = MaterialTheme.typography.headlineLarge,
                    color = DeepNavy
                )
                Text(
                    text = stringResource(R.string.maker_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftNavy
                )
            }
        }

        // Generation States (Loading, Error, or Generated Story Preview)
        when (val gen = makerState.generationState) {
            is StoryMakerGenState.Loading -> {
                item {
                    MakerLoadingCard(hero = makerState.selectedHero)
                }
            }

            is StoryMakerGenState.Error -> {
                item {
                    MakerErrorCard(
                        message = gen.message,
                        onRetryAi = onGenerateClick,
                        onUseOffline = onGenerateOfflineClick,
                        onBackToSteps = onResetMaker
                    )
                }
            }

            is StoryMakerGenState.Success -> {
                item {
                    GeneratedStoryResultCard(
                        story = gen.story,
                        isSaved = gen.isSavedToLibrary,
                        generatedOffline = gen.generatedOffline,
                        onReadNow = { onReadStory(gen.story) },
                        onSave = onSaveStory,
                        onCreateAnother = onResetMaker
                    )
                }
            }

            is StoryMakerGenState.Idle -> {
                // Visual 3-Step Indicator
                item {
                    ThreeStepIndicator(
                        currentStep = makerState.step,
                        onStepClick = onStepChange
                    )
                }

                // Step Content
                item {
                    when (makerState.step) {
                        1 -> HeroSelectionStep(
                            selectedHero = makerState.selectedHero,
                            onSelectHero = onSelectHero
                        )

                        2 -> SettingSelectionStep(
                            selectedHero = makerState.selectedHero,
                            selectedSetting = makerState.selectedSetting,
                            onSelectSetting = onSelectSetting
                        )

                        else -> MoralAndNameStep(
                            childName = makerState.childNameInput,
                            placeholderName = defaultChildName,
                            selectedMoral = makerState.selectedMoral,
                            onChildNameChange = onChildNameChange,
                            onSelectMoral = onSelectMoral
                        )
                    }
                }

                // Step Navigation Footer
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (makerState.step > 1) {
                            OutlinedButton(
                                onClick = { onStepChange(makerState.step - 1) },
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.5.dp, DeepNavy),
                                contentPadding = PaddingValues(vertical = 14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("maker_prev_step_btn")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = stringResource(R.string.reader_previous), style = MaterialTheme.typography.labelLarge)
                            }
                        }

                        if (makerState.step < 3) {
                            Button(
                                onClick = { onStepChange(makerState.step + 1) },
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(containerColor = DeepPurple),
                                contentPadding = PaddingValues(vertical = 14.dp),
                                modifier = Modifier
                                    .weight(1.4f)
                                    .testTag("maker_next_step_btn")
                            ) {
                                Text(text = stringResource(R.string.reader_next), style = MaterialTheme.typography.labelLarge, color = PureWhite)
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = PureWhite, modifier = Modifier.size(18.dp))
                            }
                        } else {
                            Button(
                                onClick = onGenerateClick,
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(containerColor = CoralPink),
                                contentPadding = PaddingValues(vertical = 14.dp),
                                modifier = Modifier
                                    .weight(1.5f)
                                    .testTag("maker_generate_btn")
                            ) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = PureWhite, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = stringResource(R.string.maker_generate_btn),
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
}

@Composable
private fun ThreeStepIndicator(
    currentStep: Int,
    onStepClick: (Int) -> Unit
) {
    val steps = listOf(
        1 to "البطل",
        2 to "المكان",
        3 to "الدرس"
    )
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = CreamSurface,
        border = BorderStroke(1.dp, CreamBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            steps.forEach { (stepNum, label) ->
                val isActive = currentStep == stepNum
                val isDone = currentStep > stepNum
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = when {
                        isActive -> DeepPurple
                        isDone -> FreshGreen.copy(alpha = 0.16f)
                        else -> CreamBackground
                    },
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onStepClick(stepNum) }
                        .testTag("maker_step_tab_$stepNum")
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isActive -> PureWhite
                                        isDone -> FreshGreen
                                        else -> CreamBorder
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isDone) {
                                Icon(Icons.Filled.Check, contentDescription = null, tint = PureWhite, modifier = Modifier.size(14.dp))
                            } else {
                                Text(
                                    text = stepNum.toString(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isActive) DeepPurple else DeepNavy,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isActive) PureWhite else DeepNavy
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroSelectionStep(
    selectedHero: MakerHeroOption,
    onSelectHero: (MakerHeroOption) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = stringResource(R.string.maker_step_hero),
            style = MaterialTheme.typography.headlineSmall,
            color = DeepNavy
        )
        PreloadedStories.makerHeroes.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { hero ->
                    val isSelected = hero.id == selectedHero.id
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(24.dp))
                            .clickable { onSelectHero(hero) }
                            .testTag("maker_hero_${hero.id}"),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) hero.accent.primary else CreamSurface
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 2.5.dp else 1.dp,
                            color = if (isSelected) DeepNavy else CreamBorder
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MascotAvatar(
                                mascot = hero.mascot,
                                size = 62.dp,
                                backgroundColor = if (isSelected) PureWhite.copy(alpha = 0.28f) else hero.accent.primary
                            )
                            Text(
                                text = hero.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isSelected) PureWhite else DeepNavy,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = hero.trait,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) PureWhite.copy(alpha = 0.9f) else SoftNavy,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingSelectionStep(
    selectedHero: MakerHeroOption,
    selectedSetting: MakerSettingOption,
    onSelectSetting: (MakerSettingOption) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = stringResource(R.string.maker_step_setting),
            style = MaterialTheme.typography.headlineSmall,
            color = DeepNavy
        )
        PreloadedStories.makerSettings.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { setting ->
                    val isSelected = setting.id == selectedSetting.id
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(24.dp))
                            .clickable { onSelectSetting(setting) }
                            .testTag("maker_setting_${setting.id}"),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) setting.accent.primary else CreamSurface
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 2.5.dp else 1.dp,
                            color = if (isSelected) DeepNavy else CreamBorder
                        )
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(84.dp)
                            ) {
                                StorySceneIllustration(
                                    sceneType = setting.sceneType,
                                    mascot = selectedHero.mascot,
                                    contentDescriptionText = setting.title,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = setting.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (isSelected) PureWhite else DeepNavy,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = setting.subtitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) PureWhite.copy(alpha = 0.9f) else SoftNavy,
                                    maxLines = 2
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
private fun MoralAndNameStep(
    childName: String,
    placeholderName: String,
    selectedMoral: MakerMoralOption,
    onChildNameChange: (String) -> Unit,
    onSelectMoral: (MakerMoralOption) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            text = stringResource(R.string.maker_step_moral),
            style = MaterialTheme.typography.headlineSmall,
            color = DeepNavy
        )

        OutlinedTextField(
            value = childName,
            onValueChange = onChildNameChange,
            label = { Text(stringResource(R.string.maker_child_name_label)) },
            placeholder = { Text("مثال: $placeholderName") },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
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
                .testTag("maker_child_name_input")
        )

        PreloadedStories.makerMorals.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { moral ->
                    val isSelected = moral.id == selectedMoral.id
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(22.dp))
                            .clickable { onSelectMoral(moral) }
                            .testTag("maker_moral_${moral.id}"),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) moral.accent.primary else CreamSurface
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 2.5.dp else 1.dp,
                            color = if (isSelected) DeepNavy else CreamBorder
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = moral.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isSelected) PureWhite else DeepNavy
                            )
                            Text(
                                text = moral.description,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) PureWhite.copy(alpha = 0.92f) else SoftNavy
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MakerLoadingCard(hero: MakerHeroOption) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = DeepPurpleSoft,
        border = BorderStroke(1.5.dp, DeepPurple.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MascotAvatar(mascot = hero.mascot, size = 84.dp)
            CircularProgressIndicator(color = DeepPurple, strokeWidth = 4.dp)
            Text(
                text = stringResource(R.string.maker_loading_title),
                style = MaterialTheme.typography.headlineSmall,
                color = DeepNavy,
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(R.string.maker_loading_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = SoftNavy,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun MakerErrorCard(
    message: String,
    onRetryAi: () -> Unit,
    onUseOffline: () -> Unit,
    onBackToSteps: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = CreamSurface,
        border = BorderStroke(1.5.dp, WarmOrange.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = DeepNavy,
                textAlign = TextAlign.Center
            )
            Button(
                onClick = onRetryAi,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = DeepPurple),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null, tint = PureWhite)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "إعادة المحاولة", color = PureWhite)
            }
            Button(
                onClick = onUseOffline,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = FreshGreen),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("maker_offline_fallback_btn")
            ) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = PureWhite)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = stringResource(R.string.maker_offline_btn), color = PureWhite)
            }
            OutlinedButton(
                onClick = onBackToSteps,
                shape = RoundedCornerShape(50),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "تعديل الاختيارات", color = DeepNavy)
            }
        }
    }
}

@Composable
private fun GeneratedStoryResultCard(
    story: Story,
    isSaved: Boolean,
    generatedOffline: Boolean,
    onReadNow: () -> Unit,
    onSave: () -> Unit,
    onCreateAnother: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("maker_result_card"),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = CreamSurface),
        border = BorderStroke(2.dp, story.accent.primary.copy(alpha = 0.4f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
            ) {
                StorySceneIllustration(
                    sceneType = story.pages.firstOrNull()?.sceneType ?: com.example.data.SceneType.MAGIC_FOREST,
                    mascot = story.mascot,
                    contentDescriptionText = story.title,
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(14.dp),
                    color = if (generatedOffline) FreshGreen else SunnyYellow,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = if (generatedOffline) "حكاية فورية جاهزة" else "حكاية مبتكرة خصيصاً لك",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (generatedOffline) PureWhite else DeepNavy,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = DeepNavy
                )
                Text(
                    text = story.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftNavy
                )

                // First page teaser
                story.pages.firstOrNull()?.let { firstPage ->
                    Surface(
                        color = CreamBackground,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, CreamBorder)
                    ) {
                        Text(
                            text = firstPage.text,
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepNavy,
                            maxLines = 4,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                Button(
                    onClick = onReadNow,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = SkyBlue),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("maker_read_now_btn")
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = PureWhite)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.maker_read_now_btn),
                        style = MaterialTheme.typography.labelLarge,
                        color = PureWhite
                    )
                }

                Button(
                    onClick = onSave,
                    enabled = !isSaved,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSaved) FreshGreen else DeepPurple,
                        disabledContainerColor = FreshGreen,
                        disabledContentColor = PureWhite
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("maker_save_library_btn")
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.CheckCircle else Icons.Filled.Save,
                        contentDescription = null,
                        tint = PureWhite
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isSaved) stringResource(R.string.maker_saved_btn) else stringResource(R.string.maker_save_btn),
                        style = MaterialTheme.typography.labelLarge,
                        color = PureWhite
                    )
                }

                OutlinedButton(
                    onClick = onCreateAnother,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.5.dp, CreamBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("maker_create_another_btn")
                ) {
                    Text(
                        text = stringResource(R.string.maker_create_another_btn),
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepNavy
                    )
                }
            }
        }
    }
}
