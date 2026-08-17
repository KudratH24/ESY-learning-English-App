package com.example.esy_learnenglishsmarter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYLearnEnglishSmarterTheme
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.core.navigation.AppNavHost
import com.example.esy_learnenglishsmarter.core.ui.rememberESYAppState
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var userPreferencesRepository: UserPreferencesRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.dark(
                android.graphics.Color.TRANSPARENT
            )
        )
        setContent {
            val appState = rememberESYAppState()
            val fontSizeScale by userPreferencesRepository.fontSizeScale
                .collectAsStateWithLifecycle(initialValue = LearningFontSizeScale.STANDARD)
            val isDarkTheme by userPreferencesRepository.isDarkTheme
                .collectAsStateWithLifecycle(initialValue = isSystemInDarkTheme())
            
            ESYLearnEnglishSmarterTheme(
                darkTheme = isDarkTheme,
                fontSizeScale = fontSizeScale
            ) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    snackbarHost = { SnackbarHost(hostState = appState.snackbarHostState) }
                ) { innerPadding ->
                    AppNavHost(
                        appState = appState,
                        innerPadding = innerPadding
                    )
                }
            }
        }
    }
}

