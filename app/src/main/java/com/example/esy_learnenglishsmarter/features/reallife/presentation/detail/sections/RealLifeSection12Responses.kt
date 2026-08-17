package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeDetailUiState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeDetailViewModel

@Composable
fun SectionRealLifeResponses(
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
                text = "Real-Life Responses",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        content.realLifeResponseExercises.forEach { item ->
            var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
            val isSubmitted = selectedOptionIndex != null
            val isCorrect = selectedOptionIndex == item.correctOptionIndex

            val primaryContainer = MaterialTheme.colorScheme.primaryContainer
            val primary = MaterialTheme.colorScheme.primary
            val errorContainer = MaterialTheme.colorScheme.errorContainer
            val error = MaterialTheme.colorScheme.error
            val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
            val onPrimaryContainer = MaterialTheme.colorScheme.onPrimaryContainer
            val onSurface = MaterialTheme.colorScheme.onSurface

            ESYCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = ESYTheme.dimensions.spacingMedium),
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Chat,
                                contentDescription = "Dialogue Prompt",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            ESYText(
                                text = item.situationPrompt,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            ESYText(
                                text = "\"${item.partnerStatement}\"",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    item.responseOptions.forEachIndexed { index, option ->
                        val isSelected = selectedOptionIndex == index
                        val optionIsCorrect = index == item.correctOptionIndex

                        val containerColor = when {
                            !isSubmitted && isSelected -> primaryContainer
                            isSubmitted && optionIsCorrect -> primaryContainer
                            isSubmitted && isSelected && !optionIsCorrect -> errorContainer
                            else -> surfaceVariant.copy(alpha = 0.3f)
                        }

                        val borderColor = when {
                            !isSubmitted && isSelected -> primary
                            isSubmitted && optionIsCorrect -> primary
                            isSubmitted && isSelected && !optionIsCorrect -> error
                            else -> surfaceVariant
                        }

                        val textColor = when {
                            !isSubmitted && isSelected -> onPrimaryContainer
                            isSubmitted && optionIsCorrect -> primary
                            isSubmitted && isSelected && !optionIsCorrect -> error
                            else -> onSurface
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(containerColor)
                                .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                                .clickable(enabled = !isSubmitted) {
                                    selectedOptionIndex = index
                                }
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, borderColor, CircleShape)
                                    .background(
                                        if (isSelected || (isSubmitted && optionIsCorrect)) borderColor
                                        else MaterialTheme.colorScheme.surface
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isSelected || (isSubmitted && optionIsCorrect)) {
                                    Icon(
                                        imageVector = if (isSubmitted && isSelected && !optionIsCorrect) Icons.Default.ErrorOutline else Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.surface,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            ESYText(
                                text = option,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = if (isSelected || (isSubmitted && optionIsCorrect)) FontWeight.Bold else FontWeight.Normal,
                                color = textColor
                            )
                        }
                    }

                    AnimatedVisibility(visible = isSubmitted) {
                        Column(modifier = Modifier.padding(top = 12.dp)) {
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
                                    text = item.feedbackExplanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}
