package com.example.esy_learnenglishsmarter.features.learning.presentation.step

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYSecondaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.core.domain.model.step.StepQuizQuestion

@Composable
fun StepQuizDialog(
    stepNumber: Int,
    questions: List<StepQuizQuestion>,
    passScorePercentage: Int,
    quizResult: QuizResult?,
    onDismiss: () -> Unit,
    onSubmitAnswers: (Map<Int, Int>) -> Unit,
    onRetry: () -> Unit
) {
    val selectedAnswers = remember { mutableStateMapOf<Int, Int>() }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .clip(RoundedCornerShape(24.dp)),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ESYText(
                        text = "Step $stepNumber Mastery Quiz",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (quizResult != null) {
                    // Result View
                    QuizResultSection(
                        stepNumber = stepNumber,
                        passScorePercentage = passScorePercentage,
                        result = quizResult,
                        onDismiss = onDismiss,
                        onRetry = {
                            selectedAnswers.clear()
                            onRetry()
                        }
                    )
                } else {
                    // Question List View
                    questions.forEachIndexed { qIndex, question ->
                        QuestionCardItem(
                            questionIndex = qIndex + 1,
                            question = question,
                            selectedOption = selectedAnswers[qIndex],
                            onOptionSelect = { optionIndex ->
                                selectedAnswers[qIndex] = optionIndex
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    val allAnswered = selectedAnswers.size == questions.size

                    ESYPrimaryButton(
                        onClick = { onSubmitAnswers(selectedAnswers.toMap()) },
                        enabled = allAnswered,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        ESYText(
                            text = if (allAnswered) "Submit Quiz (${selectedAnswers.size}/${questions.size})" else "Answer all ${questions.size} questions to submit",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuestionCardItem(
    questionIndex: Int,
    question: StepQuizQuestion,
    selectedOption: Int?,
    onOptionSelect: (Int) -> Unit
) {
    ESYCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column {
            ESYText(
                text = "Question $questionIndex",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            ESYText(
                text = question.prompt,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(12.dp))

            question.options.forEachIndexed { optIndex, optionText ->
                val isSelected = selectedOption == optIndex
                
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (isSelected) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceContainerHigh
                        )
                        .border(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable { onOptionSelect(optIndex) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surfaceVariant
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            ESYText(
                                text = "${('A' + optIndex)}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        ESYText(
                            text = optionText,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizResultSection(
    stepNumber: Int,
    passScorePercentage: Int = 80,
    result: QuizResult,
    onDismiss: () -> Unit,
    onRetry: () -> Unit
) {
    LaunchedEffect(result.isPassed) {
        try {
            val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 100)
            if (result.isPassed) {
                toneGen.startTone(ToneGenerator.TONE_PROP_BEEP, 300)
            } else {
                toneGen.startTone(ToneGenerator.TONE_PROP_NACK, 400)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(
            imageVector = if (result.isPassed) Icons.Default.EmojiEvents else Icons.Default.Warning,
            contentDescription = null,
            tint = if (result.isPassed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            modifier = Modifier.size(72.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        ESYText(
            text = if (result.isPassed) "Congratulations! Step Passed 🎉" else "Keep Practicing!",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = if (result.isPassed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )

        Spacer(modifier = Modifier.height(4.dp))

        ESYText(
            text = "Scored ${result.scorePercentage}% (${result.correctCount}/${result.totalCount} Correct)",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (result.isPassed) {
            var visible by remember { mutableStateOf(false) }
            LaunchedEffect(Unit) { visible = true }

            AnimatedVisibility(
                visible = visible,
                enter = scaleIn() + fadeIn()
            ) {
                val bannerText = if (stepNumber % 10 == 0) {
                    val tier = stepNumber / 10
                    val badgeName = when (tier) {
                        1 -> "🥉 Bronze Master"
                        2 -> "🥈 Silver Master"
                        3 -> "🥇 Gold Master"
                        4 -> "💎 Platinum Master"
                        5 -> "👑 Diamond Master"
                        else -> "🏆 Tier $tier Master"
                    }
                    "$badgeName Badge Unlocked! +${result.xpEarned} XP Earned! Step ${stepNumber + 1} Unlocked 🔓"
                } else {
                    "🌟 +${result.xpEarned} XP Earned! Step ${stepNumber + 1} Unlocked 🔓"
                }
                ESYBadge(
                    text = bannerText,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        } else {
            val requiredCount = ((result.totalCount * (passScorePercentage / 100f))).toInt()
            ESYText(
                text = "Score $passScorePercentage% or higher ($requiredCount out of ${result.totalCount}) to unlock Step ${stepNumber + 1}.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (result.isPassed) {
            ESYPrimaryButton(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            ) {
                ESYText(text = "Continue Learning Path 🚀")
            }
        } else {
            ESYPrimaryButton(
                onClick = onRetry,
                modifier = Modifier.fillMaxWidth()
            ) {
                ESYText(text = "Try Quiz Again")
            }
            
            Spacer(modifier = Modifier.height(8.dp))

            ESYSecondaryButton(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            ) {
                ESYText(text = "Review Lesson Material")
            }
        }
    }
}
