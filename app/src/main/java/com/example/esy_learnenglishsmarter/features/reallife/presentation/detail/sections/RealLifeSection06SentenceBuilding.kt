package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ExpandableLearningDetail
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.HorizontalLearningRail
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeDetailUiState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeDetailViewModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.RealLifeSentenceBuildingUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceAdaptiveMetrics
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuilderStatus
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuildingAnimations
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuildingExerciseUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuildingLocalizationResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuildingVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentencePlaygroundState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceValidationResult
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceWordToken
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.ValidationErrorType

/**
 * PRODUCTION-GRADE SENTENCE CONSTRUCTION PLAYGROUND (Section 06 Phase 3)
 *
 * Core Concept: ACTIVE SENTENCE BUILDING & ADAPTIVE MASTERY
 * Learning flow:
 * THINK ➔ BUILD ➔ CHECK ➔ UNDERSTAND ➔ CORRECT ➔ LISTEN ➔ REPEAT ➔ MASTER
 *
 * Supports dynamic exercise scaling (20, 25, 40, 100+ exercises) with 0 hardcoded counts.
 */
@Composable
fun RealLifeSentenceBuildingSection(
    uiModel: RealLifeSentenceBuildingUiModel,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var playgroundState by remember(uiModel.scenarioId) {
        mutableStateOf(SentencePlaygroundState())
    }

    val currentExercise = uiModel.exercises.getOrNull(playgroundState.currentExerciseIndex)
        ?: uiModel.exercises.firstOrNull()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = ESYTheme.dimensions.spacingSmall)
            .animateContentSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. STAGE 06 HERO & DYNAMIC PROGRESS
        SentenceMissionHero(
            uiModel = uiModel,
            currentExerciseIndex = playgroundState.currentExerciseIndex,
            totalExercises = uiModel.totalCount,
            completedCount = playgroundState.completedExercises.size,
            adaptiveModifier = playgroundState.adaptiveMetrics.adaptiveDistractorModifier,
            consecutiveCorrect = playgroundState.adaptiveMetrics.consecutiveCorrect,
            currentExercise = currentExercise
        )

        // 2. EXERCISE SELECTOR STRIP (Scrollable row for 20+ exercises)
        if (uiModel.totalCount > 1) {
            SentenceExerciseSelectorRow(
                exercises = uiModel.exercises,
                currentIndex = playgroundState.currentExerciseIndex,
                completedSet = playgroundState.completedExercises,
                langCode = uiModel.nativeLanguageCode,
                onSelectIndex = { idx ->
                    playgroundState = playgroundState.onSelectExercise(idx, uiModel.totalCount)
                }
            )
        }

        if (currentExercise != null) {
            val exState = playgroundState.getExerciseState(currentExercise)

            // 3. TRANSFORMATION CHALLENGE BANNER (Optional advanced variation)
            if (currentExercise.hasTransformationChallenge) {
                TransformationChallengeBanner(
                    prompt = currentExercise.transformationPrompt ?: currentExercise.promptEn,
                    langCode = uiModel.nativeLanguageCode
                )
            }

            // 4. PATTERN MEMORY BRIDGE (Section 05 -> Section 06 connection)
            if (currentExercise.hasPatternBridge) {
                PatternMemoryBridgeCard(
                    patternFormula = currentExercise.patternFormula ?: "",
                    explanation = currentExercise.patternExplanationEn ?: "",
                    langCode = uiModel.nativeLanguageCode
                )
            }

            // 5. VOCABULARY & EXPRESSION CONNECTORS (Section 03/04 bridges)
            if (currentExercise.hasVocabularyBridge || currentExercise.hasExpressionBridge) {
                VocabAndExpressionBridgeRow(
                    vocabList = currentExercise.vocabularyReferences,
                    exprList = currentExercise.expressionReferences,
                    langCode = uiModel.nativeLanguageCode
                )
            }

            // 6. NATIVE-LANGUAGE CHALLENGE PROMPT CARD (Target English sentence is strictly hidden)
            NativeChallengePromptCard(
                exercise = currentExercise,
                langCode = uiModel.nativeLanguageCode,
                showAnswer = exState.showAnswer
            )

            // 7. SENTENCE CONSTRUCTION WORKSPACE (Rail with + connectors)
            SentenceConstructionSurface(
                selectedTokens = exState.selectedTokens,
                langCode = uiModel.nativeLanguageCode,
                onRemoveToken = { token ->
                    playgroundState = playgroundState.onRemoveWord(currentExercise, token)
                },
                onClear = {
                    playgroundState = playgroundState.onClear(currentExercise)
                },
                onUndo = {
                    playgroundState = playgroundState.onUndo(currentExercise)
                },
                canUndo = exState.undoHistory.isNotEmpty(),
                isLocked = exState.isComplete
            )

            // 8. INTERACTIVE WORD BANK (Tactile building blocks with semantic accents)
            WordBankSurface(
                wordBank = currentExercise.wordBank,
                selectedTokens = exState.selectedTokens,
                langCode = uiModel.nativeLanguageCode,
                isLocked = exState.isComplete,
                onSelectToken = { token ->
                    playgroundState = playgroundState.onSelectWord(currentExercise, token)
                }
            )

            // 9. PROGRESSIVE HINT CARD (Levels 1 to 4)
            if (exState.hintLevel > 0) {
                ProgressiveHintCard(
                    hintLevel = exState.hintLevel,
                    targetSentence = currentExercise.targetSentence,
                    patternFormula = currentExercise.patternFormula,
                    customHintList = currentExercise.hintLevels,
                    langCode = uiModel.nativeLanguageCode
                )
            }

            // 10. ACTION CONTROLS (CHECK SENTENCE & HINT)
            if (!exState.isComplete) {
                SentenceActionControls(
                    isReadyToCheck = exState.isAnswerSelected,
                    isChecking = exState.status == SentenceBuilderStatus.CHECKING,
                    hintLevel = exState.hintLevel,
                    langCode = uiModel.nativeLanguageCode,
                    onCheck = {
                        playgroundState = playgroundState.onCheck(currentExercise, uiModel.nativeLanguageCode)
                    },
                    onHint = {
                        playgroundState = playgroundState.onShowHint(currentExercise)
                    }
                )
            }

            // 11. DIAGNOSTIC ERROR LEARNING CARD (if incorrect)
            if (exState.isIncorrect && exState.validationResult != null) {
                SentenceLearningFeedbackCard(
                    result = exState.validationResult,
                    langCode = uiModel.nativeLanguageCode,
                    onTryAgain = {
                        playgroundState = playgroundState.onClear(currentExercise)
                    },
                    onShowAnswer = {
                        playgroundState = playgroundState.onShowAnswer(currentExercise)
                    }
                )
            }

            // 12. SUCCESS CELEBRATION & LISTEN/REPEAT CARD (if correct)
            if (exState.isComplete) {
                SentenceSuccessCard(
                    exercise = currentExercise,
                    langCode = uiModel.nativeLanguageCode,
                    onPlayTts = onPlayTts,
                    hasNextExercise = playgroundState.currentExerciseIndex < uiModel.totalCount - 1,
                    onNextExercise = {
                        playgroundState = playgroundState.onNextExercise(uiModel.totalCount)
                    }
                )
            }
        }

        // 13. SECTION COMPLETION & MASTERY SUMMARY CARD
        if (playgroundState.isAllCompleted) {
            SentenceBuildingCompletedCard(
                uiModel = uiModel,
                adaptiveMetrics = playgroundState.adaptiveMetrics,
                onPlayTts = onPlayTts
            )
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 1: SENTENCE MISSION HERO & DYNAMIC PROGRESS
// -----------------------------------------------------------------------------
@Composable
private fun SentenceMissionHero(
    uiModel: RealLifeSentenceBuildingUiModel,
    currentExerciseIndex: Int,
    totalExercises: Int,
    completedCount: Int,
    adaptiveModifier: Int,
    consecutiveCorrect: Int,
    currentExercise: SentenceBuildingExerciseUiModel?
) {
    val progressFraction = if (totalExercises > 0) completedCount.toFloat() / totalExercises.toFloat() else 0f
    val animatedProgress by animateFloatAsState(
        targetValue = progressFraction,
        animationSpec = SentenceBuildingAnimations.progressTween,
        label = "heroProgress"
    )

    val remaining = (totalExercises - (currentExerciseIndex + 1)).coerceAtLeast(0)
    val remainingText = SentenceBuildingLocalizationResolver.resolveRemainingCount(remaining, uiModel.nativeLanguageCode)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        ESYText(
                            text = uiModel.contextualIcon,
                            style = ESYTheme.learningTypography.sectionTitle
                        )
                    }

                    Column {
                        ESYBadge(
                            text = SentenceBuildingLocalizationResolver.resolveStageBadge(uiModel.nativeLanguageCode)
                        )
                    }
                }

                // Dynamic progress counter & Difficulty Badge
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (currentExercise != null) {
                        val diffIcon = SentenceBuildingVisualConfig.getDifficultyIcon(currentExercise.difficulty)
                        val diffColor = SentenceBuildingVisualConfig.getDifficultyColor(currentExercise.difficulty)
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SentenceBuildingVisualConfig.getDifficultyContainerColor(currentExercise.difficulty),
                            border = BorderStroke(0.5.dp, diffColor.copy(alpha = 0.3f)),
                            modifier = Modifier.semantics {
                                contentDescription = "Difficulty level: ${currentExercise.difficultyLabel}"
                            }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                ESYText(text = diffIcon, style = ESYTheme.learningTypography.caption)
                                ESYText(
                                    text = currentExercise.difficultyLabel.uppercase(),
                                    style = ESYTheme.learningTypography.label,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = diffColor
                                )
                            }
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    ) {
                        ESYText(
                            text = "Ex ${String.format("%02d", currentExerciseIndex + 1)} / ${String.format("%02d", totalExercises)}",
                            style = ESYTheme.learningTypography.label,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Smooth animated linear progress bar
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ESYText(
                        text = "$completedCount completed • $remainingText",
                        style = ESYTheme.learningTypography.caption,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    ESYText(
                        text = "${(animatedProgress * 100).toInt()}% mastered",
                        style = ESYTheme.learningTypography.caption,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Hero Titles
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                ESYText(
                    text = uiModel.heroTitleEn,
                    style = ESYTheme.learningTypography.sectionTitle,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (uiModel.heroTitleNative.isNotBlank()) {
                    ESYText(
                        text = uiModel.heroTitleNative,
                        style = ESYTheme.learningTypography.explanation,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            ESYText(
                text = if (uiModel.heroSubtitleNative.isNotBlank()) uiModel.heroSubtitleNative else uiModel.heroSubtitleEn,
                style = ESYTheme.learningTypography.explanation,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Adaptive streak toast pill (subtle, non-disruptive feedback)
            if (adaptiveModifier > 0 || consecutiveCorrect >= 3) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFF5F3FF),
                    border = BorderStroke(0.5.dp, Color(0xFF8B5CF6).copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ESYText(
                            text = SentenceBuildingLocalizationResolver.resolveAdaptiveChallengeIncreased(uiModel.nativeLanguageCode),
                            style = ESYTheme.learningTypography.caption,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF6D28D9)
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 2: EXERCISE SELECTOR ROW WITH STATUS BADGES
// -----------------------------------------------------------------------------
@Composable
private fun SentenceExerciseSelectorRow(
    exercises: List<SentenceBuildingExerciseUiModel>,
    currentIndex: Int,
    completedSet: Set<String>,
    langCode: String,
    onSelectIndex: (Int) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(exercises, key = { _, item -> item.exerciseId }) { index, ex ->
            val isSelected = index == currentIndex
            val isCompleted = completedSet.contains(ex.exerciseId)

            val bg = when {
                isSelected -> MaterialTheme.colorScheme.primary
                isCompleted -> MaterialTheme.colorScheme.primaryContainer
                else -> MaterialTheme.colorScheme.surfaceVariant
            }

            val textColor = when {
                isSelected -> MaterialTheme.colorScheme.onPrimary
                isCompleted -> MaterialTheme.colorScheme.onPrimaryContainer
                else -> MaterialTheme.colorScheme.onSurfaceVariant
            }

            val semanticDesc = SentenceBuildingLocalizationResolver.resolveAccessibleExerciseProgress(
                current = index + 1,
                total = exercises.size,
                langCode = langCode
            ) + if (isCompleted) " (completed)" else ""

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(bg)
                    .clickable { onSelectIndex(index) }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .semantics { contentDescription = semanticDesc },
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isCompleted) {
                        ESYText(text = "✓", color = textColor, fontWeight = FontWeight.Bold, style = ESYTheme.learningTypography.label)
                    }
                    ESYText(
                        text = "Ex ${String.format("%02d", index + 1)}",
                        style = ESYTheme.learningTypography.label,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = textColor
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 3: TRANSFORMATION CHALLENGE BANNER
// -----------------------------------------------------------------------------
@Composable
private fun TransformationChallengeBanner(
    prompt: String,
    langCode: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = SentenceBuildingVisualConfig.transformationContainerColor
        ),
        border = BorderStroke(1.dp, SentenceBuildingVisualConfig.transformationColor.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = SentenceBuildingVisualConfig.transformationColor
            ) {
                ESYText(
                    text = SentenceBuildingLocalizationResolver.resolveTransformationBadge(langCode),
                    style = ESYTheme.learningTypography.caption,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            ESYText(
                text = prompt,
                style = ESYTheme.learningTypography.body,
                fontWeight = FontWeight.SemiBold,
                color = SentenceBuildingVisualConfig.transformationColor
            )
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 4: PATTERN MEMORY BRIDGE CARD (Section 05 -> Section 06)
// -----------------------------------------------------------------------------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PatternMemoryBridgeCard(
    patternFormula: String,
    explanation: String,
    langCode: String
) {
    ExpandableLearningDetail(
        title = SentenceBuildingLocalizationResolver.resolvePatternBridgeHeader(langCode),
        icon = Icons.Default.Lightbulb,
        initiallyExpanded = false
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val chunks = if (patternFormula.contains("+")) {
                patternFormula.split("+").map { it.trim() }
            } else {
                listOf(patternFormula)
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                chunks.forEach { chunk ->
                    val isSlot = chunk.startsWith("[") && chunk.endsWith("]")
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isSlot) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surfaceContainerHigh,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSlot) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        )
                    ) {
                        ESYText(
                            text = chunk,
                            style = ESYTheme.learningTypography.body,
                            fontWeight = if (isSlot) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSlot) MaterialTheme.colorScheme.onPrimaryContainer
                            else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            ESYText(
                text = SentenceBuildingLocalizationResolver.resolvePatternBridgePrompt(langCode),
                style = ESYTheme.learningTypography.explanation,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 5: VOCABULARY & EXPRESSION BRIDGE ROW
// -----------------------------------------------------------------------------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun VocabAndExpressionBridgeRow(
    vocabList: List<String>,
    exprList: List<String>,
    langCode: String
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        vocabList.forEach { vocab ->
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f))
            ) {
                ESYText(
                    text = "🏷️ $vocab",
                    style = ESYTheme.learningTypography.caption,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }

        exprList.forEach { expr ->
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f))
            ) {
                ESYText(
                    text = "💬 $expr",
                    style = ESYTheme.learningTypography.caption,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 6: NATIVE CHALLENGE PROMPT CARD (RTL Safe)
// -----------------------------------------------------------------------------
@Composable
private fun NativeChallengePromptCard(
    exercise: SentenceBuildingExerciseUiModel,
    langCode: String,
    showAnswer: Boolean
) {
    val isRtl = langCode.equals("ar", ignoreCase = true)

    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ESYText(
                    text = "🎯 ${SentenceBuildingLocalizationResolver.resolveNativeChallengeHeader(langCode)}",
                    style = ESYTheme.learningTypography.metadata,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = SentenceBuildingVisualConfig.getDifficultyContainerColor(exercise.difficulty)
                ) {
                    ESYText(
                        text = "${SentenceBuildingVisualConfig.getDifficultyIcon(exercise.difficulty)} ${exercise.difficultyLabel}",
                        style = ESYTheme.learningTypography.caption,
                        fontWeight = FontWeight.Bold,
                        color = SentenceBuildingVisualConfig.getDifficultyColor(exercise.difficulty),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            // Big native language prompt with RTL safety
            CompositionLocalProvider(LocalLayoutDirection provides if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr) {
                ESYText(
                    text = exercise.nativePrompt,
                    style = ESYTheme.learningTypography.question,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = if (isRtl) TextAlign.Right else TextAlign.Left,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Helper badge: Think in your language -> Build in English
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                modifier = Modifier.fillMaxWidth()
            ) {
                ESYText(
                    text = "💭 ${SentenceBuildingLocalizationResolver.resolveNativeChallengeHelper(langCode)}",
                    style = ESYTheme.learningTypography.caption,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            // English target sentence is strictly revealed only if explicitly unlocked
            if (showAnswer) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ESYText(text = "💡 Target:", fontWeight = FontWeight.Bold, style = ESYTheme.learningTypography.body)
                        ESYText(
                            text = exercise.targetSentence,
                            style = ESYTheme.learningTypography.body,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 7: SENTENCE CONSTRUCTION SURFACE (Spacious Wrapping Workspace)
// -----------------------------------------------------------------------------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SentenceConstructionSurface(
    selectedTokens: List<SentenceWordToken>,
    langCode: String,
    onRemoveToken: (SentenceWordToken) -> Unit,
    onClear: () -> Unit,
    onUndo: () -> Unit,
    canUndo: Boolean,
    isLocked: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(RealLifeVisualTokens.Dimensions.largeCardCornerRadius),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        border = BorderStroke(
            width = if (selectedTokens.isNotEmpty()) 1.5.dp else 1.dp,
            color = if (selectedTokens.isNotEmpty()) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(RealLifeVisualTokens.Dimensions.cardPaddingStandard),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Workspace Header & Clear/Undo actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val (titleEn, titleNative) = SentenceBuildingLocalizationResolver.resolveWorkspaceTitle(langCode)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ESYText(
                        text = "🛠️ $titleEn",
                        style = ESYTheme.learningTypography.label,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (titleNative.isNotBlank()) {
                        ESYText(
                            text = "($titleNative)",
                            style = ESYTheme.learningTypography.caption,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                if (!isLocked && selectedTokens.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        if (canUndo) {
                            OutlinedButton(
                                onClick = onUndo,
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = ButtonDefaults.TextButtonContentPadding,
                                modifier = Modifier
                                    .height(36.dp)
                                    .semantics { contentDescription = "Undo last word" }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Undo,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                ESYText(
                                    text = SentenceBuildingLocalizationResolver.resolveUndoButtonText(langCode),
                                    style = ESYTheme.learningTypography.caption,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        OutlinedButton(
                            onClick = onClear,
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = ButtonDefaults.TextButtonContentPadding,
                            modifier = Modifier
                                .height(36.dp)
                                .semantics { contentDescription = "Clear all words" }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            ESYText(
                                text = SentenceBuildingLocalizationResolver.resolveClearButtonText(langCode),
                                style = ESYTheme.learningTypography.caption,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // Workspace Assembly Surface: Dedicated large area with natural wrapping, no internal scroll
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.18f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    if (selectedTokens.isEmpty()) {
                        val (emptyEn, emptyNative) = SentenceBuildingLocalizationResolver.resolveEmptyPlaceholder(langCode)
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                repeat(4) {
                                    Box(
                                        modifier = Modifier
                                            .size(width = 44.dp, height = 30.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.12f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        ESYText(
                                            text = "•••",
                                            style = ESYTheme.learningTypography.caption,
                                            color = MaterialTheme.colorScheme.outline
                                        )
                                    }
                                }
                            }

                            ESYText(
                                text = emptyEn,
                                style = ESYTheme.learningTypography.body,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (emptyNative.isNotBlank()) {
                                ESYText(
                                    text = emptyNative,
                                    style = ESYTheme.learningTypography.explanation,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    } else {
                        // Natural Multi-Line FlowRow for Assembled Sentence Pieces
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            selectedTokens.forEachIndexed { index, token ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                                        shadowElevation = 2.dp,
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable(enabled = !isLocked) { onRemoveToken(token) }
                                            .semantics {
                                                contentDescription = SentenceBuildingLocalizationResolver.resolveAccessibleRemoveWord(token.text, langCode)
                                            }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            if (token.emoji != null) {
                                                ESYText(text = token.emoji, style = ESYTheme.learningTypography.caption)
                                            }
                                            ESYText(
                                                text = token.text,
                                                style = ESYTheme.learningTypography.targetEnglish,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                            if (!isLocked) {
                                                ESYText(
                                                    text = "✕",
                                                    style = ESYTheme.learningTypography.caption,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                                                )
                                            }
                                        }
                                    }

                                    if (index < selectedTokens.size - 1) {
                                        ESYText(
                                            text = "+",
                                            style = ESYTheme.learningTypography.sectionTitle,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (selectedTokens.isNotEmpty()) {
                ESYText(
                    text = "${selectedTokens.size} words assembled • Tap any word to return it to the bank",
                    style = ESYTheme.learningTypography.caption,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 8: INTERACTIVE WORD BANK (Sentence Building Blocks)
// -----------------------------------------------------------------------------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBankSurface(
    wordBank: List<SentenceWordToken>,
    selectedTokens: List<SentenceWordToken>,
    langCode: String,
    isLocked: Boolean,
    onSelectToken: (SentenceWordToken) -> Unit
) {
    val selectedIdSet = remember(selectedTokens) { selectedTokens.map { it.id }.toSet() }
    val (bankEn, bankNative) = SentenceBuildingLocalizationResolver.resolveWordBankHeader(langCode)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(RealLifeVisualTokens.Dimensions.largeCardCornerRadius),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.18f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(RealLifeVisualTokens.Dimensions.cardPaddingStandard),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ESYText(
                        text = "📦 $bankEn",
                        style = ESYTheme.learningTypography.label,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (bankNative.isNotBlank()) {
                        ESYText(
                            text = "($bankNative)",
                            style = ESYTheme.learningTypography.caption,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                ESYBadge(
                    text = "TAP TO ADD",
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                    contentColor = MaterialTheme.colorScheme.primary
                )
            }

            // Word Tokens Grid with 100% Opacity Text
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                wordBank.forEach { token ->
                    val isUsed = selectedIdSet.contains(token.id)

                    val containerColor = if (isUsed) {
                        MaterialTheme.colorScheme.surfaceContainerHigh
                    } else {
                        SentenceBuildingVisualConfig.getSemanticContainerColor(token.semanticType)
                    }

                    val borderColor = if (isUsed) {
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                    } else {
                        SentenceBuildingVisualConfig.getSemanticBadgeColor(token.semanticType)
                    }

                    // STRICT 100% TEXT OPACITY RULE
                    val textColor = if (isUsed) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        RealLifeVisualTokens.Colors.highContrastTextPrimary
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = containerColor,
                        border = BorderStroke(if (isUsed) 1.dp else 1.5.dp, borderColor),
                        shadowElevation = if (isUsed) 0.dp else 2.dp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(enabled = !isUsed && !isLocked) { onSelectToken(token) }
                            .semantics {
                                contentDescription = SentenceBuildingLocalizationResolver.resolveAccessibleAddWord(token.text, langCode)
                            }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (isUsed) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Used",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                            } else if (token.emoji != null) {
                                ESYText(text = token.emoji, style = ESYTheme.learningTypography.caption)
                            }

                            ESYText(
                                text = token.text,
                                style = ESYTheme.learningTypography.answerOption,
                                fontWeight = if (isUsed) FontWeight.Medium else FontWeight.Bold,
                                color = textColor
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 9: PROGRESSIVE HINT CARD (Levels 1 to 4)
// -----------------------------------------------------------------------------
@Composable
private fun ProgressiveHintCard(
    hintLevel: Int,
    targetSentence: String,
    patternFormula: String?,
    customHintList: List<String>,
    langCode: String
) {
    val (hintEn, hintNative) = SentenceBuildingLocalizationResolver.resolveProgressiveHint(
        hintLevel = hintLevel,
        targetSentence = targetSentence,
        patternFormula = patternFormula,
        customHintList = customHintList,
        langCode = langCode
    )

    val isRevealed = hintLevel >= 4

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isRevealed) Color(0xFFF5F3FF) else Color(0xFFFFFBEB)
        ),
        border = BorderStroke(1.dp, if (isRevealed) Color(0xFFC4B5FD) else Color(0xFFFDE68A))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Default.Lightbulb,
                contentDescription = null,
                tint = if (isRevealed) Color(0xFF7C3AED) else Color(0xFFD97706),
                modifier = Modifier.size(22.dp)
            )

            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ESYText(
                        text = "💡 Hint Level $hintLevel of 4",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = if (isRevealed) Color(0xFF6D28D9) else Color(0xFF92400E)
                    )

                    if (isRevealed) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFF7C3AED)
                        ) {
                            ESYText(
                                text = SentenceBuildingLocalizationResolver.resolveAnswerRevealedBadge(langCode),
                                style = ESYTheme.learningTypography.caption,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                ESYText(
                    text = hintEn,
                    style = ESYTheme.learningTypography.body,
                    fontWeight = FontWeight.Medium,
                    color = if (isRevealed) Color(0xFF5B21B6) else Color(0xFF78350F)
                )
                if (hintNative.isNotBlank()) {
                    ESYText(
                        text = hintNative,
                        style = ESYTheme.learningTypography.explanation,
                        color = if (isRevealed) Color(0xFF6D28D9) else Color(0xFF92400E)
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 10: ACTION CONTROLS (CHECK & HINT)
// -----------------------------------------------------------------------------
@Composable
private fun SentenceActionControls(
    isReadyToCheck: Boolean,
    isChecking: Boolean,
    hintLevel: Int,
    langCode: String,
    onCheck: () -> Unit,
    onHint: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedButton(
            onClick = onHint,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .height(48.dp)
                .semantics { contentDescription = "Request hint (current level: $hintLevel)" }
        ) {
            Icon(
                imageVector = Icons.Default.Lightbulb,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            ESYText(
                text = SentenceBuildingLocalizationResolver.resolveHintButtonText(langCode) + if (hintLevel > 0) " ($hintLevel/4)" else "",
                style = ESYTheme.learningTypography.label,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Button(
            onClick = onCheck,
            enabled = isReadyToCheck && !isChecking,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .semantics { contentDescription = "Check constructed sentence" },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            val btnText = if (isChecking) {
                SentenceBuildingLocalizationResolver.resolveCheckingText(langCode)
            } else {
                SentenceBuildingLocalizationResolver.resolveCheckButtonText(langCode)
            }
            ESYText(
                text = "✓ $btnText",
                style = ESYTheme.learningTypography.label,
                fontWeight = FontWeight.Bold,
                color = if (isReadyToCheck) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 11: DIAGNOSTIC ERROR LEARNING FEEDBACK CARD
// -----------------------------------------------------------------------------
@Composable
private fun SentenceLearningFeedbackCard(
    result: SentenceValidationResult,
    langCode: String,
    onTryAgain: () -> Unit,
    onShowAnswer: () -> Unit
) {
    val diagnosisTitle = SentenceBuildingLocalizationResolver.resolveErrorDiagnosisTitle(
        errorType = result.errorType.name,
        langCode = langCode
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ESYText(
                    text = diagnosisTitle,
                    style = ESYTheme.learningTypography.sectionTitle,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    ESYText(
                        text = "Your build:",
                        style = ESYTheme.learningTypography.caption,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    ESYText(
                        text = if (result.constructedSentence.isNotBlank()) "\"${result.constructedSentence}\"" else "(No words selected)",
                        style = ESYTheme.learningTypography.body,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            ESYText(
                text = if (result.feedbackMessageNative.isNotBlank()) result.feedbackMessageNative else result.feedbackMessageEn,
                style = ESYTheme.learningTypography.body,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (result.diagnosticExplanationNative.isNotBlank()) {
                ESYText(
                    text = "💡 ${result.diagnosticExplanationNative}",
                    style = ESYTheme.learningTypography.explanation,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onShowAnswer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    ESYText(
                        text = SentenceBuildingLocalizationResolver.resolveShowAnswerText(langCode),
                        style = ESYTheme.learningTypography.label
                    )
                }

                Button(
                    onClick = onTryAgain,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Icon(imageVector = Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    ESYText(
                        text = SentenceBuildingLocalizationResolver.resolveTryAgainText(langCode),
                        style = ESYTheme.learningTypography.label,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onError
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 12: SUCCESS CARD WITH LISTEN & REPEAT BRIDGE
// -----------------------------------------------------------------------------
@Composable
private fun SentenceSuccessCard(
    exercise: SentenceBuildingExerciseUiModel,
    langCode: String,
    onPlayTts: (String) -> Unit,
    hasNextExercise: Boolean,
    onNextExercise: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFECFDF5)
        ),
        border = BorderStroke(1.5.dp, Color(0xFF10B981))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color(0xFF059669),
                    modifier = Modifier.size(24.dp)
                )
                ESYText(
                    text = "✓ PERFECT BUILD!",
                    style = ESYTheme.learningTypography.sectionTitle,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF065F46)
                )
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(1.dp, Color(0xFFA7F3D0))
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    ESYText(
                        text = exercise.targetSentence,
                        style = ESYTheme.learningTypography.targetEnglish,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF065F46)
                    )
                    ESYText(
                        text = exercise.nativePrompt,
                        style = ESYTheme.learningTypography.explanation,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Speaking bridge prompt
            ESYText(
                text = SentenceBuildingLocalizationResolver.resolveRepeatAloudPrompt(langCode),
                style = ESYTheme.learningTypography.body,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF047857)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { onPlayTts(exercise.targetSentence) },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF059669)
                    ),
                    modifier = Modifier.semantics {
                        contentDescription = SentenceBuildingLocalizationResolver.resolveAccessiblePlayPronunciation(langCode)
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    ESYText(
                        text = SentenceBuildingLocalizationResolver.resolveListenRepeatText(langCode),
                        style = ESYTheme.learningTypography.label,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                if (hasNextExercise) {
                    ESYPrimaryButton(onClick = onNextExercise) {
                        ESYText(
                            text = SentenceBuildingLocalizationResolver.resolveNextExerciseText(langCode),
                            fontWeight = FontWeight.Bold,
                            style = ESYTheme.learningTypography.label
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// COMPONENT 13: ADAPTIVE MASTERY SUMMARY & SHOWCASE CARD
// -----------------------------------------------------------------------------
@Composable
private fun SentenceBuildingCompletedCard(
    uiModel: RealLifeSentenceBuildingUiModel,
    adaptiveMetrics: SentenceAdaptiveMetrics,
    onPlayTts: (String) -> Unit
) {
    val (headerEn, headerNative) = SentenceBuildingLocalizationResolver.resolveCompletionHeader(uiModel.nativeLanguageCode)
    val (subEn, subNative) = SentenceBuildingLocalizationResolver.resolveCompletionSubtitle(uiModel.nativeLanguageCode)

    val (rankIcon, rankTitle) = SentenceBuildingVisualConfig.resolveMasteryRankTitle(adaptiveMetrics.masteryScore)
    val rankColor = SentenceBuildingVisualConfig.resolveMasteryRankColor(adaptiveMetrics.masteryScore)

    val (masteredHeaderEn, masteredHeaderNative) = SentenceBuildingLocalizationResolver.resolveMasteredSentencesHeader(uiModel.nativeLanguageCode)

    val animatedScoreSweep by animateFloatAsState(
        targetValue = (adaptiveMetrics.masteryScore.toFloat() / 100f).coerceIn(0f, 1f),
        animationSpec = SentenceBuildingAnimations.masterySweepTween,
        label = "masteryArc"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header & Rank Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    ESYText(
                        text = headerEn,
                        style = ESYTheme.learningTypography.sectionTitle,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (headerNative.isNotBlank()) {
                        ESYText(
                            text = headerNative,
                            style = ESYTheme.learningTypography.explanation,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = rankColor.copy(alpha = 0.15f),
                    border = BorderStroke(1.dp, rankColor.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ESYText(text = rankIcon, style = ESYTheme.learningTypography.caption)
                        ESYText(
                            text = rankTitle,
                            style = ESYTheme.learningTypography.label,
                            fontWeight = FontWeight.Bold,
                            color = rankColor
                        )
                    }
                }
            }

            ESYText(
                text = if (subNative.isNotBlank()) subNative else subEn,
                style = ESYTheme.learningTypography.explanation,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Circular Mastery Score & Stats Layout
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Radial Arc
                    Box(
                        modifier = Modifier.size(68.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.size(68.dp)) {
                            drawCircle(
                                color = Color.LightGray.copy(alpha = 0.3f),
                                style = Stroke(width = 7.dp.toPx(), cap = StrokeCap.Round)
                            )
                            drawArc(
                                color = rankColor,
                                startAngle = -90f,
                                sweepAngle = animatedScoreSweep * 360f,
                                useCenter = false,
                                style = Stroke(width = 7.dp.toPx(), cap = StrokeCap.Round)
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            ESYText(
                                text = "${(animatedScoreSweep * 100).toInt()}%",
                                style = ESYTheme.learningTypography.sectionTitle,
                                fontWeight = FontWeight.ExtraBold,
                                color = rankColor
                            )
                            ESYText(
                                text = "Score",
                                style = ESYTheme.learningTypography.caption,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Stat Metrics Grid
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            ESYText(text = "Sentences Built:", style = ESYTheme.learningTypography.caption, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            ESYText(text = "${uiModel.totalCount} / ${uiModel.totalCount}", style = ESYTheme.learningTypography.caption, fontWeight = FontWeight.Bold)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            ESYText(text = SentenceBuildingLocalizationResolver.resolveMasteryAccuracyLabel(uiModel.nativeLanguageCode) + ":", style = ESYTheme.learningTypography.caption, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            ESYText(text = "${adaptiveMetrics.firstAttemptAccuracyPercentage}%", style = ESYTheme.learningTypography.caption, fontWeight = FontWeight.Bold, color = Color(0xFF059669))
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            ESYText(text = SentenceBuildingLocalizationResolver.resolveHintsUsedLabel(uiModel.nativeLanguageCode) + ":", style = ESYTheme.learningTypography.caption, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            ESYText(text = "${adaptiveMetrics.hintsUsedCount}", style = ESYTheme.learningTypography.caption, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Diagnostic Focus Insight
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ESYText(text = "💡", style = ESYTheme.learningTypography.body)
                    ESYText(
                        text = "Focus: ${SentenceBuildingLocalizationResolver.resolvePrimaryErrorFocus(adaptiveMetrics.primaryErrorTendency, uiModel.nativeLanguageCode)}",
                        style = ESYTheme.learningTypography.body,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Mastered Sentences Showcase
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ESYText(
                        text = "⭐ $masteredHeaderEn (${uiModel.totalCount})",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (masteredHeaderNative.isNotBlank()) {
                        ESYText(
                            text = masteredHeaderNative,
                            style = ESYTheme.learningTypography.caption,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Render mastered sentences with audio buttons
                uiModel.exercises.take(10).forEach { ex ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                ESYText(
                                    text = "✓ ${ex.targetSentence}",
                                    style = ESYTheme.learningTypography.body,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                ESYText(
                                    text = ex.nativePrompt,
                                    style = ESYTheme.learningTypography.explanation,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            IconButton(
                                onClick = { onPlayTts(ex.targetSentence) },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = SentenceBuildingLocalizationResolver.resolveAccessiblePlayPronunciation(uiModel.nativeLanguageCode),
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// STANDARD ENTRY POINTS FOR INTEGRATION
// -----------------------------------------------------------------------------

@Composable
fun SectionSentenceBuilding(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, nativeLanguageCode)
    RealLifeSentenceBuildingSection(
        uiModel = uiModel,
        onPlayTts = onPlayTts
    )
}

@Composable
fun SectionSentenceBuilding(
    content: RealLifeScenarioContent,
    langCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    val dummyDomain = RealLifeScenarioDomain(
        id = "scenario_sentence_building",
        title = content.situationIntro.title,
        subtitle = "Master sentence building",
        category = "Real-Life Practice",
        difficulty = "Intermediate",
        estimatedMinutes = 15,
        iconName = "practice",
        sortOrder = 6,
        content = content
    )
    SectionSentenceBuilding(
        scenario = dummyDomain,
        nativeLanguageCode = langCode,
        onPlayTts = onPlayTts
    )
}

@Composable
fun SectionSentenceBuilding(
    content: RealLifeScenarioContent,
    langCode: String,
    viewModel: RealLifeDetailViewModel,
    uiState: RealLifeDetailUiState
) {
    val scenario = uiState.scenario ?: RealLifeScenarioDomain(
        id = "scenario_sentence_building",
        title = content.situationIntro.title,
        subtitle = "Master sentence building",
        category = "Real-Life Practice",
        difficulty = "Intermediate",
        estimatedMinutes = 15,
        iconName = "practice",
        sortOrder = 6,
        content = content
    )
    SectionSentenceBuilding(
        scenario = scenario,
        nativeLanguageCode = langCode,
        onPlayTts = viewModel::playTts
    )
}
