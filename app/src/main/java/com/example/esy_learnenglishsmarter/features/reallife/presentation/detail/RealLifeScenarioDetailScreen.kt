package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYSecondaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections.*

private val SECTION_NAMES = listOf(
    "1. Intro",
    "2. Goals",
    "3. Vocab",
    "4. Expressions",
    "5. Patterns",
    "6. Sentence Build",
    "7. Dialogues",
    "8. Listen/Speak",
    "9. MCQs",
    "10. Fill Blank",
    "11. Arrange",
    "12. Response",
    "13. Mistakes",
    "14. Review",
    "15. Mastery Test"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RealLifeScenarioDetailScreen(
    onBackClick: () -> Unit,
    viewModel: RealLifeDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val scenario = uiState.scenario

    ESYScreen(
        topBar = {
            TopAppBar(
                title = {
                    ESYText(
                        text = scenario?.title ?: "Real-Life English",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        if (uiState.isLoading || scenario == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            val content = scenario.content
            val langCode = uiState.nativeLanguageCode

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(SECTION_NAMES) { index, title ->
                        val isSelected = uiState.currentSectionIndex == index
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surfaceVariant
                                )
                                .clickable { viewModel.selectSection(index) }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            ESYText(
                                text = title,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = ESYTheme.dimensions.screenPadding)
                ) {
                    item {
                        Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingMedium))
                    }

                    when (uiState.currentSectionIndex) {
                        0 -> item {
                            SectionSituationIntro(
                                scenario = scenario,
                                nativeLanguageCode = langCode,
                                onStartClick = viewModel::goToNextSection
                            )
                        }
                        1 -> item {
                            SectionGoal(
                                scenario = scenario,
                                nativeLanguageCode = langCode,
                                onPlayTts = viewModel::playTts
                            )
                        }
                        2 -> item {
                            SectionVocabulary(
                                scenario = scenario,
                                nativeLanguageCode = langCode,
                                onPlayTts = viewModel::playTts
                            )
                        }
                        3 -> item {
                            SectionExpressions(
                                scenario = scenario,
                                nativeLanguageCode = langCode,
                                onPlayTts = viewModel::playTts
                            )
                        }
                        4 -> item {
                            SectionPatterns(
                                scenario = scenario,
                                nativeLanguageCode = langCode,
                                onPlayTts = viewModel::playTts
                            )
                        }
                        5 -> item {
                            SectionSentenceBuilding(
                                scenario = scenario,
                                nativeLanguageCode = langCode,
                                onPlayTts = viewModel::playTts
                            )
                        }
                        6 -> item {
                            SectionConversationStudio(
                                scenario = scenario,
                                nativeLanguageCode = langCode,
                                onPlayTts = viewModel::playTts
                            )
                        }
                        7 -> item { SectionListeningSpeaking(content = content, langCode = langCode, onPlayTts = viewModel::playTts) }
                        8 -> item { SectionMcqs(content = content, viewModel = viewModel, uiState = uiState) }
                        9 -> item { SectionFillInBlanks(content = content, viewModel = viewModel, uiState = uiState) }
                        10 -> item { SectionArrangeSentences(content = content, viewModel = viewModel, uiState = uiState) }
                        11 -> item { SectionRealLifeResponses(content = content, viewModel = viewModel, uiState = uiState) }
                        12 -> item { SectionMistakeCorrections(content = content) }
                        13 -> item { SectionReviewSummary(content = content) }
                        14 -> item { SectionFinalMasteryTest(content = content, langCode = langCode, viewModel = viewModel, uiState = uiState) }
                    }

                    item {
                        Spacer(modifier = Modifier.height(24.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            if (uiState.currentSectionIndex > 0) {
                                ESYSecondaryButton(
                                    onClick = viewModel::goToPreviousSection
                                ) {
                                    ESYText("Previous")
                                }
                            } else {
                                Spacer(modifier = Modifier.width(1.dp))
                            }

                            if (uiState.currentSectionIndex < 14) {
                                ESYPrimaryButton(
                                    onClick = viewModel::goToNextSection
                                ) {
                                    ESYText("Next Section ➡️")
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(60.dp))
                    }
                }
            }
        }

        if (uiState.isCompletedModalOpen) {
            CompletionDialog(
                rewardXp = uiState.rewardXpEarned,
                onDismiss = {
                    viewModel.dismissCompletionModal()
                    onBackClick()
                }
            )
        }

        if (uiState.isTestFailureModalOpen) {
            TestFailureDialog(
                scorePercentage = uiState.masteryTestScorePercentage,
                passScorePercentage = scenario?.content?.finalMasteryTest?.passScorePercentage ?: 80,
                onRetry = { viewModel.retryMasteryTest() },
                onDismiss = { viewModel.dismissFailureModal() }
            )
        }
    }
}

// -----------------------------------------------------------------------------
// COMPLETION DIALOG MODAL
// -----------------------------------------------------------------------------
@Composable
private fun CompletionDialog(
    rewardXp: Int,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .clip(RoundedCornerShape(24.dp)),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.EmojiEvents,
                    contentDescription = "Reward",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(64.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                ESYText(
                    text = "PASSED 🎉",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(4.dp))

                ESYText(
                    text = "Congratulations! You scored ≥ 80% on the Final Mastery Test! You earned +$rewardXp XP and unlocked the next scenario!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(20.dp))

                ESYPrimaryButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ESYText("Continue Learning 🚀")
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// TEST FAILURE DIALOG MODAL
// -----------------------------------------------------------------------------
@Composable
private fun TestFailureDialog(
    scorePercentage: Int,
    passScorePercentage: Int,
    onRetry: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            ESYText(
                text = "Not Passed Yet ❌",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.error
            )
        },
        text = {
            Column {
                ESYText(
                    text = "Your Score: $scorePercentage%",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.error
                )
                ESYText(
                    text = "Minimum Required: $passScorePercentage%",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                ESYText(
                    text = "Review the lesson sections (Vocabulary, Expressions, Sentence Patterns, and Dialogues) and try again to unlock the next scenario and claim your +50 XP reward!",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        },
        confirmButton = {
            Button(onClick = onRetry) {
                Text("Review & Retry 🔄")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}
