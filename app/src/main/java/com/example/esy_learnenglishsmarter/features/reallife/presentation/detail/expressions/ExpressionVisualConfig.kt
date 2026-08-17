package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.expressions

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.EventSeat
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.LocalPostOffice
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RoomService
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SentimentSatisfied
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class ToneVisual(
    val label: String,
    val emoji: String,
    val containerColor: Color,
    val contentColor: Color,
    val icon: ImageVector
)

data class ExpressionVisualConfig(
    val primaryIcon: ImageVector,
    val primaryEmoji: String,
    val studioThemeColor: Color,
    val gradientColors: List<Color>,
    val studioTag: String
) {
    companion object {
        fun resolve(
            iconName: String,
            category: String = "",
            location: String = ""
        ): ExpressionVisualConfig {
            val key = iconName.lowercase().trim()
            val cat = category.lowercase().trim()
            val loc = location.lowercase().trim()

            return when {
                key.contains("restaurant") || cat.contains("dining") || cat.contains("restaurant") || loc.contains("restaurant") || loc.contains("bistro") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.AutoMirrored.Filled.Chat,
                        primaryEmoji = "💬",
                        studioThemeColor = Color(0xFFE64A19),
                        gradientColors = listOf(Color(0xFFFF5722), Color(0xFFD84315)),
                        studioTag = "Dining Conversation Studio"
                    )
                }

                key.contains("flight") || key.contains("airport") || cat.contains("travel") || cat.contains("airport") || loc.contains("airport") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.Flight,
                        primaryEmoji = "✈️",
                        studioThemeColor = Color(0xFF0288D1),
                        gradientColors = listOf(Color(0xFF03A9F4), Color(0xFF0277BD)),
                        studioTag = "Airport Dialogue Studio"
                    )
                }

                key.contains("hotel") || cat.contains("hotel") || cat.contains("accommodation") || loc.contains("hotel") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.Hotel,
                        primaryEmoji = "🏨",
                        studioThemeColor = Color(0xFF7E57C2),
                        gradientColors = listOf(Color(0xFF9575CD), Color(0xFF512DA8)),
                        studioTag = "Hotel & Concierge Studio"
                    )
                }

                key.contains("doctor") || key.contains("hospital") || key.contains("medical") || cat.contains("health") || loc.contains("clinic") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.LocalHospital,
                        primaryEmoji = "🩺",
                        studioThemeColor = Color(0xFF00897B),
                        gradientColors = listOf(Color(0xFF26A69A), Color(0xFF004D40)),
                        studioTag = "Medical Consultation Studio"
                    )
                }

                key.contains("bank") || key.contains("finance") || cat.contains("bank") || loc.contains("bank") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.AccountBalance,
                        primaryEmoji = "🏦",
                        studioThemeColor = Color(0xFF2E7D32),
                        gradientColors = listOf(Color(0xFF43A047), Color(0xFF1B5E20)),
                        studioTag = "Banking & Counter Studio"
                    )
                }

                key.contains("shopping") || key.contains("mall") || cat.contains("shop") || loc.contains("store") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.ShoppingBag,
                        primaryEmoji = "🛍️",
                        studioThemeColor = Color(0xFFC2185B),
                        gradientColors = listOf(Color(0xFFEC407A), Color(0xFFAD1457)),
                        studioTag = "Retail & Assistance Studio"
                    )
                }

                key.contains("work") || key.contains("office") || key.contains("business") || cat.contains("work") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.Work,
                        primaryEmoji = "💼",
                        studioThemeColor = Color(0xFF37474F),
                        gradientColors = listOf(Color(0xFF546E7A), Color(0xFF263238)),
                        studioTag = "Professional Meeting Studio"
                    )
                }

                key.contains("train") || key.contains("rail") || loc.contains("station") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.Train,
                        primaryEmoji = "🚆",
                        studioThemeColor = Color(0xFFE65100),
                        gradientColors = listOf(Color(0xFFFB8C00), Color(0xFFEF6C00)),
                        studioTag = "Transit & Platform Studio"
                    )
                }

                key.contains("bus") || key.contains("transit") || key.contains("transport") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.DirectionsBus,
                        primaryEmoji = "🚌",
                        studioThemeColor = Color(0xFF00838F),
                        gradientColors = listOf(Color(0xFF00ACC1), Color(0xFF006064)),
                        studioTag = "Public Transit Studio"
                    )
                }

                key.contains("post") || key.contains("mail") -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.Default.LocalPostOffice,
                        primaryEmoji = "📮",
                        studioThemeColor = Color(0xFF6D4C41),
                        gradientColors = listOf(Color(0xFF8D6E63), Color(0xFF4E342E)),
                        studioTag = "Postal Interaction Studio"
                    )
                }

                else -> {
                    ExpressionVisualConfig(
                        primaryIcon = Icons.AutoMirrored.Filled.Chat,
                        primaryEmoji = "💬",
                        studioThemeColor = Color(0xFF5C6BC0),
                        gradientColors = listOf(Color(0xFF7986CB), Color(0xFF3949AB)),
                        studioTag = "Real-Life Expressions Studio"
                    )
                }
            }
        }

        fun resolveTone(politenessLevel: String): ToneVisual {
            val lower = politenessLevel.lowercase().trim()
            return when {
                lower.contains("very polite") -> {
                    ToneVisual(
                        label = "Very Polite",
                        emoji = "🙏",
                        containerColor = Color(0xFFE8F5E9),
                        contentColor = Color(0xFF2E7D32),
                        icon = Icons.Default.VolunteerActivism
                    )
                }
                lower.contains("polite") -> {
                    ToneVisual(
                        label = "Polite",
                        emoji = "✨",
                        containerColor = Color(0xFFE3F2FD),
                        contentColor = Color(0xFF1565C0),
                        icon = Icons.Default.ThumbUp
                    )
                }
                lower.contains("friendly") || lower.contains("natural") -> {
                    ToneVisual(
                        label = "Natural / Friendly",
                        emoji = "😊",
                        containerColor = Color(0xFFFFF3E0),
                        contentColor = Color(0xFFE65100),
                        icon = Icons.Default.SentimentSatisfied
                    )
                }
                lower.contains("professional") || lower.contains("formal") -> {
                    ToneVisual(
                        label = "Professional",
                        emoji = "💼",
                        containerColor = Color(0xFFECEFF1),
                        contentColor = Color(0xFF37474F),
                        icon = Icons.Default.Work
                    )
                }
                lower.contains("casual") -> {
                    ToneVisual(
                        label = "Casual",
                        emoji = "💬",
                        containerColor = Color(0xFFF3E5F5),
                        contentColor = Color(0xFF6A1B9A),
                        icon = Icons.AutoMirrored.Filled.Chat
                    )
                }
                lower.contains("firm") || lower.contains("direct") -> {
                    ToneVisual(
                        label = "Direct",
                        emoji = "⚡",
                        containerColor = Color(0xFFFFEBEE),
                        contentColor = Color(0xFFC62828),
                        icon = Icons.Default.Info
                    )
                }
                else -> {
                    ToneVisual(
                        label = politenessLevel.ifEmpty { "Polite" },
                        emoji = "🤝",
                        containerColor = Color(0xFFEDE7F6),
                        contentColor = Color(0xFF4527A0),
                        icon = Icons.Default.Handshake
                    )
                }
            }
        }

        fun resolveIntentVisual(expression: String, contextNote: String): Pair<ImageVector, String> {
            val text = "$expression $contextNote".lowercase()
            return when {
                text.contains("table") || text.contains("seating") || text.contains("window") || text.contains("booth") -> Pair(Icons.Default.EventSeat, "🪑")
                text.contains("recommend") || text.contains("suggestion") || text.contains("special") -> Pair(Icons.Default.Star, "⭐")
                text.contains("order") || text.contains("ready") || text.contains("menu") -> Pair(Icons.Default.Restaurant, "🍽️")
                text.contains("onion") || text.contains("allergy") || text.contains("diet") || text.contains("spicy") || text.contains("without") -> Pair(Icons.Default.Fastfood, "🥗")
                text.contains("bill") || text.contains("check") || text.contains("pay") || text.contains("receipt") -> Pair(Icons.Default.Receipt, "🧾")
                text.contains("boarding") || text.contains("gate") || text.contains("pass") || text.contains("flight") -> Pair(Icons.Default.Flight, "🎫")
                text.contains("luggage") || text.contains("baggage") || text.contains("carousel") -> Pair(Icons.Default.Luggage, "🧳")
                text.contains("check-in") || text.contains("key") || text.contains("room") -> Pair(Icons.Default.MeetingRoom, "🛎️")
                text.contains("doctor") || text.contains("pain") || text.contains("prescription") || text.contains("medicine") -> Pair(Icons.Default.LocalHospital, "🩺")
                text.contains("account") || text.contains("balance") || text.contains("transfer") -> Pair(Icons.Default.AccountBalance, "🏦")
                else -> Pair(Icons.AutoMirrored.Filled.Chat, "💬")
            }
        }
    }
}
