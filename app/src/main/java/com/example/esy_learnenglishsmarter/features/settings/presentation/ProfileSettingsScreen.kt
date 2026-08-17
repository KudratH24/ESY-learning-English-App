package com.example.esy_learnenglishsmarter.features.settings.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.NightlightRound
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningTypography
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esy_learnenglishsmarter.core.designsystem.component.bar.ESYTopBar
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYSecondaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.DailyGoal
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.NativeLanguage

@Composable
fun ProfileSettingsScreen(
    onBackClick: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ESYScreen(
        modifier = modifier,
        topBar = {
            ESYTopBar(
                title = "Profile & Settings",
                onBackClick = onBackClick
            )
        }
    ) { _ ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(ESYTheme.dimensions.screenPadding),
            verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingLarge)
        ) {
            // User Header & Level Badge Section
            UserHeaderCard(uiState = uiState)

            // Gamification Stats Grid
            GamificationStatsGrid(uiState = uiState)

            // Daily Goal Selector
            DailyGoalCard(
                selectedGoal = uiState.dailyGoal,
                onGoalSelected = viewModel::onDailyGoalSelected
            )

            // Native Language Selector
            NativeLanguageCard(
                selectedCode = uiState.nativeLanguageCode,
                onLanguageSelected = viewModel::onNativeLanguageSelected
            )

            // Learning Font Size Selector & Live Preview
            FontSizeSettingsCard(
                selectedScale = uiState.fontSizeScale,
                onScaleSelected = viewModel::onFontSizeScaleSelected
            )

            // Audio / Speech Settings
            AudioSettingsCard(
                speechRate = uiState.ttsSpeechRate,
                pitch = uiState.ttsPitch,
                onSpeechRateChanged = viewModel::onTtsSpeechRateChanged,
                onPitchChanged = viewModel::onTtsPitchChanged,
                onTestSoundClicked = viewModel::onTestSoundClicked
            )

            // App Information & Theme
            AppInfoAndThemeCard(
                isDarkTheme = uiState.isDarkTheme,
                onDarkThemeToggled = viewModel::onDarkThemeToggled,
                onClearDataClicked = { viewModel.onShowClearDataDialog(true) }
            )

            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingHuge))
        }

        if (uiState.showClearDataDialog) {
            AlertDialog(
                onDismissRequest = { viewModel.onShowClearDataDialog(false) },
                title = {
                    ESYText(
                        text = "Reset All Progress?",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    ESYText(
                        text = "This will clear your streak, XP, and lesson progress. This action cannot be undone.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                confirmButton = {
                    TextButton(onClick = viewModel::onConfirmClearData) {
                        ESYText(
                            text = "Reset Data",
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                dismissButton = {
                    TextButton(onClick = { viewModel.onShowClearDataDialog(false) }) {
                        ESYText(text = "Cancel")
                    }
                }
            )
        }
    }
}

@Composable
private fun UserHeaderCard(uiState: SettingsUiState) {
    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "User Avatar",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(36.dp)
                )
            }
            Spacer(modifier = Modifier.width(ESYTheme.dimensions.spacingMedium))
            Column {
                ESYText(
                    text = uiState.userName,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                ESYBadge(
                    text = uiState.englishLevel.label,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
    }
}

@Composable
private fun GamificationStatsGrid(uiState: SettingsUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
        ESYText(
            text = "Your Statistics",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)
        ) {
            StatMetricCard(
                label = "🔥 Day Streak",
                value = "${uiState.streakCount} Days",
                icon = Icons.Default.Star,
                iconTint = ESYTheme.colors.warning,
                modifier = Modifier.weight(1f)
            )
            StatMetricCard(
                label = "⭐ Total XP",
                value = "${uiState.totalXp} XP",
                icon = Icons.Default.Star,
                iconTint = ESYTheme.colors.info,
                modifier = Modifier.weight(1f)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)
        ) {
            StatMetricCard(
                label = "📚 Completed",
                value = "${uiState.completedLessonsCount} Lessons",
                icon = Icons.Default.Book,
                iconTint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            StatMetricCard(
                label = "⏱️ Daily Target",
                value = "${uiState.dailyGoal.minutes} Mins",
                icon = Icons.Default.Timer,
                iconTint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun StatMetricCard(
    label: String,
    value: String,
    icon: ImageVector,
    iconTint: Color,
    modifier: Modifier = Modifier
) {
    ESYCard(modifier = modifier) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
            ESYText(
                text = value,
                style = MaterialTheme.typography.titleMedium,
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
private fun DailyGoalCard(
    selectedGoal: DailyGoal,
    onGoalSelected: (DailyGoal) -> Unit
) {
    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
            ESYText(
                text = "Daily Target Goal",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            ESYText(
                text = "Choose your daily practice commitment:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DailyGoal.entries.forEach { goal ->
                    val isSelected = goal == selectedGoal
                    FilterChip(
                        selected = isSelected,
                        onClick = { onGoalSelected(goal) },
                        label = {
                            ESYText(
                                text = "${goal.minutes}m",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        leadingIcon = if (isSelected) {
                            { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                        } else null,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun AudioSettingsCard(
    speechRate: Float,
    pitch: Float,
    onSpeechRateChanged: (Float) -> Unit,
    onPitchChanged: (Float) -> Unit,
    onTestSoundClicked: () -> Unit
) {
    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                ESYText(
                    text = "Text-to-Speech Settings",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Speech Rate
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ESYText(text = "Speech Speed", style = MaterialTheme.typography.bodyMedium)
                    ESYText(
                        text = String.format("%.1fx", speechRate),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Slider(
                    value = speechRate,
                    onValueChange = onSpeechRateChanged,
                    valueRange = 0.5f..1.5f,
                    steps = 9
                )
            }

            // Pitch
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ESYText(text = "Speech Pitch", style = MaterialTheme.typography.bodyMedium)
                    ESYText(
                        text = String.format("%.1fx", pitch),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Slider(
                    value = pitch,
                    onValueChange = onPitchChanged,
                    valueRange = 0.5f..1.5f,
                    steps = 9
                )
            }

            ESYSecondaryButton(
                onClick = onTestSoundClicked,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                ESYText(text = "Test Audio Speech", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun AppInfoAndThemeCard(
    isDarkTheme: Boolean,
    onDarkThemeToggled: (Boolean) -> Unit,
    onClearDataClicked: () -> Unit
) {
    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
            ESYText(
                text = "Preferences & App Info",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Dark Theme Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.NightlightRound,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    ESYText(text = "Dark Mode", style = MaterialTheme.typography.bodyLarge)
                }
                Switch(
                    checked = isDarkTheme,
                    onCheckedChange = onDarkThemeToggled
                )
            }

            // App Version
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ESYText(
                    text = "App Version",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                ESYText(
                    text = "v1.0.0",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            // Reset Data Button
            ESYSecondaryButton(
                onClick = onClearDataClicked,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Rounded.Delete,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                ESYText(
                    text = "Reset All Progress",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
private fun NativeLanguageCard(
    selectedCode: String,
    onLanguageSelected: (String) -> Unit
) {
    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
            ESYText(
                text = "Native Support Language",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            ESYText(
                text = "Secondary language for English grammar & sentence explanations:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                NativeLanguage.entries.forEach { lang ->
                    val isSelected = lang.code == selectedCode
                    FilterChip(
                        selected = isSelected,
                        onClick = { onLanguageSelected(lang.code) },
                        label = {
                            ESYText(
                                text = "${lang.flagEmoji} ${lang.nativeName} (${lang.englishName})",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun FontSizeSettingsCard(
    selectedScale: LearningFontSizeScale,
    onScaleSelected: (LearningFontSizeScale) -> Unit
) {
    val previewTypography = LearningTypography(scale = selectedScale)

    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    ESYText(
                        text = "Learning Font Size",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    ESYText(
                        text = "Adjust text size for educational lessons & sentences",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                ESYBadge(
                    text = selectedScale.multiplierLabel,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            }

            // Radio option rows
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                LearningFontSizeScale.entries.forEach { scale ->
                    val isSelected = scale == selectedScale
                    val itemBg = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerLow
                    }
                    val itemBorder = if (isSelected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = itemBg,
                        border = BorderStroke(1.dp, itemBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onScaleSelected(scale) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { onScaleSelected(scale) },
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = MaterialTheme.colorScheme.primary
                                    )
                                )
                                ESYText(
                                    text = scale.displayName,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                )
                            }

                            ESYText(
                                text = scale.multiplierLabel,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Dynamic Live Preview Box
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ESYText(
                            text = "👀 LIVE LEARNING PREVIEW",
                            style = previewTypography.metadata,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        ESYBadge(
                            text = "Target English",
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                            contentColor = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Target Sentence
                    ESYText(
                        text = "“Could I get the check, please?”",
                        style = previewTypography.targetEnglish,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    // Secondary explanation
                    ESYText(
                        text = "Standard polite request when dining out. Words scale cleanly without clipping or layout distortion.",
                        style = previewTypography.explanation,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

