package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalPostOffice
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Data-driven visual configuration for the Reusable Goal / Mission Map Engine.
 * Provides distinct visual personality, milestone colors, and contextual icons
 * without hardcoding layout logic into UI composables.
 */
data class GoalVisualConfig(
    val primaryIcon: ImageVector,
    val primaryEmoji: String,
    val accentIcons: List<ImageVector>,
    val accentEmojis: List<String>,
    val gradientColors: List<Color>,
    val nodeLineColor: Color,
    val missionLabel: String,
    val venueTag: String
) {
    companion object {
        fun resolve(
            iconName: String,
            category: String = "",
            location: String = ""
        ): GoalVisualConfig {
            val key = iconName.lowercase().trim()
            val cat = category.lowercase().trim()
            val loc = location.lowercase().trim()

            return when {
                key.contains("restaurant") || key.contains("dining") || cat.contains("dining") || cat.contains("restaurant") || loc.contains("restaurant") || loc.contains("bistro") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.Restaurant,
                        primaryEmoji = "🍽️",
                        accentIcons = listOf(Icons.AutoMirrored.Filled.MenuBook, Icons.Default.Coffee, Icons.Default.CreditCard),
                        accentEmojis = listOf("🪑", "🍔", "💬", "💳"),
                        gradientColors = listOf(Color(0xFFFF7043), Color(0xFFD84315)),
                        nodeLineColor = Color(0xFFFF7043),
                        missionLabel = "Restaurant Communication Journey",
                        venueTag = "Dining & Socializing"
                    )
                }

                key.contains("flight") || key.contains("airport") || cat.contains("travel") || cat.contains("airport") || loc.contains("airport") || loc.contains("flight") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.Flight,
                        primaryEmoji = "✈️",
                        accentIcons = listOf(Icons.Default.Place, Icons.Default.Person, Icons.Default.QuestionAnswer),
                        accentEmojis = listOf("🧳", "🛂", "🛫", "🎫"),
                        gradientColors = listOf(Color(0xFF0288D1), Color(0xFF01579B)),
                        nodeLineColor = Color(0xFF0288D1),
                        missionLabel = "Airport Navigation Journey",
                        venueTag = "Travel & Flight"
                    )
                }

                key.contains("hotel") || cat.contains("hotel") || cat.contains("accommodation") || loc.contains("hotel") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.Hotel,
                        primaryEmoji = "🏨",
                        accentIcons = listOf(Icons.Default.Apartment, Icons.Default.Coffee, Icons.Default.CreditCard),
                        accentEmojis = listOf("🔑", "🛏️", "🛎️", "💳"),
                        gradientColors = listOf(Color(0xFF7E57C2), Color(0xFF512DA8)),
                        nodeLineColor = Color(0xFF7E57C2),
                        missionLabel = "Hotel Guest Journey",
                        venueTag = "Hospitality & Stay"
                    )
                }

                key.contains("doctor") || key.contains("hospital") || key.contains("medical") || cat.contains("health") || loc.contains("clinic") || loc.contains("doctor") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.LocalHospital,
                        primaryEmoji = "🩺",
                        accentIcons = listOf(Icons.Default.MedicalServices, Icons.Default.Place, Icons.Default.QuestionAnswer),
                        accentEmojis = listOf("💊", "🌡️", "📋", "🩺"),
                        gradientColors = listOf(Color(0xFF00897B), Color(0xFF004D40)),
                        nodeLineColor = Color(0xFF00897B),
                        missionLabel = "Medical Consultation Journey",
                        venueTag = "Health & Clinic"
                    )
                }

                key.contains("bank") || key.contains("finance") || cat.contains("bank") || loc.contains("bank") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.AccountBalance,
                        primaryEmoji = "🏦",
                        accentIcons = listOf(Icons.Default.CreditCard, Icons.Default.Work, Icons.Default.QuestionAnswer),
                        accentEmojis = listOf("💳", "💵", "📄", "🏦"),
                        gradientColors = listOf(Color(0xFF2E7D32), Color(0xFF1B5E20)),
                        nodeLineColor = Color(0xFF2E7D32),
                        missionLabel = "Banking Services Journey",
                        venueTag = "Finance & Banking"
                    )
                }

                key.contains("shopping") || key.contains("mall") || cat.contains("shop") || loc.contains("store") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.ShoppingBag,
                        primaryEmoji = "🛍️",
                        accentIcons = listOf(Icons.Default.CreditCard, Icons.Default.Place, Icons.Default.QuestionAnswer),
                        accentEmojis = listOf("👗", "🏷️", "💳", "🛍️"),
                        gradientColors = listOf(Color(0xFFEC407A), Color(0xFFC2185B)),
                        nodeLineColor = Color(0xFFEC407A),
                        missionLabel = "Retail & Shopping Journey",
                        venueTag = "Shopping & Retail"
                    )
                }

                key.contains("work") || key.contains("office") || key.contains("business") || cat.contains("work") || cat.contains("career") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.Work,
                        primaryEmoji = "💼",
                        accentIcons = listOf(Icons.Default.Apartment, Icons.Default.Person, Icons.Default.QuestionAnswer),
                        accentEmojis = listOf("📊", "💻", "🤝", "📁"),
                        gradientColors = listOf(Color(0xFF455A64), Color(0xFF263238)),
                        nodeLineColor = Color(0xFF455A64),
                        missionLabel = "Workplace Communication Journey",
                        venueTag = "Professional Career"
                    )
                }

                key.contains("train") || key.contains("rail") || cat.contains("train") || loc.contains("station") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.Train,
                        primaryEmoji = "🚆",
                        accentIcons = listOf(Icons.Default.Place, Icons.Default.CreditCard, Icons.Default.QuestionAnswer),
                        accentEmojis = listOf("🎫", "🚉", "🕒", "🚆"),
                        gradientColors = listOf(Color(0xFFF57C00), Color(0xFFE65100)),
                        nodeLineColor = Color(0xFFF57C00),
                        missionLabel = "Train Transit Journey",
                        venueTag = "Rail & Station"
                    )
                }

                key.contains("bus") || key.contains("transit") || key.contains("transport") || cat.contains("transport") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.DirectionsBus,
                        primaryEmoji = "🚌",
                        accentIcons = listOf(Icons.Default.Place, Icons.Default.Person, Icons.Default.QuestionAnswer),
                        accentEmojis = listOf("🚏", "🎫", "🗺️", "🚌"),
                        gradientColors = listOf(Color(0xFF0097A7), Color(0xFF006064)),
                        nodeLineColor = Color(0xFF0097A7),
                        missionLabel = "Public Transit Journey",
                        venueTag = "Transit & Commute"
                    )
                }

                key.contains("post") || key.contains("mail") || cat.contains("post") -> {
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.LocalPostOffice,
                        primaryEmoji = "📮",
                        accentIcons = listOf(Icons.Default.Place, Icons.Default.CreditCard, Icons.Default.QuestionAnswer),
                        accentEmojis = listOf("📦", "✉️", "⚖️", "📮"),
                        gradientColors = listOf(Color(0xFF8D6E63), Color(0xFF4E342E)),
                        nodeLineColor = Color(0xFF8D6E63),
                        missionLabel = "Postal Services Journey",
                        venueTag = "Post & Shipping"
                    )
                }

                else -> {
                    // Universal default fallback
                    GoalVisualConfig(
                        primaryIcon = Icons.Default.Place,
                        primaryEmoji = "🎯",
                        accentIcons = listOf(Icons.Default.QuestionAnswer, Icons.Default.Person, Icons.Default.Place),
                        accentEmojis = listOf("🎯", "💬", "✨", "🚀"),
                        gradientColors = listOf(Color(0xFF5C6BC0), Color(0xFF3949AB)),
                        nodeLineColor = Color(0xFF5C6BC0),
                        missionLabel = "Real-Life Practice Journey",
                        venueTag = category.ifEmpty { "English Learning" }
                    )
                }
            }
        }
    }
}
