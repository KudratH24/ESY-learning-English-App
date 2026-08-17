package com.example.esy_learnenglishsmarter.features.learning.presentation.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esy_learnenglishsmarter.core.designsystem.component.bar.ESYTopBar
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYLearnEnglishSmarterTheme
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import kotlinx.coroutines.flow.collectLatest

@Composable
fun PracticeScreen(
    onBackClick: () -> Unit,
    viewModel: PracticeViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is PracticeEffect.PracticeCompleted -> {
                    // Future: Navigate to final summary or quiz
                    println("Practice Completed! Session Stats: ${viewModel.getSessionStats()}")
                }
            }
        }
    }

    when (val state = uiState) {
        is PracticeUiState.Loading -> {
            // Future: Show centered loading indicator
        }
        is PracticeUiState.Success -> {
            PracticeContent(
                uiModel = state.data,
                isAnswerSelected = state.isAnswerSelected,
                onBackClick = onBackClick,
                onOptionSelected = viewModel::selectOption,
                onCheckAnswer = viewModel::checkAnswer,
                onContinue = viewModel::continueToNextQuestion,
                modifier = modifier
            )
        }
        is PracticeUiState.Error -> {
            // Future: Show error state
        }
    }
}

@Composable
fun PracticeContent(
    uiModel: PracticeUiModel,
    isAnswerSelected: Boolean,
    onBackClick: () -> Unit,
    onOptionSelected: (String) -> Unit,
    onCheckAnswer: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedProgress by androidx.compose.animation.core.animateFloatAsState(
        targetValue = uiModel.progress,
        animationSpec = androidx.compose.animation.core.spring(
            dampingRatio = androidx.compose.animation.core.Spring.DampingRatioMediumBouncy,
            stiffness = androidx.compose.animation.core.Spring.StiffnessLow
        ),
        label = "PracticeProgressAnimation"
    )

    ESYScreen(
        modifier = modifier,
        topBar = {
            ESYTopBar(
                title = "Practice",
                onBackClick = onBackClick
            )
        },
        bottomBar = {
            val haptic = androidx.compose.ui.platform.LocalHapticFeedback.current
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(ESYTheme.dimensions.screenPadding),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (!uiModel.showFeedback) {
                    ESYText(
                        text = "${uiModel.remainingQuestionsCount} question${if (uiModel.remainingQuestionsCount > 1) "s" else ""} remaining",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingSmall))
                }
                
                ESYPrimaryButton(
                    onClick = {
                        haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                        if (uiModel.showFeedback) onContinue() else onCheckAnswer()
                    },
                    enabled = isAnswerSelected,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ESYText(
                        text = if (uiModel.showFeedback) "Continue" else "Check Answer",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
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
                    text = "Practice ${uiModel.currentQuestionNumber} of ${uiModel.totalQuestions}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round
                )
            }

            // Question Card
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
                    ESYBadge(
                        text = uiModel.type.displayName,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    
                    ESYText(
                        text = uiModel.questionText,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (uiModel.hintText != null && !uiModel.showFeedback) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            ESYText(
                                text = uiModel.hintText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Answer Options
            Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
                uiModel.options.forEach { option ->
                    PracticeOptionCard(
                        option = option,
                        onClick = { onOptionSelected(option.id) },
                        enabled = !uiModel.showFeedback
                    )
                }
            }

            // Feedback Card
            if (uiModel.showFeedback) {
                FeedbackCard(
                    isCorrect = uiModel.isCorrect ?: false,
                    correctAnswer = uiModel.options.find { it.id == uiModel.correctOptionId }?.text ?: "",
                    explanation = uiModel.explanation
                )
            }
            
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingHuge))
        }
    }
}

@Composable
private fun FeedbackCard(
    isCorrect: Boolean,
    correctAnswer: String,
    explanation: String
) {
    val containerColor = if (isCorrect) {
        Color(0xFF4CAF50).copy(alpha = 0.1f) // Light success green
    } else {
        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.1f)
    }
    
    val contentColor = if (isCorrect) {
        Color(0xFF4CAF50)
    } else {
        MaterialTheme.colorScheme.error
    }

    ESYCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = containerColor
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(ESYTheme.dimensions.spacingSmall))
                ESYText(
                    text = if (isCorrect) "Correct!" else "Not quite.",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
            }
            
            if (!isCorrect) {
                ESYText(
                    text = "Correct answer: $correctAnswer",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            
            ESYText(
                text = explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PracticeOptionCard(
    option: PracticeOptionUiModel,
    onClick: () -> Unit,
    enabled: Boolean
) {
    val isSelected = option.state == OptionState.Selected
    val containerColor = when (option.state) {
        OptionState.Selected -> MaterialTheme.colorScheme.primaryContainer
        OptionState.Correct -> Color(0xFF4CAF50).copy(alpha = 0.2f)
        OptionState.Wrong -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.2f)
        OptionState.Disabled -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        else -> MaterialTheme.colorScheme.surfaceContainer
    }
    
    val contentColor = when (option.state) {
        OptionState.Selected -> MaterialTheme.colorScheme.onPrimaryContainer
        OptionState.Correct -> Color(0xFF4CAF50)
        OptionState.Wrong -> MaterialTheme.colorScheme.error
        OptionState.Disabled -> MaterialTheme.colorScheme.onSurfaceVariant
        else -> MaterialTheme.colorScheme.onSurface
    }

    ESYCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = enabled) { onClick() },
        containerColor = containerColor
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier.size(24.dp),
                contentAlignment = Alignment.Center
            ) {
                when (option.state) {
                    OptionState.Correct -> Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = Color(0xFF4CAF50)
                    )
                    OptionState.Wrong -> Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error
                    )
                    OptionState.Selected -> Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(MaterialTheme.colorScheme.primary, CircleShape)
                    )
                    else -> {
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), CircleShape)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.width(ESYTheme.dimensions.spacingMedium))
            
            ESYText(
                text = option.text,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = if (isSelected || option.state == OptionState.Correct) FontWeight.Bold else FontWeight.Normal,
                color = contentColor
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PracticeScreenPreview() {
    ESYLearnEnglishSmarterTheme(darkTheme = true) {
        val mockOptions = listOf(
            PracticeOptionUiModel("A", "study", OptionState.Selected, "Correct answer"),
            PracticeOptionUiModel("B", "studies", OptionState.Normal, "Singular form"),
            PracticeOptionUiModel("C", "studying", OptionState.Normal, "Continuous form"),
            PracticeOptionUiModel("D", "am study", OptionState.Normal, "Incorrect structure")
        )
        
        val mockModel = PracticeUiModel(
            lessonId = "l1",
            questionId = "q2",
            type = QuestionType.FillInBlank,
            questionText = "I ___ English every day.",
            hintText = "Choose the correct verb.",
            options = mockOptions,
            currentQuestionNumber = 2,
            totalQuestions = 5,
            remainingQuestionsCount = 1,
            progress = 0.4f,
            correctOptionId = "A",
            explanation = "We use the base form of the verb (study) with 'I' in the present simple for habits and routines."
        )
        
        PracticeContent(
            uiModel = mockModel,
            isAnswerSelected = true,
            onBackClick = {},
            onOptionSelected = {},
            onCheckAnswer = {},
            onContinue = {}
        )
    }
}
