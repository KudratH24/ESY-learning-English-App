package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocalPostOffice
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class PatternVisualConfig(
    val primaryIcon: ImageVector,
    val primaryEmoji: String,
    val labThemeColor: Color,
    val gradientColors: List<Color>,
    val labTag: String
) {
    companion object {
        fun resolve(
            iconName: String,
            category: String = "",
            location: String = ""
        ): PatternVisualConfig {
            val key = iconName.lowercase().trim()
            val cat = category.lowercase().trim()
            val loc = location.lowercase().trim()

            return when {
                key.contains("restaurant") || cat.contains("dining") || cat.contains("restaurant") || loc.contains("restaurant") || loc.contains("bistro") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.Extension,
                        primaryEmoji = "🧩",
                        labThemeColor = Color(0xFFD84315),
                        gradientColors = listOf(Color(0xFFFF7043), Color(0xFFBF360C)),
                        labTag = "Dining Pattern Lab"
                    )
                }

                key.contains("flight") || key.contains("airport") || cat.contains("travel") || cat.contains("airport") || loc.contains("airport") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.Flight,
                        primaryEmoji = "✈️",
                        labThemeColor = Color(0xFF01579B),
                        gradientColors = listOf(Color(0xFF0288D1), Color(0xFF01579B)),
                        labTag = "Airport Pattern Lab"
                    )
                }

                key.contains("hotel") || cat.contains("hotel") || cat.contains("accommodation") || loc.contains("hotel") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.Hotel,
                        primaryEmoji = "🏨",
                        labThemeColor = Color(0xFF4A148C),
                        gradientColors = listOf(Color(0xFF7E57C2), Color(0xFF311B92)),
                        labTag = "Hotel Pattern Lab"
                    )
                }

                key.contains("doctor") || key.contains("hospital") || key.contains("medical") || cat.contains("health") || loc.contains("clinic") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.LocalHospital,
                        primaryEmoji = "🩺",
                        labThemeColor = Color(0xFF004D40),
                        gradientColors = listOf(Color(0xFF00897B), Color(0xFF004D40)),
                        labTag = "Medical Pattern Lab"
                    )
                }

                key.contains("bank") || key.contains("finance") || cat.contains("bank") || loc.contains("bank") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.AccountBalance,
                        primaryEmoji = "🏦",
                        labThemeColor = Color(0xFF1B5E20),
                        gradientColors = listOf(Color(0xFF2E7D32), Color(0xFF1B5E20)),
                        labTag = "Banking Pattern Lab"
                    )
                }

                key.contains("shopping") || key.contains("mall") || cat.contains("shop") || loc.contains("store") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.ShoppingBag,
                        primaryEmoji = "🛍️",
                        labThemeColor = Color(0xFF880E4F),
                        gradientColors = listOf(Color(0xFFEC407A), Color(0xFF880E4F)),
                        labTag = "Shopping Pattern Lab"
                    )
                }

                key.contains("work") || key.contains("office") || key.contains("business") || cat.contains("work") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.Work,
                        primaryEmoji = "💼",
                        labThemeColor = Color(0xFF263238),
                        gradientColors = listOf(Color(0xFF455A64), Color(0xFF263238)),
                        labTag = "Workplace Pattern Lab"
                    )
                }

                key.contains("train") || key.contains("rail") || loc.contains("station") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.Train,
                        primaryEmoji = "🚆",
                        labThemeColor = Color(0xFFE65100),
                        gradientColors = listOf(Color(0xFFF57C00), Color(0xFFE65100)),
                        labTag = "Train Transit Pattern Lab"
                    )
                }

                key.contains("bus") || key.contains("transit") || key.contains("transport") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.DirectionsBus,
                        primaryEmoji = "🚌",
                        labThemeColor = Color(0xFF006064),
                        gradientColors = listOf(Color(0xFF0097A7), Color(0xFF006064)),
                        labTag = "Public Transit Pattern Lab"
                    )
                }

                key.contains("post") || key.contains("mail") -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.LocalPostOffice,
                        primaryEmoji = "📮",
                        labThemeColor = Color(0xFF3E2723),
                        gradientColors = listOf(Color(0xFF8D6E63), Color(0xFF3E2723)),
                        labTag = "Postal Pattern Lab"
                    )
                }

                else -> {
                    PatternVisualConfig(
                        primaryIcon = Icons.Default.Extension,
                        primaryEmoji = "🧩",
                        labThemeColor = Color(0xFF283593),
                        gradientColors = listOf(Color(0xFF5C6BC0), Color(0xFF283593)),
                        labTag = "Sentence Pattern Lab"
                    )
                }
            }
        }

        fun resolveSlotVisual(slotLabel: String): Pair<ImageVector, String> {
            val lower = slotLabel.lowercase().trim()
            return when {
                lower.contains("dish") || lower.contains("food") || lower.contains("drink") -> Pair(Icons.Default.Fastfood, "🍽️")
                lower.contains("item") || lower.contains("product") -> Pair(Icons.Default.Category, "📦")
                lower.contains("size") || lower.contains("color") -> Pair(Icons.Default.LocalOffer, "🏷️")
                lower.contains("destination") || lower.contains("place") || lower.contains("station") -> Pair(Icons.Default.Place, "📍")
                lower.contains("time") || lower.contains("date") || lower.contains("deadline") -> Pair(Icons.Default.Schedule, "⏰")
                lower.contains("topic") || lower.contains("subject") -> Pair(Icons.Default.Widgets, "📋")
                lower.contains("action") || lower.contains("verb") -> Pair(Icons.Default.Construction, "⚡")
                lower.contains("luggage") || lower.contains("baggage") -> Pair(Icons.Default.Luggage, "🧳")
                else -> Pair(Icons.Default.Extension, "🧩")
            }
        }

        /**
         * Resolves visual metadata for sentence anatomy roles.
         */
        fun resolveAnatomyRoleVisual(roleEn: String, isFixed: Boolean): Triple<String, Color, Color> {
            val lower = roleEn.lowercase().trim()
            return when {
                lower.contains("subject") || lower.contains("person") -> Triple("👤", Color(0xFF0284C7), Color(0xFFF0F9FF))
                lower.contains("verb") || lower.contains("action") -> Triple("⚡", Color(0xFFD97706), Color(0xFFFFFBEB))
                lower.contains("object") || lower.contains("item") || lower.contains("dish") -> Triple("🎯", Color(0xFF7C3AED), Color(0xFFF5F3FF))
                lower.contains("place") || lower.contains("location") -> Triple("📍", Color(0xFF059669), Color(0xFFECFDF5))
                lower.contains("time") -> Triple("⏰", Color(0xFFDC2626), Color(0xFFFEF2F2))
                lower.contains("courtesy") || lower.contains("please") -> Triple("🙏", Color(0xFF4F46E5), Color(0xFFEEF2FF))
                lower.contains("request") -> Triple("💬", Color(0xFF2563EB), Color(0xFFEFF6FF))
                lower.contains("order") -> Triple("🍽️", Color(0xFFEA580C), Color(0xFFFFF7ED))
                lower.contains("inquiry") || lower.contains("question") -> Triple("❓", Color(0xFF0D9488), Color(0xFFF0FDFA))
                !isFixed -> Triple("🧩", Color(0xFF2563EB), Color(0xFFEFF6FF))
                else -> Triple("💬", Color(0xFF475569), Color(0xFFF8FAFC))
            }
        }
    }
}
