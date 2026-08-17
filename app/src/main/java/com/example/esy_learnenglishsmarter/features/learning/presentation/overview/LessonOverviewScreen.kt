package com.example.esy_learnenglishsmarter.features.learning.presentation.overview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esy_learnenglishsmarter.core.designsystem.component.bar.ESYTopBar
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYLearnEnglishSmarterTheme
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.learning.domain.model.DifficultyLevel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun LessonOverviewScreen(
    onBackClick: () -> Unit,
    onNavigateToVocabulary: (String) -> Unit,
    viewModel: LessonOverviewViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is LessonOverviewEffect.NavigateToVocabulary -> {
                    onNavigateToVocabulary(effect.lessonId)
                }
            }
        }
    }

    when (val state = uiState) {
        is LessonOverviewUiState.Loading -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator()
            }
        }
        is LessonOverviewUiState.Success -> {
            LessonOverviewContent(
                lesson = state.lesson,
                onBackClick = onBackClick,
                onStartLearning = viewModel::onStartLearning,
                modifier = modifier
            )
        }
        is LessonOverviewUiState.Error -> {
            // Handle error state
        }
    }
}

@Composable
fun LessonOverviewContent(
    lesson: LessonOverviewDetails,
    onBackClick: () -> Unit,
    onStartLearning: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            ESYTopBar(
                title = "Lesson Overview",
                onBackClick = onBackClick
            )
        },
        bottomBar = {
            ESYPrimaryButton(
                onClick = onStartLearning,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(ESYTheme.dimensions.screenPadding)
            ) {
                ESYText(
                    text = "Start Learning",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(ESYTheme.dimensions.screenPadding)
        ) {
            // Header Section
            ESYText(
                text = lesson.courseName.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            ESYText(
                text = lesson.unitName,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingSmall))
            ESYText(
                text = lesson.title,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingMedium))

            // Metadata Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)
            ) {
                ESYBadge(
                    text = lesson.difficulty.name,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
                
                MetadataItem(
                    icon = Icons.Default.Timer,
                    text = "${lesson.durationMinutes} min"
                )
                
                MetadataItem(
                    icon = Icons.Default.WorkspacePremium,
                    text = "${lesson.xpReward} XP"
                )
            }

            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))

            // What You'll Learn Section
            ESYText(
                text = "What You'll Learn",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingMedium))
            
            lesson.learningObjectives.forEach { objective ->
                Row(
                    modifier = Modifier.padding(vertical = ESYTheme.dimensions.spacingExtraSmall),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(ESYTheme.dimensions.spacingSmall))
                    ESYText(text = objective)
                }
            }

            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))

            // Lesson Breakdown
            ESYCard(modifier = Modifier.fillMaxWidth()) {
                ESYText(
                    text = "Lesson Content",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingMedium))
                
                ContentCountItem(icon = Icons.Default.Book, label = "Vocabulary", count = lesson.vocabularyCount)
                ContentCountItem(icon = Icons.Default.School, label = "Grammar Topics", count = lesson.grammarCount)
                ContentCountItem(icon = Icons.Default.Chat, label = "Dialogues", count = lesson.dialogueCount)
                ContentCountItem(icon = Icons.Default.Extension, label = "Practice Exercises", count = lesson.practiceCount)
                ContentCountItem(icon = Icons.Default.WorkspacePremium, label = "Quizzes", count = lesson.quizCount)
            }
            
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
        }
    }
}

@Composable
private fun MetadataItem(
    icon: ImageVector,
    text: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.width(4.dp))
        ESYText(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ContentCountItem(
    icon: ImageVector,
    label: String,
    count: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = ESYTheme.dimensions.spacingSmall),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(ESYTheme.dimensions.spacingMedium))
            ESYText(text = label)
        }
        ESYText(
            text = count.toString(),
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LessonOverviewScreenPreview() {
    ESYLearnEnglishSmarterTheme(darkTheme = true) {
        val mockLesson = LessonOverviewDetails(
            id = "1",
            title = "Introduction to Business English",
            courseName = "Business English Pro",
            unitName = "Unit 1: First Impressions",
            difficulty = DifficultyLevel.INTERMEDIATE,
            durationMinutes = 15,
            xpReward = 150,
            vocabularyCount = 12,
            grammarCount = 2,
            dialogueCount = 1,
            practiceCount = 5,
            quizCount = 1,
            learningObjectives = listOf(
                "Learn professional greeting etiquette",
                "Master common business vocabulary",
                "Understand the use of present perfect in meetings",
                "Practice formal self-introductions"
            )
        )
        LessonOverviewContent(
            lesson = mockLesson,
            onBackClick = {},
            onStartLearning = {}
        )
    }
}
