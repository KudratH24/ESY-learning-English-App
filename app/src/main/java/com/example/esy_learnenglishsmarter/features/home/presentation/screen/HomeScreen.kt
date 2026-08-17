package com.example.esy_learnenglishsmarter.features.home.presentation.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocalPostOffice
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.home.presentation.component.ContinueLearningCard
import com.example.esy_learnenglishsmarter.features.home.presentation.component.DailyGoalHeroCard
import com.example.esy_learnenglishsmarter.features.home.presentation.component.HomeHeader
import com.example.esy_learnenglishsmarter.features.home.presentation.component.QuickPracticeSection
import com.example.esy_learnenglishsmarter.features.home.presentation.component.RecommendedVideosSection
import com.example.esy_learnenglishsmarter.features.home.presentation.model.PracticeType
import com.example.esy_learnenglishsmarter.features.home.presentation.viewmodel.HomeViewModel
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain

@Composable
fun HomeScreen(
    onNavigateToLessonOverview: (String) -> Unit,
    onNavigateToPractice: (PracticeType) -> Unit,
    onNavigateToRecommendedVideoPlayer: (String) -> Unit,
    onProfileClick: () -> Unit = {},
    onNavigateToStepPath: () -> Unit = {},
    onNavigateToRealLifeList: () -> Unit = {},
    onNavigateToRealLifeDetail: (String) -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ESYScreen { _ ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF070B14))
        ) {
            item {
                HomeHeader(
                    userName = uiState.userName.ifBlank { "Learner" },
                    streakCount = uiState.userProgress?.streakCount ?: 1,
                    xpCount = uiState.userProgress?.totalXp ?: 50,
                    onProfileClick = onProfileClick,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
                val activeLesson = uiState.lessons.firstOrNull()
                DailyGoalHeroCard(
                    onContinueClick = { onNavigateToLessonOverview(activeLesson?.id ?: "lesson_1") },
                    modifier = Modifier.padding(horizontal = ESYTheme.dimensions.screenPadding)
                )
            }

            item {
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
                StepPathHeroCard(
                    onCardClick = onNavigateToStepPath,
                    modifier = Modifier.padding(horizontal = ESYTheme.dimensions.screenPadding)
                )
            }

            item {
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
                RealLifeEnglishHomeSection(
                    scenarios = uiState.realLifeScenarios,
                    onSeeAllClick = onNavigateToRealLifeList,
                    onScenarioClick = onNavigateToRealLifeDetail
                )
            }

            item {
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
                val activeLesson = uiState.lessons.firstOrNull()
                ContinueLearningCard(
                    courseTitle = activeLesson?.title ?: "Everyday English",
                    currentLesson = activeLesson?.description ?: "Lesson 1: Greetings & Introductions",
                    onCardClick = { onNavigateToLessonOverview(activeLesson?.id ?: "lesson_1") },
                    modifier = Modifier.padding(horizontal = ESYTheme.dimensions.screenPadding)
                )
            }

            item {
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
                QuickPracticeSection(
                    onPracticeClick = { practiceId ->
                        val practiceType = try {
                            PracticeType.valueOf(practiceId)
                        } catch (e: Exception) {
                            PracticeType.Vocabulary
                        }
                        onNavigateToPractice(practiceType)
                    },
                    modifier = Modifier.padding(horizontal = ESYTheme.dimensions.screenPadding)
                )
            }

            item {
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingLarge))
                RecommendedVideosSection(
                    videos = uiState.recommendedVideos,
                    onSeeAllClick = { /* TODO Phase 2 */ },
                    onStartWatching = { videoId ->
                        onNavigateToRecommendedVideoPlayer(videoId)
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingHuge))
            }
        }
    }
}

@Composable
private fun RealLifeEnglishHomeSection(
    scenarios: List<RealLifeScenarioDomain>,
    onSeeAllClick: () -> Unit,
    onScenarioClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = ESYTheme.dimensions.screenPadding),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                ESYText(
                    text = "Real-Life English",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                ESYText(
                    text = "Speak confidently in everyday situations.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onSeeAllClick) {
                ESYText(
                    text = "See all →",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingSmall))

        LazyRow(
            contentPadding = PaddingValues(horizontal = ESYTheme.dimensions.screenPadding),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(
                items = scenarios,
                key = { it.id }
            ) { scenario ->
                CinematicRealLifeScenarioCard(
                    scenario = scenario,
                    onClick = { onScenarioClick(scenario.id) }
                )
            }
        }
    }
}

@Composable
fun CinematicRealLifeScenarioCard(
    scenario: RealLifeScenarioDomain,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val imageResId = remember(scenario.imageResName) {
        if (!scenario.imageResName.isNullOrBlank()) {
            context.resources.getIdentifier(scenario.imageResName, "drawable", context.packageName)
        } else 0
    }

    val iconVector = when {
        scenario.id.contains("airport", ignoreCase = true) || scenario.id.contains("immigration", ignoreCase = true) || scenario.iconName.contains("flight", ignoreCase = true) -> Icons.Default.Flight
        scenario.id.contains("hotel", ignoreCase = true) || scenario.iconName.contains("hotel", ignoreCase = true) -> Icons.Default.Hotel
        scenario.id.contains("shopping", ignoreCase = true) || scenario.iconName.contains("shop", ignoreCase = true) -> Icons.Default.ShoppingBag
        scenario.id.contains("doctor", ignoreCase = true) || scenario.iconName.contains("medical", ignoreCase = true) -> Icons.Default.MedicalServices
        scenario.id.contains("bank", ignoreCase = true) || scenario.iconName.contains("account", ignoreCase = true) -> Icons.Default.AccountBalance
        scenario.id.contains("transport", ignoreCase = true) || scenario.id.contains("train", ignoreCase = true) || scenario.iconName.contains("bus", ignoreCase = true) || scenario.iconName.contains("train", ignoreCase = true) -> Icons.Default.DirectionsBus
        scenario.id.contains("post", ignoreCase = true) || scenario.iconName.contains("mail", ignoreCase = true) -> Icons.Default.LocalPostOffice
        scenario.id.contains("work", ignoreCase = true) || scenario.iconName.contains("work", ignoreCase = true) -> Icons.Default.Work
        else -> Icons.Default.Restaurant
    }

    Card(
        modifier = modifier
            .width(330.dp)
            .height(215.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f)),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF121622)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // 1. Full-Card Realistic Photograph
            if (imageResId != 0) {
                Image(
                    painter = painterResource(id = imageResId),
                    contentDescription = scenario.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color(0xFF1E2640), Color(0xFF0F121C))
                            )
                        )
                )
            }

            // 2. Cinematic Layered Dark Overlays
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.75f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.65f),
                                Color.Black.copy(alpha = 0.95f),
                                Color.Black
                            )
                        )
                    )
            )

            // 3. Card Content Layout
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // TOP METADATA ROW
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Difficulty Pill
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFF161C2E).copy(alpha = 0.82f))
                                .border(0.8.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            ESYText(
                                text = "📊 ${scenario.difficulty}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium,
                                color = Color.White
                            )
                        }

                        // Duration Pill
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFF161C2E).copy(alpha = 0.82f))
                                .border(0.8.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            ESYText(
                                text = "⏱ ${scenario.estimatedMinutes} min",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium,
                                color = Color.White
                            )
                        }
                    }

                    // Status Pill (Single Line Locked / Passed)
                    if (!scenario.isUnlocked) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFFD32F2F).copy(alpha = 0.85f))
                                .border(0.8.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Locked",
                                    tint = Color.White,
                                    modifier = Modifier.size(10.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                ESYText(
                                    text = "LOCKED",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    } else if (scenario.isCompleted) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFF2E7D32).copy(alpha = 0.9f))
                                .border(0.8.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Passed",
                                    tint = Color.White,
                                    modifier = Modifier.size(10.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                ESYText(
                                    text = "PASSED",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }
                }

                // BOTTOM MAIN CONTENT AREA
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Glass Icon Container
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFF1E2640).copy(alpha = 0.85f))
                                .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = iconVector,
                                contentDescription = scenario.title,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        // Title
                        ESYText(
                            text = scenario.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Description
                    ESYText(
                        text = scenario.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f),
                        maxLines = 1
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Outlined Glass CTA Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White.copy(alpha = 0.08f))
                            .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(16.dp))
                            .padding(horizontal = 12.dp, vertical = 5.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            val ctaText = when {
                                !scenario.isUnlocked -> "Preview ▶"
                                scenario.isCompleted -> "Review ✓"
                                else -> "Start Learning →"
                            }
                            ESYText(
                                text = ctaText,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StepPathHeroCard(
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val imageResId = remember {
        context.resources.getIdentifier("img_steppath_hero", "drawable", context.packageName)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onCardClick),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f)),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0F172A)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            // Realistic Study Photograph Background
            if (imageResId != 0) {
                Image(
                    painter = painterResource(id = imageResId),
                    contentDescription = "100-Step Learning Path",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Dark Navy Gradient Overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFF0F172A).copy(alpha = 0.95f),
                                Color(0xFF0F172A).copy(alpha = 0.85f),
                                Color(0xFF0F172A).copy(alpha = 0.45f)
                            )
                        )
                    )
            )

            // Content Composition
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    ESYBadge(
                        text = "NEW FEATURE 🚀",
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ESYText(
                        text = "100-Step Learning Path",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    ESYText(
                        text = "Start Step 1: Phonics & Alphabet Sounds",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(MaterialTheme.colorScheme.primary)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    ESYText(
                        text = "Open 100-Step Roadmap →",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}
