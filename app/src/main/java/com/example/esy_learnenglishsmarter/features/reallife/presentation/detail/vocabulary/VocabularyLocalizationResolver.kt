package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioVocabularyItem

/**
 * Multilingual localization resolver for Section 03 Contextual Vocabulary Engine.
 * Supports Bengali (bn), Hindi (hi), Spanish (es), Arabic (ar), French (fr),
 * German (de), with clean English fallback and zero empty UI states.
 */
object VocabularyLocalizationResolver {

    fun resolveHeroTitle(langCode: String): Pair<String, String> {
        val english = "DISCOVER KEY REAL-LIFE WORDS"
        val native = when (langCode) {
            "bn" -> "বাস্তব জীবনের প্রয়োজনীয় শব্দভাণ্ডার"
            "hi" -> "वास्तविक जीवन की आवश्यक शब्दावली"
            "es" -> "Descubre el Vocabulario Clave"
            "ar" -> "اكتشف المفردات الأساسية للحياة الواقعية"
            "fr" -> "Découvrez le Vocabulaire Clé"
            "de" -> "Wichtigen Wortschatz Entdecken"
            else -> ""
        }
        return Pair(english, native)
    }

    fun resolveHeroSubtitle(scenario: RealLifeScenarioDomain, langCode: String): Pair<String, String> {
        val english = "Master the essential terms and natural pronunciation for ${scenario.title.lowercase()}."
        val native = when (langCode) {
            "bn" -> "এই বাস্তব পরিস্থিতিতে সাবলীলভাবে কথা বলতে প্রয়োজনীয় শব্দ ও সঠিক উচ্চারণ শিখুন।"
            "hi" -> "इस स्थिति में आत्मविश्वास से बातचीत करने के लिए जरूरी शब्द और उच्चारण सीखें।"
            "es" -> "Domina los términos esenciales y la pronunciación natural para esta situación."
            "ar" -> "أتقن الكلمات الأساسية والنطق السليم للتواصل بثقة في هذا الموقف."
            "fr" -> "Maîtrisez les termes essentiels et la prononciation naturelle pour cette situation."
            "de" -> "Beherrsche die wichtigsten Begriffe und die Aussprache für diese Situation."
            else -> ""
        }
        return Pair(english, native)
    }

    fun resolveCategoryTitle(categoryKey: String, langCode: String): String {
        val lower = categoryKey.lowercase().trim()
        val map = when {
            lower.contains("all") -> mapOf(
                "bn" to "সবগুলো",
                "hi" to "सभी",
                "es" to "Todos",
                "ar" to "الكل",
                "fr" to "Tous",
                "de" to "Alle"
            )
            lower.contains("seating") || lower.contains("venue") || lower.contains("place") -> mapOf(
                "bn" to "স্থান ও বসার ব্যবস্থা",
                "hi" to "स्थान और बैठने की व्यवस्था",
                "es" to "Lugar y Asientos",
                "ar" to "المكان والجلوس",
                "fr" to "Lieu et Places",
                "de" to "Ort & Platzierung"
            )
            lower.contains("food") || lower.contains("meal") || lower.contains("drink") || lower.contains("dining") -> mapOf(
                "bn" to "খাবার ও পানীয়",
                "hi" to "भोजन और पेय",
                "es" to "Comida y Bebidas",
                "ar" to "الطعام والمشروبات",
                "fr" to "Nourriture et Boissons",
                "de" to "Speisen & Getränke"
            )
            lower.contains("payment") || lower.contains("bill") || lower.contains("money") -> mapOf(
                "bn" to "পেমেন্ট ও বিল পরিশোধ",
                "hi" to "भुगतान और बिल",
                "es" to "Pago y Cuenta",
                "ar" to "الدفع والحساب",
                "fr" to "Paiement et Facture",
                "de" to "Zahlung & Rechnung"
            )
            lower.contains("service") || lower.contains("request") || lower.contains("order") -> mapOf(
                "bn" to "অর্ডার ও সেবা",
                "hi" to "ऑर्डर और सेवाएं",
                "es" to "Pedidos y Servicio",
                "ar" to "الطلبات والخدمة",
                "fr" to "Commandes et Service",
                "de" to "Bestellung & Service"
            )
            lower.contains("luggage") || lower.contains("travel") || lower.contains("flight") -> mapOf(
                "bn" to "ভ্রমণ ও লাগেজ",
                "hi" to "यात्रा और सामान",
                "es" to "Viaje y Equipaje",
                "ar" to "السفر والأمتعة",
                "fr" to "Voyage et Bagages",
                "de" to "Reise & Gepäck"
            )
            else -> mapOf(
                "bn" to "গুরুত্বপূর্ণ শব্দ",
                "hi" to "महत्वपूर्ण शब्द",
                "es" to "Palabras Clave",
                "ar" to "كلمات أساسية",
                "fr" to "Mots Essentiels",
                "de" to "Wichtige Wörter"
            )
        }
        return map[langCode] ?: ""
    }

    /**
     * Categorizes vocabulary words semantically based on keywords if explicit category is not provided.
     */
    fun deriveCategory(word: String, meaning: String): String {
        val combined = "$word $meaning".lowercase()
        return when {
            combined.contains("reservation") || combined.contains("table") || combined.contains("booth") ||
            combined.contains("seat") || combined.contains("gate") || combined.contains("counter") ||
            combined.contains("room") || combined.contains("hotel") || combined.contains("terminal") -> "Venue & Place"

            combined.contains("appetizer") || combined.contains("starter") || combined.contains("main course") ||
            combined.contains("entree") || combined.contains("beverage") || combined.contains("dessert") ||
            combined.contains("dish") || combined.contains("food") || combined.contains("drink") ||
            combined.contains("soup") || combined.contains("salad") || combined.contains("steak") -> "Food & Dining"

            combined.contains("bill") || combined.contains("check") || combined.contains("tip") ||
            combined.contains("receipt") || combined.contains("cash") || combined.contains("card") ||
            combined.contains("price") || combined.contains("cost") || combined.contains("payment") -> "Payment & Bill"

            combined.contains("luggage") || combined.contains("baggage") || combined.contains("boarding") ||
            combined.contains("passport") || combined.contains("security") || combined.contains("flight") -> "Travel & Transport"

            combined.contains("symptom") || combined.contains("pain") || combined.contains("medicine") ||
            combined.contains("prescription") || combined.contains("doctor") || combined.contains("dose") -> "Medical & Health"

            else -> "Essential Usage"
        }
    }

    /**
     * Resolves native meaning cleanly with graceful fallbacks.
     */
    fun resolveMeaningNative(item: ScenarioVocabularyItem, langCode: String): String {
        return item.translations[langCode]
            ?: item.translations["bn"]
            ?: item.meaning
    }
}
