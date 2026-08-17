package com.example.esy_learnenglishsmarter.core.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import com.example.esy_learnenglishsmarter.core.ui.ESYAppState

/**
 * Root Navigation Host
 * Orchestrates the transition between major application flows (Graphs).
 * Now receives ESYAppState for centralized state access.
 */
@Composable
fun AppNavHost(
    appState: ESYAppState,
    innerPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = appState.navController,
        startDestination = RootGraph.Splash,
        modifier = modifier
    ) {
        splashGraph(
            onNavigateNext = { destination ->
                appState.navController.navigate(destination) {
                    popUpTo(RootGraph.Splash) { inclusive = true }
                }
            }
        )
        onboardingGraph(
            navController = appState.navController,
            onComplete = {
                appState.navController.navigate(RootGraph.Main) {
                    popUpTo(RootGraph.Onboarding) { inclusive = true }
                }
            }
        )
        authGraph(navController = appState.navController)
        mainGraph(navController = appState.navController)
        settingsGraph(navController = appState.navController)
    }
}
