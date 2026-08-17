package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.EventSeat
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocalPostOffice
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RoomService
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Train
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Visual configuration and word-level icon metaphor resolver for
 * Section 03 Contextual Vocabulary Playground Engine.
 */
data class VocabularyVisualConfig(
    val primaryIcon: ImageVector,
    val primaryEmoji: String,
    val discoveryThemeColor: Color,
    val gradientColors: List<Color>,
    val venueTag: String
) {
    companion object {
        fun resolve(
            iconName: String,
            category: String = "",
            location: String = ""
        ): VocabularyVisualConfig {
            val key = iconName.lowercase().trim()
            val cat = category.lowercase().trim()
            val loc = location.lowercase().trim()

            return when {
                key.contains("restaurant") || cat.contains("dining") || cat.contains("restaurant") || loc.contains("restaurant") || loc.contains("bistro") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.Restaurant,
                        primaryEmoji = "🍽️",
                        discoveryThemeColor = Color(0xFFFF7043),
                        gradientColors = listOf(Color(0xFFFF7043), Color(0xFFD84315)),
                        venueTag = "Dining Vocabulary"
                    )
                }

                key.contains("flight") || key.contains("airport") || cat.contains("travel") || cat.contains("airport") || loc.contains("airport") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.Flight,
                        primaryEmoji = "✈️",
                        discoveryThemeColor = Color(0xFF0288D1),
                        gradientColors = listOf(Color(0xFF0288D1), Color(0xFF01579B)),
                        venueTag = "Airport Vocabulary"
                    )
                }

                key.contains("hotel") || cat.contains("hotel") || cat.contains("accommodation") || loc.contains("hotel") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.Hotel,
                        primaryEmoji = "🏨",
                        discoveryThemeColor = Color(0xFF7E57C2),
                        gradientColors = listOf(Color(0xFF7E57C2), Color(0xFF512DA8)),
                        venueTag = "Hotel & Stay Vocabulary"
                    )
                }

                key.contains("doctor") || key.contains("hospital") || key.contains("medical") || cat.contains("health") || loc.contains("clinic") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.LocalHospital,
                        primaryEmoji = "🩺",
                        discoveryThemeColor = Color(0xFF00897B),
                        gradientColors = listOf(Color(0xFF00897B), Color(0xFF004D40)),
                        venueTag = "Medical & Health Vocabulary"
                    )
                }

                key.contains("bank") || key.contains("finance") || cat.contains("bank") || loc.contains("bank") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.AccountBalance,
                        primaryEmoji = "🏦",
                        discoveryThemeColor = Color(0xFF2E7D32),
                        gradientColors = listOf(Color(0xFF2E7D32), Color(0xFF1B5E20)),
                        venueTag = "Banking & Finance Vocabulary"
                    )
                }

                key.contains("shopping") || key.contains("mall") || cat.contains("shop") || loc.contains("store") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.ShoppingBag,
                        primaryEmoji = "🛍️",
                        discoveryThemeColor = Color(0xFFEC407A),
                        gradientColors = listOf(Color(0xFFEC407A), Color(0xFFC2185B)),
                        venueTag = "Retail & Shopping Vocabulary"
                    )
                }

                key.contains("work") || key.contains("office") || key.contains("business") || cat.contains("work") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.Work,
                        primaryEmoji = "💼",
                        discoveryThemeColor = Color(0xFF455A64),
                        gradientColors = listOf(Color(0xFF455A64), Color(0xFF263238)),
                        venueTag = "Workplace & Career Vocabulary"
                    )
                }

                key.contains("train") || key.contains("rail") || loc.contains("station") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.Train,
                        primaryEmoji = "🚆",
                        discoveryThemeColor = Color(0xFFF57C00),
                        gradientColors = listOf(Color(0xFFF57C00), Color(0xFFE65100)),
                        venueTag = "Train Transit Vocabulary"
                    )
                }

                key.contains("bus") || key.contains("transit") || key.contains("transport") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.DirectionsBus,
                        primaryEmoji = "🚌",
                        discoveryThemeColor = Color(0xFF0097A7),
                        gradientColors = listOf(Color(0xFF0097A7), Color(0xFF006064)),
                        venueTag = "Transit Vocabulary"
                    )
                }

                key.contains("post") || key.contains("mail") -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.LocalPostOffice,
                        primaryEmoji = "📮",
                        discoveryThemeColor = Color(0xFF8D6E63),
                        gradientColors = listOf(Color(0xFF8D6E63), Color(0xFF4E342E)),
                        venueTag = "Postal Vocabulary"
                    )
                }

                else -> {
                    VocabularyVisualConfig(
                        primaryIcon = Icons.Default.Translate,
                        primaryEmoji = "📖",
                        discoveryThemeColor = Color(0xFF5C6BC0),
                        gradientColors = listOf(Color(0xFF5C6BC0), Color(0xFF3949AB)),
                        venueTag = category.ifEmpty { "Key Vocabulary" }
                    )
                }
            }
        }

        /**
         * Resolves a contextual icon and emoji for an individual vocabulary word.
         */
        fun resolveWordVisual(word: String): Pair<ImageVector, String> {
            val lower = word.lowercase().trim()
            return when {
                // Dining / Restaurant
                lower.contains("reservation") || lower.contains("book") -> Pair(Icons.Default.EventSeat, "🪑")
                lower.contains("appetizer") || lower.contains("starter") -> Pair(Icons.Default.Restaurant, "🍲")
                lower.contains("main course") || lower.contains("entree") || lower.contains("dish") -> Pair(Icons.Default.Fastfood, "🍛")
                lower.contains("beverage") || lower.contains("drink") || lower.contains("wine") || lower.contains("water") -> Pair(Icons.Default.LocalCafe, "🥤")
                lower.contains("dessert") || lower.contains("sweet") || lower.contains("cake") -> Pair(Icons.Default.Fastfood, "🍰")
                lower.contains("menu") || lower.contains("special") -> Pair(Icons.AutoMirrored.Filled.MenuBook, "📋")
                lower.contains("bill") || lower.contains("check") || lower.contains("receipt") -> Pair(Icons.Default.Receipt, "🧾")
                lower.contains("tip") || lower.contains("gratuity") || lower.contains("cash") -> Pair(Icons.Default.AttachMoney, "💵")
                lower.contains("allergy") || lower.contains("diet") || lower.contains("vegan") || lower.contains("vegetarian") -> Pair(Icons.Default.LocalOffer, "🥗")
                lower.contains("refill") || lower.contains("napkin") || lower.contains("cutlery") -> Pair(Icons.Default.Restaurant, "🍴")
                lower.contains("rare") || lower.contains("medium") || lower.contains("well-done") -> Pair(Icons.Default.Timer, "🥩")
                lower.contains("takeout") || lower.contains("to-go") || lower.contains("box") -> Pair(Icons.Default.LocalMall, "🥡")

                // Airport / Travel
                lower.contains("luggage") || lower.contains("baggage") || lower.contains("suitcase") -> Pair(Icons.Default.Luggage, "🧳")
                lower.contains("boarding") || lower.contains("ticket") || lower.contains("pass") -> Pair(Icons.Default.ConfirmationNumber, "🎫")
                lower.contains("gate") || lower.contains("terminal") -> Pair(Icons.Default.MeetingRoom, "🚪")
                lower.contains("security") || lower.contains("customs") || lower.contains("passport") -> Pair(Icons.Default.Security, "🛂")
                lower.contains("flight") || lower.contains("airline") || lower.contains("delay") -> Pair(Icons.Default.Flight, "🛫")
                lower.contains("carousel") || lower.contains("claim") -> Pair(Icons.Default.Luggage, "🔄")

                // Hotel
                lower.contains("check-in") || lower.contains("reception") || lower.contains("front desk") -> Pair(Icons.Default.MeetingRoom, "🛎️")
                lower.contains("amenities") || lower.contains("wifi") || lower.contains("pool") -> Pair(Icons.Default.Apartment, "🏊")
                lower.contains("room service") || lower.contains("housekeeping") -> Pair(Icons.Default.RoomService, "🧹")
                lower.contains("key card") || lower.contains("suite") -> Pair(Icons.Default.Hotel, "🔑")
                lower.contains("check-out") || lower.contains("deposit") -> Pair(Icons.Default.CreditCard, "💳")

                // Doctor / Health
                lower.contains("symptom") || lower.contains("fever") || lower.contains("cough") -> Pair(Icons.Default.LocalHospital, "🌡️")
                lower.contains("prescription") || lower.contains("medicine") || lower.contains("pills") -> Pair(Icons.Default.Medication, "💊")
                lower.contains("appointment") || lower.contains("clinic") -> Pair(Icons.Default.MedicalServices, "🩺")
                lower.contains("pain") || lower.contains("ache") || lower.contains("injury") -> Pair(Icons.Default.LocalHospital, "🩹")

                // Banking & Money
                lower.contains("account") || lower.contains("balance") -> Pair(Icons.Default.AccountBalance, "🏦")
                lower.contains("transfer") || lower.contains("deposit") || lower.contains("withdraw") -> Pair(Icons.Default.AttachMoney, "💸")
                lower.contains("card") || lower.contains("credit") || lower.contains("debit") -> Pair(Icons.Default.CreditCard, "💳")

                // Shopping
                lower.contains("discount") || lower.contains("sale") || lower.contains("coupon") -> Pair(Icons.Default.LocalOffer, "🏷️")
                lower.contains("fitting room") || lower.contains("size") || lower.contains("refund") -> Pair(Icons.Default.ShoppingBag, "👗")

                else -> Pair(Icons.Default.Translate, "💡")
            }
        }
    }
}
