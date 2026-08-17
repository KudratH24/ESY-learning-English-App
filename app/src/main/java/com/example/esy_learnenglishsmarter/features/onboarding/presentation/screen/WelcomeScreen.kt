package com.example.esy_learnenglishsmarter.features.onboarding.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.ESYScreen
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme

@Composable
fun WelcomeScreen(
    onContinue: () -> Unit
) {
    ESYScreen {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(ESYTheme.dimensions.screenPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ESYText(
                text = "Welcome to ESY",
                style = MaterialTheme.typography.displayLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingMedium))
            ESYText(
                text = "Learn English smarter, faster, and more effectively with personalized lessons.",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingHuge))
            ESYPrimaryButton(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth()
            ) {
                ESYText(text = "Get Started")
            }
        }
    }
}
