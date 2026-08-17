package com.example.esy_learnenglishsmarter.features.home.presentation.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Headset
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Rule
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.ui.graphics.vector.ImageVector

enum class PracticeType(val title: String, val icon: ImageVector) {
    Speaking("Speaking", Icons.Rounded.Mic),
    Listening("Listening", Icons.Rounded.Headset),
    Vocabulary("Vocabulary", Icons.Rounded.Translate),
    Grammar("Grammar", Icons.Rounded.Rule)
}
