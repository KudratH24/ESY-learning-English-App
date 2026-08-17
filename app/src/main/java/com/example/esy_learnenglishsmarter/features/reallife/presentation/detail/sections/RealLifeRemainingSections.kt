package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.MasteryQuestionType
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeDetailUiState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeDetailViewModel

// (Section 02 Goal Engine is implemented in RealLifeSection02Goal.kt)

// (Section 03 Vocabulary Engine is implemented in RealLifeSection03Vocabulary.kt)

// (Section 04 Expressions Studio is implemented in RealLifeSection04Expressions.kt)

// (Section 05 Sentence Pattern Lab is implemented in RealLifeSection05Patterns.kt)

// Section 06 is implemented in RealLifeSection06SentenceBuilding.kt
// Section 07 Conversation Studio is implemented in RealLifeSection07Conversation.kt

// -----------------------------------------------------------------------------
// SECTION 7: MINI DIALOGUES
// -----------------------------------------------------------------------------
@Composable
fun SectionMiniDialogues(
    content: RealLifeScenarioContent,
    langCode: String,
    onPlayTts: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        content.miniDialogues.forEach { dialogue ->
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                ESYText(
                    text = dialogue.contextTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(12.dp))

                dialogue.lines.forEach { line ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            ESYText(
                                text = "${line.speaker}: ${line.textEn}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (line.isUserRole) FontWeight.Bold else FontWeight.Normal
                            )
                            ESYText(
                                text = line.getTranslation(langCode),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onPlayTts(line.textEn) }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Play Line",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// SECTION 8: LISTENING & SPEAKING
// -----------------------------------------------------------------------------
@Composable
fun SectionListeningSpeaking(
    content: RealLifeScenarioContent,
    langCode: String,
    onPlayTts: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        content.listeningSpeakingExercises.forEach { exercise ->
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                ESYText(
                    text = exercise.instruction,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        ESYText(
                            text = exercise.targetPhraseEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (exercise.phoneticHint.isNotBlank()) {
                            ESYText(
                                text = exercise.phoneticHint,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    IconButton(onClick = { onPlayTts(exercise.targetPhraseEn) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Listen",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// SECTION 13: MISTAKE CORRECTIONS
// -----------------------------------------------------------------------------
@Composable
fun SectionMistakeCorrections(content: RealLifeScenarioContent) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        content.mistakeCorrections.forEach { mistake ->
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        ESYText(
                            text = "❌ ${mistake.incorrectPhrase}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.SemiBold
                        )
                        ESYText(
                            text = "✅ ${mistake.naturalPhrase}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        ESYText(
                            text = mistake.explanation,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// SECTION 14: REVIEW SUMMARY
// -----------------------------------------------------------------------------
@Composable
fun SectionReviewSummary(content: RealLifeScenarioContent) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ESYCard(modifier = Modifier.fillMaxWidth()) {
            ESYText(
                text = "Key Takeaways 💡",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            content.reviewSummary.keyTakeaways.forEach { takeaway ->
                ESYText(text = "• $takeaway", style = MaterialTheme.typography.bodyMedium)
            }
        }

        if (content.reviewSummary.essentialVocabularyRecap.isNotEmpty()) {
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                ESYText(
                    text = "Vocabulary Recap 📚",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                content.reviewSummary.essentialVocabularyRecap.forEach { vocab ->
                    ESYText(text = "• $vocab", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// SECTION 15: FINAL MASTERY TEST
// -----------------------------------------------------------------------------
@Composable
fun SectionFinalMasteryTest(
    content: RealLifeScenarioContent,
    langCode: String,
    viewModel: RealLifeDetailViewModel,
    uiState: RealLifeDetailUiState
) {
    val test = content.finalMasteryTest
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ESYCard(modifier = Modifier.fillMaxWidth()) {
            ESYText(
                text = test.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            ESYText(
                text = test.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            ESYText(
                text = "Pass Score: ${test.passScorePercentage}%",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        test.questions.forEachIndexed { index, question ->
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                ESYText(
                    text = "Question ${index + 1}: ${question.prompt.ifEmpty { question.situationContext }}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                if (question.options.isNotEmpty()) {
                    question.options.forEachIndexed { optIndex, option ->
                        val isSelected = uiState.masteryTestAnswers[question.id] == optIndex.toString()
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.updateMasteryAnswer(question.id, optIndex.toString())
                                }
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { viewModel.updateMasteryAnswer(question.id, optIndex.toString()) }
                            )
                            ESYText(text = option, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }

        ESYPrimaryButton(
            onClick = { viewModel.submitFinalMasteryTest() },
            modifier = Modifier.fillMaxWidth()
        ) {
            ESYText("Submit Mastery Test 🚀")
        }
    }
}
