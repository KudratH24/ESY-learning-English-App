package com.example.esy_learnenglishsmarter.core.ui

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.CoroutineScope

/**
 * ESYAppState
 * Centralized state holder for the application.
 * Manages top-level UI concerns like Navigation and Snackbars.
 */
@Stable
class ESYAppState(
    val navController: NavHostController,
    val snackbarHostState: SnackbarHostState,
    val coroutineScope: CoroutineScope,
    // Future expansion points:
    // val networkMonitor: NetworkMonitor,
    // val windowSizeClass: WindowSizeClass,
    // val authManager: AuthManager
) {
    // Helper methods for global actions can be added here
}

@Composable
fun rememberESYAppState(
    navController: NavHostController = rememberNavController(),
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    coroutineScope: CoroutineScope = rememberCoroutineScope()
): ESYAppState {
    return remember(navController, snackbarHostState, coroutineScope) {
        ESYAppState(
            navController = navController,
            snackbarHostState = snackbarHostState,
            coroutineScope = coroutineScope
        )
    }
}
