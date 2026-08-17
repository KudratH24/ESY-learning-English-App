package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.LocalPostOffice
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Visual configuration for the Real-Life Intro Engine.
 * Provides topic-specific visual identity (icons, emojis, accent colors, patterns)
 * in a purely data-driven manner, allowing 100+ future scenarios to reuse the same Intro Engine.
 */
data class IntroVisualConfig(
    val primaryIcon: ImageVector,
    val primaryEmoji: String,
    val accentEmojis: List<String> = emptyList(),
    val accentIcons: List<ImageVector> = emptyList(),
    val venueLabel: String = "Real-World Environment",
    val gradientColors: List<Color> = listOf(Color(0xFF3897F0), Color(0xFF1E3A8A)),
    val surfaceTint: Color = Color(0xFF3897F0).copy(alpha = 0.12f)
) {
    companion object {
        /**
         * Resolves the visual configuration dynamically from the scenario iconName or category.
         * Contains intelligent presets for common real-life environments and an elegant default
         * for any new or unrecognized topic.
         */
        fun resolve(iconName: String, category: String = "", location: String = ""): IntroVisualConfig {
            val key = iconName.lowercase().trim()
            val categoryLower = category.lowercase().trim()

            return when {
                key.contains("restaurant") || key.contains("dining") || categoryLower.contains("dining") || categoryLower.contains("restaurant") -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.Restaurant,
                        primaryEmoji = "🍽️",
                        accentEmojis = listOf("🍷", "👨‍🍳", "📋", "💳"),
                        accentIcons = listOf(Icons.AutoMirrored.Filled.MenuBook, Icons.Default.Coffee),
                        venueLabel = "Restaurant / Dining Venue",
                        gradientColors = listOf(Color(0xFFFF7043), Color(0xFFD84315)),
                        surfaceTint = Color(0xFFFF7043).copy(alpha = 0.14f)
                    )
                }
                key.contains("flight") || key.contains("airport") || categoryLower.contains("travel") || categoryLower.contains("airport") -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.Flight,
                        primaryEmoji = "✈️",
                        accentEmojis = listOf("🧳", "🛂", "🛫", "🎫"),
                        accentIcons = listOf(Icons.Default.Public, Icons.Default.DirectionsBus),
                        venueLabel = "Airport & International Transit",
                        gradientColors = listOf(Color(0xFF0288D1), Color(0xFF01579B)),
                        surfaceTint = Color(0xFF0288D1).copy(alpha = 0.14f)
                    )
                }
                key.contains("hotel") || categoryLower.contains("hotel") || categoryLower.contains("hospitality") -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.Hotel,
                        primaryEmoji = "🏨",
                        accentEmojis = listOf("🛎️", "🔑", "🛏️", "💼"),
                        accentIcons = listOf(Icons.Default.Apartment, Icons.Default.Place),
                        venueLabel = "Hotel & Accommodation",
                        gradientColors = listOf(Color(0xFF8E24AA), Color(0xFF4A148C)),
                        surfaceTint = Color(0xFF8E24AA).copy(alpha = 0.14f)
                    )
                }
                key.contains("doctor") || key.contains("medical") || key.contains("hospital") || categoryLower.contains("health") -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.MedicalServices,
                        primaryEmoji = "🩺",
                        accentEmojis = listOf("🏥", "💊", "📋", "🩹"),
                        accentIcons = listOf(Icons.Default.LocalHospital, Icons.Default.LocalPharmacy),
                        venueLabel = "Clinic & Healthcare Setting",
                        gradientColors = listOf(Color(0xFF00897B), Color(0xFF004D40)),
                        surfaceTint = Color(0xFF00897B).copy(alpha = 0.14f)
                    )
                }
                key.contains("bank") || key.contains("finance") || categoryLower.contains("finance") || categoryLower.contains("money") -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.AccountBalance,
                        primaryEmoji = "🏦",
                        accentEmojis = listOf("💳", "💰", "🧾", "🏧"),
                        accentIcons = listOf(Icons.Default.AccountBalance, Icons.Default.Work),
                        venueLabel = "Bank & Financial Branch",
                        gradientColors = listOf(Color(0xFF3949AB), Color(0xFF1A237E)),
                        surfaceTint = Color(0xFF3949AB).copy(alpha = 0.14f)
                    )
                }
                key.contains("shop") || key.contains("store") || categoryLower.contains("shopping") || categoryLower.contains("retail") -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.ShoppingBag,
                        primaryEmoji = "🛍️",
                        accentEmojis = listOf("👕", "💳", "🏷️", "🛒"),
                        accentIcons = listOf(Icons.Default.ShoppingBag, Icons.Default.Place),
                        venueLabel = "Retail & Shopping Center",
                        gradientColors = listOf(Color(0xFFD81B60), Color(0xFF880E4F)),
                        surfaceTint = Color(0xFFD81B60).copy(alpha = 0.14f)
                    )
                }
                key.contains("work") || key.contains("office") || categoryLower.contains("workplace") || categoryLower.contains("business") || categoryLower.contains("career") -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.Work,
                        primaryEmoji = "💼",
                        accentEmojis = listOf("💻", "📊", "🤝", "☕"),
                        accentIcons = listOf(Icons.Default.Work, Icons.Default.Apartment),
                        venueLabel = "Workplace & Professional Office",
                        gradientColors = listOf(Color(0xFF5E35B1), Color(0xFF311B92)),
                        surfaceTint = Color(0xFF5E35B1).copy(alpha = 0.14f)
                    )
                }
                key.contains("post") || key.contains("mail") || categoryLower.contains("post") -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.LocalPostOffice,
                        primaryEmoji = "📮",
                        accentEmojis = listOf("📦", "✉️", "📫", "🏷️"),
                        accentIcons = listOf(Icons.Default.LocalPostOffice, Icons.Default.Place),
                        venueLabel = "Post Office & Parcel Center",
                        gradientColors = listOf(Color(0xFFE53935), Color(0xFFB71C1C)),
                        surfaceTint = Color(0xFFE53935).copy(alpha = 0.14f)
                    )
                }
                key.contains("transit") || key.contains("transport") || key.contains("bus") || key.contains("train") || categoryLower.contains("transport") -> {
                    IntroVisualConfig(
                        primaryIcon = if (key.contains("train")) Icons.Default.Train else Icons.Default.DirectionsBus,
                        primaryEmoji = if (key.contains("train")) "🚆" else "🚌",
                        accentEmojis = listOf("🎫", "🗺️", "🚏", "⏰"),
                        accentIcons = listOf(Icons.Default.DirectionsBus, Icons.Default.Train),
                        venueLabel = "Public Transit & Commute",
                        gradientColors = listOf(Color(0xFF00ACC1), Color(0xFF006064)),
                        surfaceTint = Color(0xFF00ACC1).copy(alpha = 0.14f)
                    )
                }
                else -> {
                    IntroVisualConfig(
                        primaryIcon = Icons.Default.Public,
                        primaryEmoji = "🌍",
                        accentEmojis = listOf("🗣️", "💬", "✨", "🎯"),
                        accentIcons = listOf(Icons.Default.ChatBubble, Icons.Default.Public),
                        venueLabel = location.ifEmpty { "Real-Life English Environment" },
                        gradientColors = listOf(Color(0xFF3897F0), Color(0xFF1E3A8A)),
                        surfaceTint = Color(0xFF3897F0).copy(alpha = 0.12f)
                    )
                }
            }
        }
    }
}
