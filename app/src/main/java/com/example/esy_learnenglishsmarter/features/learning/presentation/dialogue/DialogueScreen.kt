package com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue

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
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.core.designsystem.component.bar.ESYTopBar
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYLearnEnglishSmarterTheme
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.learning.domain.model.DifficultyLevel

@Composable
fun DialogueScreen(
    uiModel: DialogueUiModel,
    onBackClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier,
    onLineSpeakClick: (String) -> Unit = {}
) {
    ESYScreen(
        modifier = modifier,
        topBar = {
            ESYTopBar(
                title = "Dialogue",
                onBackClick = onBackClick
            )
        },
        bottomBar = {
            val haptic = androidx.compose.ui.platform.LocalHapticFeedback.current
            ESYPrimaryButton(
                onClick = {
                    haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                    onContinueClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(ESYTheme.dimensions.screenPadding)
            ) {
                ESYText(
                    text = "Continue",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    ) { _ ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(ESYTheme.dimensions.screenPadding),
            verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingLarge)
        ) {
            // Progress Header
            item {
                Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
                    ESYText(
                        text = "${uiModel.lessonTitle} • Dialogue ${uiModel.currentStep} of ${uiModel.totalSteps}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LinearProgressIndicator(
                        progress = { uiModel.progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        strokeCap = StrokeCap.Round
                    )
                }
            }

            // Dialogue Lines List
            items(uiModel.lines) { line ->
                DialogueLineBubble(
                    line = line,
                    onLineSpeakClick = onLineSpeakClick
                )
            }

            // Playback Controls
            item {
                PlaybackControlsSection()
            }

            // Key Expressions
            if (uiModel.keyExpressions.isNotEmpty()) {
                item {
                    KeyExpressionsSection(expressions = uiModel.keyExpressions)
                }
            }

            // Learning Tips
            if (uiModel.learningTips.isNotEmpty()) {
                item {
                    LearningTipsSection(tips = uiModel.learningTips)
                }
            }

            // Extra space for bottom bar
            item {
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingHuge))
            }
        }
    }
}

@Composable
private fun DialogueLineBubble(
    line: DialogueLineUiModel,
    modifier: Modifier = Modifier,
    onLineSpeakClick: (String) -> Unit = {}
) {
    ESYCard(
        modifier = modifier.fillMaxWidth(),
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Placeholder Avatar
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                ESYText(
                    text = line.speaker.name.take(1),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            
            Spacer(modifier = Modifier.width(ESYTheme.dimensions.spacingMedium))
            
            Column(modifier = Modifier.weight(1f)) {
                ESYText(
                    text = line.speaker.name,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                ESYText(
                    text = line.text,
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            IconButton(onClick = { onLineSpeakClick(line.text) }) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Speak line",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun PlaybackControlsSection() {
    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { /* Placeholder Replay */ }) {
                    Icon(
                        imageVector = Icons.Rounded.Replay,
                        contentDescription = "Replay",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = { /* Placeholder Play/Pause */ }) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = "Play",
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = { /* Placeholder Speed */ }) {
                    Icon(
                        imageVector = Icons.Rounded.Speed,
                        contentDescription = "Playback Speed",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            // Placeholder for time/progress if needed
            ESYText(
                text = "0:00 / 0:15",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun KeyExpressionsSection(expressions: List<KeyExpressionUiModel>) {
    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.Star,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                ESYText(
                    text = "Key Expressions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            
            expressions.forEach { expression ->
                Column {
                    ESYText(
                        text = expression.expression,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    ESYText(
                        text = expression.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun LearningTipsSection(tips: List<LearningTipUiModel>) {
    ESYCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                ESYText(
                    text = "Learning Tips",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            
            tips.forEach { tip ->
                ESYText(
                    text = "• ${tip.tip}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DialogueScreenPreview() {
    ESYLearnEnglishSmarterTheme(darkTheme = true) {
        val mockLines = listOf(
            DialogueLineUiModel(
                lineId = "1",
                speaker = SpeakerUiModel(id = "emma", name = "Emma"),
                text = "Good morning! How are you today?"
            ),
            DialogueLineUiModel(
                lineId = "2",
                speaker = SpeakerUiModel(id = "david", name = "David"),
                text = "I'm doing well. Thank you."
            )
        )
        
        val mockModel = DialogueUiModel(
            courseId = "c1",
            unitId = "u1",
            lessonId = "l1",
            dialogueId = "d1",
            lessonTitle = "Lesson 1",
            currentStep = 1,
            totalSteps = 5,
            progress = 0.2f,
            lines = mockLines,
            keyExpressions = listOf(
                KeyExpressionUiModel(
                    id = "k1",
                    expression = "Good morning",
                    explanation = "A common greeting used in the morning."
                )
            ),
            learningTips = listOf(
                LearningTipUiModel(
                    id = "t1",
                    tip = "Notice the greeting and polite response."
                )
            )
        )
        
        DialogueScreen(
            uiModel = mockModel,
            onBackClick = {},
            onContinueClick = {}
        )
    }
}
