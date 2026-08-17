package com.example.esy_learnenglishsmarter.core.navigation

import kotlinx.serialization.Serializable

/**
 * Navigation Destination Definitions
 * Using Kotlin Serialization for Type-Safe Navigation.
 * Routes are organized into logical groups (Graphs).
 */

@Serializable
sealed interface RootGraph {
    @Serializable
    data object Splash : RootGraph

    @Serializable
    data object Onboarding : RootGraph

    @Serializable
    data object Auth : RootGraph

    @Serializable
    data object Main : RootGraph

    @Serializable
    data object Settings : RootGraph
}

/**
 * Screen Routes
 * These represent individual destinations within graphs.
 */
@Serializable
data object SplashRoute

@Serializable
data object LoginRoute

@Serializable
data object HomeRoute

@Serializable
data object ProfileSettingsRoute

@Serializable
data class PlaceholderRoute(val title: String, val message: String? = null)

@Serializable
data class RecommendedVideoPlayerRoute(val videoId: String)

/**
 * Learning Routes
 */
@Serializable
data class LessonOverviewRoute(val lessonId: String)

@Serializable
data class VocabularyRoute(val lessonId: String)

@Serializable
data class GrammarRoute(val lessonId: String)

@Serializable
data class DialogueRoute(val lessonId: String)

@Serializable
data class PracticeRoute(val lessonId: String)

@Serializable
data class PracticeSummaryRoute(val lessonId: String)

/**
 * 100-Step Path Engine Routes
 */
@Serializable
data object StepPathRoute

@Serializable
data class StepDetailRoute(val stepNumber: Int)

/**
 * Real-Life English Navigation Routes
 */
@Serializable
data object RealLifeScenarioListRoute

@Serializable
data class RealLifeScenarioDetailRoute(val scenarioId: String)

/**
 * Onboarding Internal Routes
 */
@Serializable
data object WelcomeRoute

@Serializable
data object NativeLanguageRoute

@Serializable
data object GoalsRoute

@Serializable
data object LevelRoute

@Serializable
data object DailyGoalRoute

@Serializable
data object CompletionRoute
