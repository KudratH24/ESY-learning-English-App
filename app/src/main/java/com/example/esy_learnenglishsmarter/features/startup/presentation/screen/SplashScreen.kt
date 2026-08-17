package com.example.esy_learnenglishsmarter.features.startup.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.features.startup.presentation.viewmodel.StartupUiState
import com.example.esy_learnenglishsmarter.features.startup.presentation.viewmodel.StartupViewModel

@Composable
fun SplashScreen(
    onNavigateNext: (Any) -> Unit,
    viewModel: StartupViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState) {
        if (uiState is StartupUiState.Ready) {
            onNavigateNext((uiState as StartupUiState.Ready).destination)
        }
    }

    ESYScreen {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // Minimal Splash UI - Placeholder Logo
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(0.3f),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
