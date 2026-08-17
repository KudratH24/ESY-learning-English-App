package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationAdaptiveModifier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueDifficulty
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationAnimations
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationLocalizationResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationValidationState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.DialogueResponseOptionUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.DialogueTurnUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.RealLifeConversationUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ScenarioDialogueUiModel

/**
 * Section 07 — Conversation Response Studio (Phase 2 Adaptive Mastery Engine).
 * Data-driven, scenario-agnostic interactive dialogue player with progressive hints and adaptive mastery.
 */
@Composable
fun SectionConversationStudio(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onPlayTts: (String) -> Unit
) {
    val uiModel = remember(scenario.id, nativeLanguageCode) {
        RealLifeConversationUiModel.from(scenario, nativeLanguageCode)
    }

    if (!uiModel.hasDialogues) {
        ESYCard(modifier = Modifier.fillMaxWidth()) {
            ESYText(
                text = "No dialogues available for this scenario.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    var state by remember(scenario.id) {
        mutableStateOf(ConversationState())
    }

    val currentDialogue = uiModel.dialogues.getOrNull(state.activeDialogueIndex)
        ?: uiModel.dialogues.first()

    val currentTurn = currentDialogue.turns.getOrNull(state.activeTurnIndex)
        ?: currentDialogue.turns.first()

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Hero Header
        ConversationHeroHeader(
            uiModel = uiModel,
            currentDialogueIndex = state.activeDialogueIndex,
            totalDialogues = uiModel.totalCount,
            difficulty = currentDialogue.difficulty,
            completedCount = state.completedDialogues.size,
            nativeLanguageCode = nativeLanguageCode
        )

        // 2. Adaptive Encouragement Nudge (if active)
        val adaptiveMessage = ConversationLocalizationResolver.resolveAdaptiveNudge(state.adaptiveModifier, nativeLanguageCode)
        if (!adaptiveMessage.isNullOrBlank()) {
            AdaptiveNudgeBanner(
                message = adaptiveMessage,
                modifier = state.adaptiveModifier
            )
        }

        // 3. Dialogue Selector Strip
        DialogueSelectorRow(
            totalDialogues = uiModel.totalCount,
            activeIndex = state.activeDialogueIndex,
            completedDialogues = state.completedDialogues,
            dialogueIds = uiModel.dialogues.map { it.dialogueId },
            onSelectDialogue = { index ->
                state = state.selectDialogue(index)
            }
        )

        if (state.validationState == ConversationValidationState.COMPLETED) {
            // 4. Dialogue Completed Celebration Card
            ConversationCompletedSummaryCard(
                dialogue = currentDialogue,
                state = state,
                totalDialogues = uiModel.totalCount,
                nativeLanguageCode = nativeLanguageCode,
                onPlayTts = onPlayTts,
                onNextDialogue = {
                    val nextIndex = (state.activeDialogueIndex + 1) % uiModel.totalCount
                    state = state.selectDialogue(nextIndex)
                },
                onRestart = {
                    state = state.resetCurrentDialogue()
                }
            )
        } else {
            // 5. Context & Communication Goal Card
            ConversationContextCard(
                dialogue = currentDialogue,
                nativeLanguageCode = nativeLanguageCode
            )

            // 6. Conversation Trail Progress
            ConversationTrailProgress(
                turns = currentDialogue.turns,
                activeTurnIndex = state.activeTurnIndex,
                completedTurnIds = state.completedTurnIds
            )

            // 7. Previous Completed Turns History (Collapsible / Compact)
            if (state.activeTurnIndex > 0) {
                ConversationHistorySection(
                    turns = currentDialogue.turns.take(state.activeTurnIndex),
                    nativeLanguageCode = nativeLanguageCode,
                    onPlayTts = onPlayTts
                )
            }

            // 8. Active Turn Card (Other Person or Learner)
            if (!currentTurn.isLearnerTurn) {
                OtherPersonTurnCard(
                    turn = currentTurn,
                    nativeLanguageCode = nativeLanguageCode,
                    onPlayTts = onPlayTts,
                    onContinue = {
                        state = state.advanceTurn(currentDialogue, uiModel.totalCount)
                    }
                )
            } else {
                LearnerTurnInteractiveSection(
                    turn = currentTurn,
                    state = state,
                    nativeLanguageCode = nativeLanguageCode,
                    onPlayTts = onPlayTts,
                    onRequestHint = {
                        state = state.requestNextHint()
                    },
                    onSelectOption = { option ->
                        state = state.selectOption(option)
                    },
                    onCheckResponse = { option ->
                        state = state.evaluateSelection(currentTurn.turnId, option)
                    },
                    onContinue = {
                        state = state.advanceTurn(currentDialogue, uiModel.totalCount)
                    }
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 1. HERO HEADER
// -----------------------------------------------------------------------------
@Composable
private fun ConversationHeroHeader(
    uiModel: RealLifeConversationUiModel,
    currentDialogueIndex: Int,
    totalDialogues: Int,
    difficulty: DialogueDifficulty,
    completedCount: Int,
    nativeLanguageCode: String
) {
    val progress = (currentDialogueIndex + 1).toFloat() / totalDialogues.coerceAtLeast(1)
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = ConversationAnimations.progressTween,
        label = "HeroProgress"
    )

    val progressText = ConversationLocalizationResolver.resolveDialogueProgress(
        current = currentDialogueIndex + 1,
        total = totalDialogues,
        langCode = nativeLanguageCode
    )
    val remainingCount = (totalDialogues - (currentDialogueIndex + 1)).coerceAtLeast(0)
    val remainingText = ConversationLocalizationResolver.resolveRemainingCount(remainingCount, nativeLanguageCode)

    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        ESYText(
                            text = uiModel.contextualIcon,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Column {
                        ESYText(
                            text = uiModel.stageBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        ESYText(
                            text = uiModel.heroTitleNative,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                ESYBadge(
                    text = "${ConversationVisualConfig.getDifficultyIcon(difficulty)} ${ConversationVisualConfig.getDifficultyLabel(difficulty)}",
                    containerColor = ConversationVisualConfig.getDifficultyContainerColor(difficulty),
                    contentColor = ConversationVisualConfig.getDifficultyColor(difficulty)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ESYText(
                    text = progressText,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                ESYText(
                    text = remainingText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 2. ADAPTIVE NUDGE BANNER
// -----------------------------------------------------------------------------
@Composable
private fun AdaptiveNudgeBanner(
    message: String,
    modifier: ConversationAdaptiveModifier
) {
    val icon = ConversationVisualConfig.getAdaptiveModifierIcon(modifier)
    val color = ConversationVisualConfig.getAdaptiveModifierColor(modifier)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = color.copy(alpha = 0.08f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ESYText(text = icon, style = MaterialTheme.typography.titleSmall)
            ESYText(
                text = message,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = color
            )
        }
    }
}

// -----------------------------------------------------------------------------
// 3. DIALOGUE SELECTOR STRIP
// -----------------------------------------------------------------------------
@Composable
private fun DialogueSelectorRow(
    totalDialogues: Int,
    activeIndex: Int,
    completedDialogues: Set<String>,
    dialogueIds: List<String>,
    onSelectDialogue: (Int) -> Unit
) {
    val scrollState = rememberScrollState()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        for (i in 0 until totalDialogues) {
            val isSelected = i == activeIndex
            val dialogueId = dialogueIds.getOrNull(i) ?: ""
            val isCompleted = completedDialogues.contains(dialogueId)

            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onSelectDialogue(i) }
                    .semantics {
                        contentDescription = "Dialogue ${i + 1} of $totalDialogues, ${if (isCompleted) "completed" else "not completed"}"
                    },
                shape = RoundedCornerShape(12.dp),
                color = when {
                    isSelected -> MaterialTheme.colorScheme.primary
                    isCompleted -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surface
                },
                border = if (isSelected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary
                        )
                    }
                    ESYText(
                        text = "Ex ${(i + 1).toString().padStart(2, '0')}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = when {
                            isSelected -> MaterialTheme.colorScheme.onPrimary
                            isCompleted -> MaterialTheme.colorScheme.onPrimaryContainer
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 4. CONTEXT & COMMUNICATION GOAL CARD
// -----------------------------------------------------------------------------
@Composable
private fun ConversationContextCard(
    dialogue: ScenarioDialogueUiModel,
    nativeLanguageCode: String
) {
    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ESYText(
                    text = "🎭 REAL-LIFE MOMENT",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            ESYText(
                text = dialogue.titleEn,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            if (dialogue.titleNative.isNotBlank() && dialogue.titleNative != dialogue.titleEn) {
                ESYText(
                    text = dialogue.titleNative,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    ESYText(
                        text = "🎯 Goal: ${dialogue.communicationGoalEn}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (dialogue.communicationGoalNative.isNotBlank() && dialogue.communicationGoalNative != dialogue.communicationGoalEn) {
                        ESYText(
                            text = dialogue.communicationGoalNative,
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
// 5. CONVERSATION TRAIL PROGRESS
// -----------------------------------------------------------------------------
@Composable
private fun ConversationTrailProgress(
    turns: List<DialogueTurnUiModel>,
    activeTurnIndex: Int,
    completedTurnIds: Set<String>
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        turns.forEachIndexed { index, turn ->
            val isActive = index == activeTurnIndex
            val isCompleted = completedTurnIds.contains(turn.turnId) || index < activeTurnIndex

            Surface(
                shape = CircleShape,
                color = when {
                    isActive -> MaterialTheme.colorScheme.primary
                    isCompleted -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surfaceVariant
                },
                modifier = Modifier.size(if (isActive) 24.dp else 18.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            modifier = Modifier.size(10.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    } else {
                        ESYText(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isActive) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (index < turns.size - 1) {
                Box(
                    modifier = Modifier
                        .width(20.dp)
                        .height(2.dp)
                        .background(if (index < activeTurnIndex) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 6. CONVERSATION HISTORY SECTION
// -----------------------------------------------------------------------------
@Composable
private fun ConversationHistorySection(
    turns: List<DialogueTurnUiModel>,
    nativeLanguageCode: String,
    onPlayTts: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        turns.forEach { turn ->
            CompactHistoryBubble(turn = turn, nativeLanguageCode = nativeLanguageCode, onPlayTts = onPlayTts)
        }
    }
}

@Composable
private fun CompactHistoryBubble(
    turn: DialogueTurnUiModel,
    nativeLanguageCode: String,
    onPlayTts: (String) -> Unit
) {
    val isLearner = turn.isLearnerTurn
    val alignment = if (isLearner) Alignment.End else Alignment.Start

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(0.88f),
            shape = RoundedCornerShape(12.dp),
            color = if (isLearner) Color(0xFFF0FDF4) else Color(0xFFF8FAFC),
            border = BorderStroke(1.dp, if (isLearner) Color(0xFFBBF7D0) else Color(0xFFE2E8F0))
        ) {
            Row(
                modifier = Modifier.padding(10.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ESYText(
                    text = turn.speaker.avatarEmoji,
                    style = MaterialTheme.typography.titleSmall
                )
                Column(modifier = Modifier.weight(1f)) {
                    ESYText(
                        text = turn.speaker.name,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isLearner) Color(0xFF059669) else Color(0xFF4F46E5)
                    )
                    ESYText(
                        text = turn.messageEn,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Normal
                    )
                }
                IconButton(
                    onClick = { onPlayTts(turn.messageEn) },
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Listen",
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 7. OTHER PERSON TURN CARD
// -----------------------------------------------------------------------------
@Composable
private fun OtherPersonTurnCard(
    turn: DialogueTurnUiModel,
    nativeLanguageCode: String,
    onPlayTts: (String) -> Unit,
    onContinue: () -> Unit
) {
    val headerText = ConversationLocalizationResolver.resolveOtherPersonHeader(turn.speaker.name, nativeLanguageCode)
    val listenLabel = ConversationLocalizationResolver.resolveListenButtonLabel(nativeLanguageCode)
    val continueLabel = ConversationLocalizationResolver.resolveContinueConversationLabel(nativeLanguageCode)

    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFEEF2FF)),
                    contentAlignment = Alignment.Center
                ) {
                    ESYText(text = turn.speaker.avatarEmoji, style = MaterialTheme.typography.titleSmall)
                }
                ESYText(
                    text = headerText,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4F46E5)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, Color(0xFFE2E8F0))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    ESYText(
                        text = turn.messageEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )

                    if (turn.nativePrompt.isNotBlank() && turn.nativePrompt != turn.messageEn) {
                        Spacer(modifier = Modifier.height(4.dp))
                        ESYText(
                            text = turn.nativePrompt,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF64748B)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { onPlayTts(turn.messageEn) },
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    ESYText(text = listenLabel, style = MaterialTheme.typography.labelMedium)
                }

                Button(
                    onClick = onContinue,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    ESYText(text = continueLabel, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 8. LEARNER TURN INTERACTIVE SECTION
// -----------------------------------------------------------------------------
@Composable
private fun LearnerTurnInteractiveSection(
    turn: DialogueTurnUiModel,
    state: ConversationState,
    nativeLanguageCode: String,
    onPlayTts: (String) -> Unit,
    onRequestHint: () -> Unit,
    onSelectOption: (DialogueResponseOptionUiModel) -> Unit,
    onCheckResponse: (DialogueResponseOptionUiModel) -> Unit,
    onContinue: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // A. "YOUR IDEA" Native Prompt Card
        LearnerIdeaCard(turn = turn, nativeLanguageCode = nativeLanguageCode)

        // B. Progressive Hint Box (if hint requested)
        if (state.currentHintLevel > 0) {
            ProgressiveHintDisplayCard(
                turn = turn,
                level = state.currentHintLevel,
                nativeLanguageCode = nativeLanguageCode
            )
        }

        // C. Hint Button
        if (!state.isTurnCompleted && state.currentHintLevel < 4) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                OutlinedButton(
                    onClick = onRequestHint,
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = Color(0xFFD97706)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    ESYText(
                        text = ConversationLocalizationResolver.resolveHintButtonLabel(
                            currentLevel = state.currentHintLevel,
                            maxLevel = 4,
                            langCode = nativeLanguageCode
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFD97706)
                    )
                }
            }
        }

        // D. Selectable Response Options Surface
        ResponseOptionsSurface(
            options = turn.responseOptions,
            selectedOptionId = state.selectedOptionId,
            isFeedbackVisible = state.isFeedbackVisible,
            onSelectOption = { opt ->
                if (!state.isTurnCompleted) {
                    onSelectOption(opt)
                    onCheckResponse(opt)
                }
            }
        )

        // E. Evaluation & Feedback Expansion
        AnimatedVisibility(
            visible = state.isFeedbackVisible && state.selectedOption != null,
            enter = fadeIn(ConversationAnimations.feedbackExpansionSpec) + slideInVertically(),
            exit = fadeOut(ConversationAnimations.feedbackExpansionSpec) + slideOutVertically()
        ) {
            state.selectedOption?.let { selectedOpt ->
                ResponseFeedbackCard(
                    option = selectedOpt,
                    nativeLanguageCode = nativeLanguageCode,
                    onPlayTts = onPlayTts,
                    onContinue = onContinue,
                    isTurnCompleted = state.isTurnCompleted
                )
            }
        }
    }
}

@Composable
private fun ProgressiveHintDisplayCard(
    turn: DialogueTurnUiModel,
    level: Int,
    nativeLanguageCode: String
) {
    val header = ConversationLocalizationResolver.resolveHintLevelHeader(level, nativeLanguageCode)
    val hint = turn.progressiveHint

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFFFFBEB),
        border = BorderStroke(1.dp, Color(0xFFFDE68A))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            ESYText(
                text = header,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFB45309)
            )
            Spacer(modifier = Modifier.height(4.dp))
            val hintContent = when (level) {
                1 -> hint?.getLevel1(nativeLanguageCode) ?: "Think about what you need to achieve in this conversation turn."
                2 -> hint?.getLevel2(nativeLanguageCode) ?: "Identify the communicative function needed (e.g. polite request, apology, or inquiry)."
                3 -> if (!hint?.level3PhraseStarter.isNullOrBlank()) "Starter: \"${hint.level3PhraseStarter}\"" else "Try starting with a polite modal phrase like: \"Could you please...\""
                4 -> if (!hint?.level4ModelResponse.isNullOrBlank()) "Model Response: \"${hint.level4ModelResponse}\"" else "Model Response: \"${turn.responseOptions.find { it.isBestResponse }?.textEn ?: ""}\""
                else -> ""
            }
            ESYText(
                text = hintContent,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF78350F)
            )
        }
    }
}

@Composable
private fun LearnerIdeaCard(
    turn: DialogueTurnUiModel,
    nativeLanguageCode: String
) {
    val isArabic = nativeLanguageCode == "ar"
    val yourIdeaHeader = ConversationLocalizationResolver.resolveYourIdeaHeader(nativeLanguageCode)
    val helperText = ConversationLocalizationResolver.resolveNativeChallengeHelper(nativeLanguageCode)

    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ESYText(
                    text = yourIdeaHeader,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF059669)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            CompositionLocalProvider(
                LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
            ) {
                ESYText(
                    text = turn.nativePrompt,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            ESYText(
                text = helperText,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ResponseOptionsSurface(
    options: List<DialogueResponseOptionUiModel>,
    selectedOptionId: String?,
    isFeedbackVisible: Boolean,
    onSelectOption: (DialogueResponseOptionUiModel) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        options.forEachIndexed { index, option ->
            val isSelected = option.id == selectedOptionId

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onSelectOption(option) }
                    .semantics {
                        contentDescription = ConversationLocalizationResolver.resolveAccessibleResponseOption(
                            index = index + 1,
                            text = option.textEn,
                            isSelected = isSelected
                        )
                    },
                shape = RoundedCornerShape(12.dp),
                color = when {
                    isSelected && isFeedbackVisible -> option.evaluationContainerColor
                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surface
                },
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = when {
                        isSelected && isFeedbackVisible -> option.evaluationColor
                        isSelected -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        ESYText(
                            text = "${(index + 1)}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        ESYText(
                            text = option.textEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    if (isFeedbackVisible && isSelected) {
                        ESYBadge(
                            text = "${option.toneIcon} ${option.toneLabel}",
                            containerColor = option.toneContainerColor,
                            contentColor = option.toneColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ResponseFeedbackCard(
    option: DialogueResponseOptionUiModel,
    nativeLanguageCode: String,
    onPlayTts: (String) -> Unit,
    onContinue: () -> Unit,
    isTurnCompleted: Boolean
) {
    val (feedbackTitle, feedbackSubtitle) = ConversationLocalizationResolver.resolveEvaluationFeedback(
        type = option.evaluationType,
        tone = option.tone,
        langCode = nativeLanguageCode
    )
    val whyHeader = ConversationLocalizationResolver.resolveWhyThisWorksHeader(nativeLanguageCode)
    val repeatLabel = ConversationLocalizationResolver.resolveListenAndRepeatLabel(nativeLanguageCode)
    val repeatPrompt = ConversationLocalizationResolver.resolveRepeatAloudPrompt(nativeLanguageCode)
    val continueLabel = ConversationLocalizationResolver.resolveContinueConversationLabel(nativeLanguageCode)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = option.evaluationContainerColor,
        border = BorderStroke(1.dp, option.evaluationColor.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ESYText(
                        text = option.evaluationIcon,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = option.evaluationColor
                    )
                    ESYText(
                        text = feedbackTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = option.evaluationColor
                    )
                }

                ESYBadge(
                    text = "${option.toneIcon} ${option.toneLabel}",
                    containerColor = Color.White,
                    contentColor = option.toneColor
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            ESYText(
                text = feedbackSubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (option.explanationNative.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                ESYText(
                    text = "$whyHeader: ${option.explanationNative}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Bridges (Pattern / Vocab / Sentence Building)
            if (!option.patternReference.isNullOrBlank() || option.vocabularyReferences.isNotEmpty() || !option.sentenceBuildingReference.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                PatternAndVocabBridgeCard(
                    patternRef = option.patternReference,
                    vocabRefs = option.vocabularyReferences,
                    sentenceBuildingRef = option.sentenceBuildingReference,
                    nativeLanguageCode = nativeLanguageCode
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { onPlayTts(option.textEn) },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = option.evaluationColor)
                ) {
                    Icon(
                        imageVector = Icons.Default.RecordVoiceOver,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    ESYText(text = repeatLabel, style = MaterialTheme.typography.labelMedium)
                }

                if (isTurnCompleted) {
                    Button(
                        onClick = onContinue,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = option.evaluationColor)
                    ) {
                        ESYText(text = continueLabel, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))
            ESYText(
                text = repeatPrompt,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// -----------------------------------------------------------------------------
// 9. BRIDGES TO SECTIONS 03–06
// -----------------------------------------------------------------------------
@Composable
private fun PatternAndVocabBridgeCard(
    patternRef: String?,
    vocabRefs: List<String>,
    sentenceBuildingRef: String? = null,
    nativeLanguageCode: String
) {
    val patternHeader = ConversationLocalizationResolver.resolvePatternBridgeHeader(nativeLanguageCode)
    val vocabHeader = ConversationLocalizationResolver.resolveVocabularyBridgeHeader(nativeLanguageCode)
    val sentenceBuilderHeader = ConversationLocalizationResolver.resolveSentenceBuilderBridgeHeader(nativeLanguageCode)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = Color.White,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            if (!patternRef.isNullOrBlank()) {
                ESYText(
                    text = patternHeader,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                ESYText(
                    text = patternRef,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF0284C7)
                )
            }

            if (!sentenceBuildingRef.isNullOrBlank()) {
                if (!patternRef.isNullOrBlank()) Spacer(modifier = Modifier.height(6.dp))
                ESYText(
                    text = sentenceBuilderHeader,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF7C3AED)
                )
                ESYText(
                    text = sentenceBuildingRef,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF6D28D9)
                )
            }

            if (vocabRefs.isNotEmpty()) {
                if (!patternRef.isNullOrBlank() || !sentenceBuildingRef.isNullOrBlank()) Spacer(modifier = Modifier.height(6.dp))
                ESYText(
                    text = vocabHeader,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
                ESYText(
                    text = vocabRefs.joinToString(", "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 10. DIALOGUE COMPLETED SUMMARY CARD (Phase 2 Enhanced)
// -----------------------------------------------------------------------------
@Composable
private fun ConversationCompletedSummaryCard(
    dialogue: ScenarioDialogueUiModel,
    state: ConversationState,
    totalDialogues: Int,
    nativeLanguageCode: String,
    onPlayTts: (String) -> Unit,
    onNextDialogue: () -> Unit,
    onRestart: () -> Unit
) {
    val completeTitle = ConversationLocalizationResolver.resolveConversationCompleteTitle(nativeLanguageCode)
    val nextDialogueLabel = ConversationLocalizationResolver.resolveNextDialogueLabel(nativeLanguageCode)
    val rankTitle = ConversationLocalizationResolver.resolveMasteryRankTitle(state.masteryRank, nativeLanguageCode)
    val rankIcon = ConversationVisualConfig.getMasteryRankIcon(state.masteryRank)
    val rankColor = ConversationVisualConfig.getMasteryRankColor(state.masteryRank)

    ESYCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFECFDF5)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.EmojiEvents,
                    contentDescription = null,
                    modifier = Modifier.size(36.dp),
                    tint = Color(0xFF059669)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            ESYText(
                text = completeTitle,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF059669)
            )

            ESYText(
                text = dialogue.titleEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Mastery Score Ring / Badge
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = rankColor.copy(alpha = 0.08f),
                border = BorderStroke(1.dp, rankColor.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ESYText(text = rankIcon, style = MaterialTheme.typography.titleLarge)
                    Column {
                        ESYText(
                            text = "Mastery Score: ${state.masteryScore}%",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = rankColor
                        )
                        ESYText(
                            text = rankTitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Stats grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatPill(
                    label = "Natural Choices",
                    value = "${state.naturalResponsesCount}",
                    color = Color(0xFF059669)
                )
                StatPill(
                    label = "First Try",
                    value = "${state.firstAttemptSuccesses}",
                    color = Color(0xFF0284C7)
                )
                StatPill(
                    label = "Hints Used",
                    value = "${state.hintsUsedCount}",
                    color = Color(0xFFD97706)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Listen and Review Section
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.School,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        ESYText(
                            text = "Listen & Review Mastered Response",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    IconButton(
                        onClick = {
                            val bestTurn = dialogue.turns.firstOrNull { it.isLearnerTurn }
                            val bestResponse = bestTurn?.responseOptions?.firstOrNull { it.isBestResponse }?.textEn ?: ""
                            if (bestResponse.isNotBlank()) onPlayTts(bestResponse)
                        },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Replay Best Response",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onRestart,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    ESYText(text = "Practice Again", style = MaterialTheme.typography.labelMedium)
                }

                Button(
                    onClick = onNextDialogue,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    ESYText(text = nextDialogueLabel, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun StatPill(
    label: String,
    value: String,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = color.copy(alpha = 0.1f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ESYText(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = color
            )
            ESYText(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
