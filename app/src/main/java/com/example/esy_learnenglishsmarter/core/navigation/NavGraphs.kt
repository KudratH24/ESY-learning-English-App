package com.example.esy_learnenglishsmarter.core.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.esy_learnenglishsmarter.features.home.presentation.screen.HomeScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.overview.LessonOverviewScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.vocabulary.VocabularyScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.vocabulary.VocabularyUiModel
import com.example.esy_learnenglishsmarter.features.home.presentation.screen.RecommendedVideoPlayerScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.grammar.GrammarScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.grammar.GrammarUiModel
import com.example.esy_learnenglishsmarter.features.learning.presentation.grammar.GrammarExample
import com.example.esy_learnenglishsmarter.features.learning.presentation.grammar.CommonMistake
import com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue.DialogueScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue.DialogueUiModel
import com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue.DialogueLineUiModel
import com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue.SpeakerUiModel
import com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue.KeyExpressionUiModel
import com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue.LearningTipUiModel
import com.example.esy_learnenglishsmarter.features.learning.presentation.practice.PracticeScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.practice.PracticeViewModel
import com.example.esy_learnenglishsmarter.features.learning.presentation.practice.PracticeSummaryScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.practice.PracticeSummaryUiModel
import com.example.esy_learnenglishsmarter.features.learning.presentation.practice.PracticeEffect
import com.example.esy_learnenglishsmarter.core.common.presentation.screen.PlaceholderScreen
import com.example.esy_learnenglishsmarter.features.home.presentation.model.PracticeType
import com.example.esy_learnenglishsmarter.features.onboarding.presentation.screen.CompletionScreen
import com.example.esy_learnenglishsmarter.features.onboarding.presentation.screen.DailyGoalScreen
import com.example.esy_learnenglishsmarter.features.onboarding.presentation.screen.GoalsScreen
import com.example.esy_learnenglishsmarter.features.onboarding.presentation.screen.LevelScreen
import com.example.esy_learnenglishsmarter.features.onboarding.presentation.screen.NativeLanguageSelectionScreen
import com.example.esy_learnenglishsmarter.features.onboarding.presentation.screen.WelcomeScreen
import com.example.esy_learnenglishsmarter.features.onboarding.presentation.viewmodel.OnboardingViewModel
import com.example.esy_learnenglishsmarter.features.startup.presentation.screen.SplashScreen

import androidx.compose.runtime.remember
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.toRoute
import kotlinx.coroutines.flow.collectLatest
import com.example.esy_learnenglishsmarter.features.auth.presentation.LoginScreen
import com.example.esy_learnenglishsmarter.features.settings.presentation.ProfileSettingsScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.step.StepPathScreen
import com.example.esy_learnenglishsmarter.features.learning.presentation.step.StepDetailScreen
import com.example.esy_learnenglishsmarter.features.reallife.presentation.list.RealLifeScenarioListScreen
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.RealLifeScenarioDetailScreen

/**
 * Nested Navigation Graphs
 * Each flow is encapsulated in an extension function.
 */

fun NavGraphBuilder.splashGraph(
    onNavigateNext: (Any) -> Unit
) {
    navigation<RootGraph.Splash>(startDestination = SplashRoute) {
        composable<SplashRoute> {
            SplashScreen(onNavigateNext = onNavigateNext)
        }
    }
}

fun NavGraphBuilder.onboardingGraph(
    navController: NavController,
    onComplete: () -> Unit
) {
    navigation<RootGraph.Onboarding>(startDestination = NativeLanguageRoute) {
        composable<WelcomeRoute> {
            WelcomeScreen(
                onContinue = { navController.navigate(NativeLanguageRoute) }
            )
        }
        composable<NativeLanguageRoute> { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry<RootGraph.Onboarding>()
            }
            val viewModel: OnboardingViewModel = hiltViewModel(parentEntry)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            NativeLanguageSelectionScreen(
                selectedLanguageCode = uiState.selectedNativeLanguageCode,
                onLanguageSelected = viewModel::updateNativeLanguageCode,
                onContinue = {
                    viewModel.saveNativeLanguageAndContinue {
                        navController.navigate(GoalsRoute)
                    }
                }
            )
        }
        composable<GoalsRoute> { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry<RootGraph.Onboarding>()
            }
            val viewModel: OnboardingViewModel = hiltViewModel(parentEntry)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            GoalsScreen(
                selectedGoal = uiState.selectedGoal,
                onGoalSelected = viewModel::updateGoal,
                onContinue = { navController.navigate(LevelRoute) }
            )
        }
        composable<LevelRoute> { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry<RootGraph.Onboarding>()
            }
            val viewModel: OnboardingViewModel = hiltViewModel(parentEntry)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            LevelScreen(
                selectedLevel = uiState.selectedLevel,
                onLevelSelected = viewModel::updateLevel,
                onContinue = { navController.navigate(DailyGoalRoute) }
            )
        }
        composable<DailyGoalRoute> { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry<RootGraph.Onboarding>()
            }
            val viewModel: OnboardingViewModel = hiltViewModel(parentEntry)
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            DailyGoalScreen(
                selectedGoal = uiState.selectedDailyGoal,
                onGoalSelected = viewModel::updateDailyGoal,
                onContinue = { navController.navigate(CompletionRoute) }
            )
        }
        composable<CompletionRoute> { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry<RootGraph.Onboarding>()
            }
            val viewModel: OnboardingViewModel = hiltViewModel(parentEntry)
            CompletionScreen(
                onFinish = {
                    viewModel.completeOnboarding(onComplete)
                }
            )
        }
    }
}

fun NavGraphBuilder.authGraph(
    navController: NavController
) {
    navigation<RootGraph.Auth>(startDestination = LoginRoute) {
        composable<LoginRoute> {
            LoginScreen(
                onNavigateToHome = {
                    navController.navigate(RootGraph.Main) {
                        popUpTo(RootGraph.Auth) { inclusive = true }
                    }
                }
            )
        }
    }
}

fun NavGraphBuilder.mainGraph(
    navController: NavController
) {
    navigation<RootGraph.Main>(startDestination = HomeRoute) {
        composable<HomeRoute> {
            HomeScreen(
                onNavigateToLessonOverview = { lessonId ->
                    navController.navigate(LessonOverviewRoute(lessonId))
                },
                onNavigateToPractice = { practiceType ->
                    when (practiceType) {
                        PracticeType.Vocabulary -> {
                            navController.navigate(VocabularyRoute("quick_practice"))
                        }
                        PracticeType.Grammar -> {
                            navController.navigate(GrammarRoute("quick_practice"))
                        }
                        PracticeType.Listening -> {
                            navController.navigate(PlaceholderRoute(practiceType.title))
                        }
                        PracticeType.Speaking -> {
                            navController.navigate(PlaceholderRoute(practiceType.title))
                        }
                    }
                },
                onProfileClick = {
                    navController.navigate(ProfileSettingsRoute)
                },
                onNavigateToRecommendedVideoPlayer = { videoId ->
                    navController.navigate(RecommendedVideoPlayerRoute(videoId))
                },
                onNavigateToStepPath = {
                    navController.navigate(StepPathRoute)
                },
                onNavigateToRealLifeList = {
                    navController.navigate(RealLifeScenarioListRoute)
                },
                onNavigateToRealLifeDetail = { scenarioId ->
                    navController.navigate(RealLifeScenarioDetailRoute(scenarioId))
                }
            )
        }
        composable<LessonOverviewRoute> {
            LessonOverviewScreen(
                onBackClick = { navController.popBackStack() },
                onNavigateToVocabulary = { lessonId ->
                    navController.navigate(VocabularyRoute(lessonId))
                }
            )
        }
        composable<VocabularyRoute> { entry ->
            val route = entry.toRoute<VocabularyRoute>()
            VocabularyScreen(
                uiModel = VocabularyUiModel(
                    lessonId = route.lessonId,
                    lessonTitle = "Vocabulary",
                    currentWordIndex = 0,
                    totalWords = 1,
                    word = "Welcome",
                    ipa = "ˈwelkəm",
                    meaning = "Used to greet someone.",
                    exampleSentence = "Welcome to ESY!",
                    progress = 1.0f
                ),
                onBackClick = { navController.popBackStack() },
                onNextClick = {
                    navController.navigate(GrammarRoute(route.lessonId))
                }
            )
        }
        composable<GrammarRoute> { entry ->
            val route = entry.toRoute<GrammarRoute>()
            GrammarScreen(
                uiModel = GrammarUiModel(
                    lessonId = route.lessonId,
                    lessonTitle = "Grammar",
                    currentTopicIndex = 0,
                    totalTopics = 1,
                    title = "Present Continuous",
                    rule = "Actions happening now.",
                    pattern = "Subject + am/is/are + Verb-ing",
                    examples = listOf(GrammarExample("I am learning.")),
                    commonMistakes = emptyList(),
                    progress = 1.0f
                ),
                onBackClick = { navController.popBackStack() },
                onContinueClick = {
                    navController.navigate(DialogueRoute(route.lessonId))
                }
            )
        }
        composable<DialogueRoute> { entry ->
            val route = entry.toRoute<DialogueRoute>()
            DialogueScreen(
                uiModel = DialogueUiModel(
                    courseId = "mock",
                    unitId = "mock",
                    lessonId = route.lessonId,
                    dialogueId = "d1",
                    lessonTitle = "Dialogue",
                    currentStep = 1,
                    totalSteps = 1,
                    progress = 1.0f,
                    lines = listOf(
                        DialogueLineUiModel(
                            lineId = "1",
                            speaker = SpeakerUiModel(id = "emma", name = "Emma"),
                            text = "Are you ready to practice?"
                        )
                    ),
                    keyExpressions = emptyList(),
                    learningTips = emptyList()
                ),
                onBackClick = { navController.popBackStack() },
                onContinueClick = {
                    navController.navigate(PracticeRoute(route.lessonId))
                }
            )
        }
        composable<PracticeRoute> { entry ->
            val route = entry.toRoute<PracticeRoute>()
            val viewModel: PracticeViewModel = hiltViewModel()
            
            LaunchedEffect(Unit) {
                viewModel.effect.collectLatest { effect ->
                    when (effect) {
                        is PracticeEffect.PracticeCompleted -> {
                            navController.navigate(PracticeSummaryRoute(route.lessonId))
                        }
                    }
                }
            }

            PracticeScreen(
                onBackClick = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
        composable<PracticeSummaryRoute> { entry ->
            val route = entry.toRoute<PracticeSummaryRoute>()
            val practiceEntry = remember(entry) {
                navController.getBackStackEntry<PracticeRoute>()
            }
            val viewModel: PracticeViewModel = hiltViewModel(practiceEntry)
            val stats = viewModel.getSessionStats()
            
            val performance = when {
                stats.accuracyPercentage >= 90 -> "Excellent!" to "You're ready for the Quiz."
                stats.accuracyPercentage >= 70 -> "Great Job!" to "You can confidently continue."
                stats.accuracyPercentage >= 50 -> "Good effort." to "Consider reviewing before the Quiz."
                else -> "Keep Practicing!" to "Try once more before the Quiz."
            }

            PracticeSummaryScreen(
                uiModel = PracticeSummaryUiModel(
                    totalQuestions = stats.totalQuestions,
                    correctAnswers = stats.correctAnswers,
                    wrongAnswers = stats.wrongAnswers,
                    accuracyPercentage = stats.accuracyPercentage,
                    performanceTitle = performance.first,
                    performanceMessage = performance.second
                ),
                onStartQuiz = { /* Future Quiz Navigation */ },
                onPracticeAgain = { navController.popBackStack() }
            )
        }
        composable<PlaceholderRoute> { entry ->
            val route = entry.toRoute<PlaceholderRoute>()
            PlaceholderScreen(
                title = route.title,
                message = route.message,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<RecommendedVideoPlayerRoute> { entry ->
            val route = entry.toRoute<RecommendedVideoPlayerRoute>()
            RecommendedVideoPlayerScreen(
                initialVideoId = route.videoId,
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<StepPathRoute> {
            StepPathScreen(
                onBackClick = { navController.popBackStack() },
                onStepClick = { stepNumber ->
                    navController.navigate(StepDetailRoute(stepNumber))
                }
            )
        }
        composable<StepDetailRoute> {
            StepDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable<RealLifeScenarioListRoute> {
            RealLifeScenarioListScreen(
                onBackClick = { navController.popBackStack() },
                onScenarioClick = { scenarioId ->
                    navController.navigate(RealLifeScenarioDetailRoute(scenarioId))
                }
            )
        }
        composable<RealLifeScenarioDetailRoute> {
            RealLifeScenarioDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

fun NavGraphBuilder.settingsGraph(
    navController: NavController
) {
    navigation<RootGraph.Settings>(startDestination = ProfileSettingsRoute) {
        composable<ProfileSettingsRoute> {
            ProfileSettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
