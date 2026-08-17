package com.example.esy_learnenglishsmarter.features.onboarding.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.DailyGoal

@Composable
fun DailyGoalScreen(
    selectedGoal: DailyGoal?,
    onGoalSelected: (DailyGoal) -> Unit,
    onContinue: () -> Unit
) {
    ESYScreen {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(ESYTheme.dimensions.screenPadding)
        ) {
            ESYText(
                text = "Set your daily goal",
                style = MaterialTheme.typography.headlineLarge
            )
            ESYText(
                text = "How much time do you want to spend learning each day?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
            
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)
            ) {
                items(DailyGoal.entries) { goal ->
                    ESYCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onGoalSelected(goal) }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(
                                    selected = goal == selectedGoal,
                                    onClick = { onGoalSelected(goal) }
                                )
                                ESYText(
                                    text = goal.title,
                                    modifier = Modifier.padding(start = ESYTheme.dimensions.spacingSmall)
                                )
                            }
                            ESYText(
                                text = "${goal.minutes} min / day",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
            ESYPrimaryButton(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedGoal != null
            ) {
                ESYText(text = "Continue")
            }
        }
    }
}
