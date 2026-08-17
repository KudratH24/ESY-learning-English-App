package com.example.esy_learnenglishsmarter.features.learning.presentation.grammar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Done
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.component.bar.ESYTopBar
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYLearnEnglishSmarterTheme
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme

@Composable
fun GrammarScreen(
    uiModel: GrammarUiModel,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    onContinueClick: () -> Unit = {}
) {
    ESYScreen(
        modifier = modifier,
        topBar = {
            ESYTopBar(
                title = "Grammar",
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(ESYTheme.dimensions.screenPadding),
            verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingLarge)
        ) {
            // Progress Section
            Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
                ESYText(
                    text = "${uiModel.lessonTitle} • Rule ${uiModel.currentTopicIndex + 1} of ${uiModel.totalTopics}",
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

            // Hero Card (Topic Title)
            ESYCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(ESYTheme.dimensions.spacingMedium))
                    ESYText(
                        text = uiModel.title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            // Rule & Pattern Section
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
                    SectionHeader(title = "The Rule", icon = Icons.Rounded.Info)
                    ESYText(
                        text = uiModel.rule,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    
                    SectionHeader(title = "Structure")
                    ESYText(
                        text = uiModel.pattern,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontStyle = FontStyle.Italic,
                            letterSpacing = 0.5.sp
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Examples Section
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
                    SectionHeader(title = "Examples")
                    uiModel.examples.forEach { example ->
                        Column(modifier = Modifier.padding(bottom = 4.dp)) {
                            ESYText(
                                text = "• ${example.sentence}",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium
                            )
                            if (example.translation != null) {
                                ESYText(
                                    text = example.translation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(start = 16.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Common Mistakes Section
            if (uiModel.commonMistakes.isNotEmpty()) {
                ESYCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
                        SectionHeader(title = "Common Mistakes", color = MaterialTheme.colorScheme.error)
                        uiModel.commonMistakes.forEach { mistake ->
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    ESYText(
                                        text = mistake.incorrect,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.Done,
                                        contentDescription = null,
                                        tint = Color(0xFF4CAF50), // Standard Success Green
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    ESYText(
                                        text = mistake.correct,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    color: Color = MaterialTheme.colorScheme.primary
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        ESYText(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = color,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GrammarScreenPreview() {
    ESYLearnEnglishSmarterTheme(darkTheme = true) {
        val mockData = GrammarUiModel(
            lessonId = "1",
            lessonTitle = "Lesson 4",
            currentTopicIndex = 0,
            totalTopics = 3,
            title = "Present Continuous",
            rule = "Use the present continuous to talk about actions happening right now or around the current time.",
            pattern = "Subject + am/is/are + Verb-ing",
            examples = listOf(
                GrammarExample("I am studying English now.", "Estoy estudiando inglés ahora."),
                GrammarExample("They are playing football in the park.")
            ),
            commonMistakes = listOf(
                CommonMistake(
                    incorrect = "I studying English.",
                    correct = "I am studying English."
                )
            ),
            progress = 0.33f
        )
        GrammarScreen(uiModel = mockData)
    }
}
