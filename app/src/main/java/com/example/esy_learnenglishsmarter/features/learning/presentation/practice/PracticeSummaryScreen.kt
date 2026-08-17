package com.example.esy_learnenglishsmarter.features.learning.presentation.practice

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Help
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Grade
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYSecondaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYLearnEnglishSmarterTheme
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme

@Composable
fun PracticeSummaryScreen(
    uiModel: PracticeSummaryUiModel,
    onStartQuiz: () -> Unit,
    onPracticeAgain: () -> Unit,
    modifier: Modifier = Modifier
) {
    ESYScreen(
        modifier = modifier,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(ESYTheme.dimensions.screenPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)
            ) {
                ESYPrimaryButton(
                    onClick = onStartQuiz,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ESYText(
                        text = "Start Quiz",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                ESYSecondaryButton(
                    onClick = onPracticeAgain,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ESYText(
                        text = "Practice Again",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                ESYText(
                    text = "Complete the Quiz to unlock the next lesson.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    ) { _ ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(ESYTheme.dimensions.screenPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingHuge))
            
            // Celebration Icon
            Icon(
                imageVector = Icons.Rounded.EmojiEvents,
                contentDescription = null,
                modifier = Modifier.size(84.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
            
            // Performance Header
            ESYText(
                text = uiModel.performanceTitle,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            ESYText(
                text = uiModel.performanceMessage,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingMedium))

            if (uiModel.accuracyPercentage >= 80) {
                var visible by remember { mutableStateOf(false) }
                androidx.compose.runtime.LaunchedEffect(Unit) {
                    visible = true
                }
                androidx.compose.animation.AnimatedVisibility(
                    visible = visible,
                    enter = androidx.compose.animation.scaleIn(animationSpec = androidx.compose.animation.core.tween(600)) +
                            androidx.compose.animation.fadeIn(animationSpec = androidx.compose.animation.core.tween(600))
                ) {
                    com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge(
                        text = "🌟 Mastered! +${uiModel.xpEarned} XP",
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            } else {
                com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge(
                    text = "+${uiModel.xpEarned} XP Earned!",
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }

            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingHuge))

            // Statistics Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)
            ) {
                StatCard(
                    label = "Questions",
                    value = uiModel.totalQuestions.toString(),
                    icon = Icons.Rounded.Help,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = "Correct",
                    value = uiModel.correctAnswers.toString(),
                    icon = Icons.Rounded.CheckCircle,
                    iconTint = Color(0xFF4CAF50),
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingSmall))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)
            ) {
                StatCard(
                    label = "Wrong",
                    value = uiModel.wrongAnswers.toString(),
                    icon = Icons.Rounded.Warning,
                    iconTint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = "Accuracy",
                    value = "${uiModel.accuracyPercentage}%",
                    icon = Icons.Rounded.Grade,
                    iconTint = Color(0xFFFFB300), // Gold
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))

            // Strength Analysis
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Psychology,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        ESYText(
                            text = "Strength Analysis",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    AnalysisItem(
                        label = "Strongest Skill",
                        value = uiModel.strongestSkill,
                        color = Color(0xFF4CAF50)
                    )
                    
                    AnalysisItem(
                        label = "Needs More Practice",
                        value = uiModel.weakSkill,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingHuge))
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    iconTint: Color = MaterialTheme.colorScheme.primary
) {
    ESYCard(modifier = modifier) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            ESYText(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            ESYText(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun AnalysisItem(
    label: String,
    value: String,
    color: Color
) {
    Column {
        ESYText(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ESYText(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PracticeSummaryExcellentPreview() {
    ESYLearnEnglishSmarterTheme(darkTheme = true) {
        PracticeSummaryScreen(
            uiModel = PracticeSummaryUiModel(
                totalQuestions = 5,
                correctAnswers = 5,
                wrongAnswers = 0,
                accuracyPercentage = 100,
                performanceTitle = "Excellent!",
                performanceMessage = "You're ready for the Quiz."
            ),
            onStartQuiz = {},
            onPracticeAgain = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PracticeSummaryNeedsPracticePreview() {
    ESYLearnEnglishSmarterTheme(darkTheme = true) {
        PracticeSummaryScreen(
            uiModel = PracticeSummaryUiModel(
                totalQuestions = 5,
                correctAnswers = 2,
                wrongAnswers = 3,
                accuracyPercentage = 40,
                performanceTitle = "Good effort.",
                performanceMessage = "Practice once more before starting the Quiz."
            ),
            onStartQuiz = {},
            onPracticeAgain = {}
        )
    }
}
