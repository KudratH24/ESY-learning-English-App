package com.example.esy_learnenglishsmarter.features.learning.presentation.vocabulary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esy_learnenglishsmarter.core.designsystem.component.bar.ESYTopBar
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYLearnEnglishSmarterTheme
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme

/**
 * UI Model for the Vocabulary Screen.
 */
data class VocabularyUiModel(
    val lessonId: String,
    val lessonTitle: String,
    val currentWordIndex: Int,
    val totalWords: Int,
    val word: String,
    val ipa: String,
    val meaning: String,
    val exampleSentence: String,
    val progress: Float
)

@Composable
fun VocabularyScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: VocabularyViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentWord = uiState.currentWord

    val uiModel = VocabularyUiModel(
        lessonId = uiState.lessonId,
        lessonTitle = uiState.lessonTitle,
        currentWordIndex = uiState.currentWordIndex,
        totalWords = uiState.totalWords,
        word = currentWord?.word ?: "Word",
        ipa = currentWord?.ipa ?: "",
        meaning = currentWord?.meaning ?: "",
        exampleSentence = currentWord?.exampleSentence ?: "",
        progress = uiState.progress
    )

    VocabularyScreen(
        uiModel = uiModel,
        modifier = modifier,
        onBackClick = onBackClick,
        onNextClick = { viewModel.nextWord() },
        onSpeakWordClick = { viewModel.speakWord() },
        onSpeakExampleClick = { viewModel.speakExample() }
    )
}

@Composable
fun VocabularyScreen(
    uiModel: VocabularyUiModel,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    onNextClick: () -> Unit = {},
    onSpeakWordClick: () -> Unit = {},
    onSpeakExampleClick: () -> Unit = {}
) {
    ESYScreen(
        modifier = modifier,
        topBar = {
            ESYTopBar(
                title = "Vocabulary",
                onBackClick = onBackClick
            )
        },
        bottomBar = {
            val haptic = androidx.compose.ui.platform.LocalHapticFeedback.current
            ESYPrimaryButton(
                onClick = {
                    haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                    onNextClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(ESYTheme.dimensions.screenPadding)
            ) {
                ESYText(
                    text = "Next Word",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(ESYTheme.dimensions.screenPadding),
            verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingLarge)
        ) {
            // Progress Section
            Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall)) {
                ESYText(
                    text = "${uiModel.lessonTitle} • Word ${uiModel.currentWordIndex + 1} of ${uiModel.totalWords}",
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

            // Hero Card (Word & IPA)
            ESYCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    ESYText(
                        text = uiModel.word,
                        style = MaterialTheme.typography.headlineLarge.copy(fontSize = 36.sp),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingSmall))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        ESYText(
                            text = "[${uiModel.ipa}]",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        IconButton(onClick = onSpeakWordClick) {
                            Icon(
                                imageVector = Icons.Default.VolumeUp,
                                contentDescription = "Pronounce Word",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }

            // Learning Card (Meaning & Example)
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        ESYText(
                            text = "Meaning",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        ESYText(
                            text = uiModel.meaning,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            ESYText(
                                text = "Example",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            IconButton(onClick = onSpeakExampleClick) {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Pronounce Example",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        ESYText(
                            text = "\"${uiModel.exampleSentence}\"",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VocabularyScreenPreview() {
    ESYLearnEnglishSmarterTheme(darkTheme = true) {
        val mockData = VocabularyUiModel(
            lessonId = "1",
            lessonTitle = "Lesson 1",
            currentWordIndex = 2,
            totalWords = 12,
            word = "Perseverance",
            ipa = "ˌpərsəˈvirəns",
            meaning = "Persistence in doing something despite difficulty or delay in achieving success.",
            exampleSentence = "His perseverance in the face of multiple rejections was truly inspiring.",
            progress = 0.25f
        )
        VocabularyScreen(uiModel = mockData)
    }
}
