package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYSecondaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeDetailUiState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeDetailViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SectionArrangeSentences(
    content: RealLifeScenarioContent,
    viewModel: RealLifeDetailViewModel,
    uiState: RealLifeDetailUiState
) {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            ESYText(
                text = "Arrange the Sentence",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        content.arrangeSentenceQuestions.forEach { exercise ->
            val selectedWords = remember { mutableStateListOf<String>() }
            var isSubmitted by remember { mutableStateOf(false) }
            val isCorrect = selectedWords.joinToString(" ") == exercise.correctSentence

            ESYCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = ESYTheme.dimensions.spacingMedium),
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Sort,
                            contentDescription = "Arrange",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            ESYText(
                                text = exercise.prompt.ifEmpty { "Put the words in the correct order to form a meaningful sentence." },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Construction Zone
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (isSubmitted) {
                                    if (isCorrect) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                                    else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                                }
                            )
                            .border(
                                width = 2.dp,
                                color = if (isSubmitted) {
                                    if (isCorrect) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.error
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant
                                },
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(12.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (selectedWords.isEmpty()) {
                            ESYText(
                                text = "Tap words to build the sentence...",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                            )
                        } else {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                selectedWords.forEach { word ->
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(
                                                if (isSubmitted) {
                                                    if (isCorrect) MaterialTheme.colorScheme.primary
                                                    else MaterialTheme.colorScheme.error
                                                } else {
                                                    MaterialTheme.colorScheme.primary
                                                }
                                            )
                                            .clickable(enabled = !isSubmitted) {
                                                selectedWords.remove(word)
                                            }
                                            .padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        ESYText(
                                            text = word,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimary
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Available Words
                    if (!isSubmitted || !isCorrect) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            exercise.scrambledTokens.forEach { word ->
                                val isSelected = selectedWords.contains(word)
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(
                                            if (isSelected) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                                            else MaterialTheme.colorScheme.secondaryContainer
                                        )
                                        .border(
                                            width = 1.dp,
                                            color = if (isSelected) MaterialTheme.colorScheme.surfaceVariant
                                            else MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .clickable(enabled = !isSubmitted && !isSelected) {
                                            selectedWords.add(word)
                                        }
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                ) {
                                    ESYText(
                                        text = word,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isSelected) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.3f)
                                        else MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = isSubmitted) {
                        Column(modifier = Modifier.padding(top = 20.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                                    contentDescription = null,
                                    tint = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                ESYText(
                                    text = if (isCorrect) "Excellent! That's correct." else "Not quite.",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                )
                            }
                            if (!isCorrect) {
                                Spacer(modifier = Modifier.height(8.dp))
                                ESYText(
                                    text = "Correct sentence: ${exercise.correctSentence}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            if (exercise.explanation.isNotBlank()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (isCorrect) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                        )
                                        .padding(12.dp)
                                ) {
                                    ESYText(
                                        text = exercise.explanation,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        if (isSubmitted) {
                            if (!isCorrect) {
                                ESYSecondaryButton(
                                    onClick = {
                                        selectedWords.clear()
                                        isSubmitted = false
                                    }
                                ) {
                                    ESYText("Try Again")
                                }
                            }
                        } else {
                            if (selectedWords.isNotEmpty()) {
                                ESYSecondaryButton(
                                    onClick = {
                                        selectedWords.clear()
                                    }
                                ) {
                                    ESYText("Clear")
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                ESYPrimaryButton(
                                    onClick = {
                                        isSubmitted = true
                                    }
                                ) {
                                    ESYText("Check")
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}
