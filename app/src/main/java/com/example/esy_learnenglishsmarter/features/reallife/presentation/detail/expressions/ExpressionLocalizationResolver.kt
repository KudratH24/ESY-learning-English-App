package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.expressions

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioExpression

/**
 * Multilingual localization resolver for Section 04 Real-Life Expressions Studio.
 * Provides localized intentions, conversational categories, tone labels, and
 * comprehension anchors across Bengali, Hindi, Spanish, Arabic, French, and German.
 */
object ExpressionLocalizationResolver {

    fun resolveHeroTitle(langCode: String): Pair<String, String> {
        val english = "SAY IT NATURALLY"
        val native = when (langCode) {
            "bn" -> "স্বাভাবিকভাবে ইংরেজিতে কথা বলুন"
            "hi" -> "स्वाभाविक रूप से अंग्रेजी बोलें"
            "es" -> "Exprésate Naturalmente en Inglés"
            "ar" -> "تحدث الإنجليزية بشكل طبيعي"
            "fr" -> "Exprimez-vous Naturellement"
            "de" -> "Natürlich Englisch Sprechen"
            else -> ""
        }
        return Pair(english, native)
    }

    fun resolveHeroSubtitle(scenario: RealLifeScenarioDomain, langCode: String): Pair<String, String> {
        val english = "Master natural, polite expressions real people use when communicating in ${scenario.title.lowercase()}."
        val native = when (langCode) {
            "bn" -> "বাস্তব জীবনে মানুষ যেভাবে বিনম্র ও স্বাভাবিকভাবে কথা বলে তা আয়ত্ত করুন।"
            "hi" -> "वास्तविक जीवन में लोग जिस प्रकार स्वाभाविक और विनम्रता से बात करते हैं उसे सीखें।"
            "es" -> "Domina las expresiones naturales y educadas que se usan en la vida real."
            "ar" -> "تعلم العبارات الطبيعية والمهذبة التي يستخدمها الناس في الحياة الواقعية."
            "fr" -> "Maîtrisez les expressions authentiques et polies utilisées dans la vie réelle."
            "de" -> "Beherrsche die natürlichen und höflichen Ausdrücke für den Alltag."
            else -> ""
        }
        return Pair(english, native)
    }

    fun resolveIntentHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "আপনার উদ্দেশ্য"
            "hi" -> "आपका उद्देश्य"
            "es" -> "Tu Intención"
            "ar" -> "هدفك من الحديث"
            "fr" -> "Votre Intention"
            "de" -> "Deine Absicht"
            else -> "YOUR INTENTION"
        }
    }

    fun resolveToneLabelNative(toneEn: String, langCode: String): String {
        val lower = toneEn.lowercase().trim()
        val map = when {
            lower.contains("very polite") -> mapOf(
                "bn" to "অত্যন্ত বিনয়ী",
                "hi" to "अत्यधिक विनम्र",
                "es" to "Muy Cortés",
                "ar" to "مهذب جداً",
                "fr" to "Très Poli",
                "de" to "Sehr Höflich"
            )
            lower.contains("polite") -> mapOf(
                "bn" to "বিনয়ী",
                "hi" to "विनम्र",
                "es" to "Cortés",
                "ar" to "مهذب",
                "fr" to "Poli",
                "de" to "Höflich"
            )
            lower.contains("friendly") || lower.contains("natural") -> mapOf(
                "bn" to "স্বাভাবিক ও বন্ধুভাবাপন্ন",
                "hi" to "स्वाभाविक और मित्रवत",
                "es" to "Natural / Amistoso",
                "ar" to "عفوي وودود",
                "fr" to "Naturel / Amical",
                "de" to "Natürlich & Freundlich"
            )
            lower.contains("professional") || lower.contains("formal") -> mapOf(
                "bn" to "পেশাদার",
                "hi" to "पेशेवर",
                "es" to "Profesional",
                "ar" to "مهني واحترافي",
                "fr" to "Professionnel",
                "de" to "Professionell"
            )
            lower.contains("casual") -> mapOf(
                "bn" to "অনানুষ্ঠানিক",
                "hi" to "अनौपचारिक",
                "es" to "Casual",
                "ar" to "غير رسمي",
                "fr" to "Décontracté",
                "de" to "Locker"
            )
            else -> mapOf(
                "bn" to "কার্যকর অভিব্যক্তি",
                "hi" to "प्रभावी अभिव्यक्ति",
                "es" to "Expresión Útil",
                "ar" to "تعبير مفيد",
                "fr" to "Expression Utile",
                "de" to "Nützlicher Ausdruck"
            )
        }
        return map[langCode] ?: toneEn
    }

    fun resolveCategoryTitle(categoryKey: String, langCode: String): String {
        val lower = categoryKey.lowercase().trim()
        val map = when {
            lower.contains("all") -> mapOf(
                "bn" to "সবগুলো অভিব্যক্তি",
                "hi" to "सभी अभिव्यक्तियाँ",
                "es" to "Todas las Expresiones",
                "ar" to "جميع التعبيرات",
                "fr" to "Toutes les Expressions",
                "de" to "Alle Ausdrücke"
            )
            lower.contains("arrival") || lower.contains("seating") || lower.contains("start") -> mapOf(
                "bn" to "আগমন ও শুরু",
                "hi" to "आगमन और शुरुआत",
                "es" to "Llegada y Asientos",
                "ar" to "الوصول والجلوس",
                "fr" to "Arrivée et Accueil",
                "de" to "Ankunft & Begrüßung"
            )
            lower.contains("order") || lower.contains("recommend") -> mapOf(
                "bn" to "অর্ডার ও পছন্দ",
                "hi" to "ऑर्डर और सुझाव",
                "es" to "Pedidos y Sugerencias",
                "ar" to "الطلب والتوصيات",
                "fr" to "Commandes et Choix",
                "de" to "Bestellung & Wünsche"
            )
            lower.contains("request") || lower.contains("preference") || lower.contains("custom") -> mapOf(
                "bn" to "বিশেষ অনুরোধ",
                "hi" to "विशेष अनुरोध",
                "es" to "Peticiones Especiales",
                "ar" to "طلبات خاصة",
                "fr" to "Demandes Spéciales",
                "de" to "Spezielle Wünsche"
            )
            lower.contains("pay") || lower.contains("bill") || lower.contains("conclude") -> mapOf(
                "bn" to "বিল ও সমাপ্তি",
                "hi" to "बिल और समापन",
                "es" to "Cuenta y Pago",
                "ar" to "الحساب والدفع",
                "fr" to "Addition et Départ",
                "de" to "Rechnung & Bezahlung"
            )
            else -> mapOf(
                "bn" to "প্রয়োজনীয় কথোপকথন",
                "hi" to "जरूरी बातचीत",
                "es" to "Conversación Esencial",
                "ar" to "محادثة أساسية",
                "fr" to "Conversation Essentielle",
                "de" to "Wichtige Konversation"
            )
        }
        return map[langCode] ?: ""
    }

    /**
     * Categorizes expressions semantically based on keywords.
     */
    fun deriveCategory(expression: String, contextNote: String): String {
        val text = "$expression $contextNote".lowercase()
        return when {
            text.contains("table") || text.contains("seating") || text.contains("window") ||
            text.contains("arrive") || text.contains("start") || text.contains("gate") ||
            text.contains("check-in") -> "Arrival & Seating"

            text.contains("recommend") || text.contains("order") || text.contains("menu") ||
            text.contains("ready to order") || text.contains("course") || text.contains("drink") -> "Ordering & Suggestions"

            text.contains("onion") || text.contains("without") || text.contains("allergy") ||
            text.contains("spicy") || text.contains("mild") || text.contains("extra") ||
            text.contains("dietary") || text.contains("preference") -> "Custom Requests"

            text.contains("bill") || text.contains("check") || text.contains("pay") ||
            text.contains("receipt") || text.contains("split") || text.contains("tip") -> "Bill & Payment"

            else -> "Key Dialogue"
        }
    }

    /**
     * Derives human-friendly intention explanation for the expression.
     */
    fun deriveIntention(
        expression: String,
        contextNote: String,
        langCode: String
    ): Pair<String, String> {
        val text = "$expression $contextNote".lowercase()

        val en = when {
            text.contains("window") || text.contains("table") -> "You want to request a preferred table by the window."
            text.contains("recommend") -> "You want to ask for the server's personal recommendation."
            text.contains("without") || text.contains("onion") || text.contains("allergy") -> "You want to customize ingredients due to personal preference or diet."
            text.contains("ready to order") -> "You want to let the staff know you have decided what to order."
            text.contains("bill") || text.contains("check") -> "You have finished dining and want to ask for the bill politely."
            text.contains("boarding pass") -> "You want to inquire about boarding procedures."
            text.contains("symptom") || text.contains("pain") -> "You want to explain your physical symptoms clearly."
            text.contains("account") -> "You want to check your current account balance."
            else -> contextNote.ifEmpty { "You want to communicate your request naturally." }
        }

        val native = when (langCode) {
            "bn" -> when {
                text.contains("window") || text.contains("table") -> "আপনি জানালার পাশে একটি ভালো টেবিল পেতে অনুরোধ করতে চান।"
                text.contains("recommend") -> "আপনি খাবারের সেরা সুপারিশ বা পরামর্শ জানতে চাইতেছেন।"
                text.contains("without") || text.contains("onion") || text.contains("allergy") -> "আপনি খাবারে নির্দিষ্ট কোনো উপাদান বাদ দিয়ে তৈরি করতে অনুরোধ করতে চান।"
                text.contains("ready to order") -> "আপনি জানাতে চান যে আপনি খাবার অর্ডার দিতে প্রস্তুত।"
                text.contains("bill") || text.contains("check") -> "খাওয়া শেষে আপনি ভদ্রভাবে বিল চাইতে চান।"
                text.contains("boarding pass") -> "আপনি বোর্ডিং পাসের নিয়ম বা গেট সম্পর্কে জানতে চান।"
                text.contains("symptom") || text.contains("pain") -> "আপনি ডাক্তারের কাছে আপনার শারীরিক সমস্যা বিস্তারিত বলতে চান।"
                text.contains("account") -> "আপনি অ্যাকাউন্টের বর্তমান ব্যালেন্স জানতে চান।"
                else -> contextNote
            }
            "hi" -> when {
                text.contains("window") || text.contains("table") -> "आप खिड़की के पास अच्छी टेबल के लिए विनम्रता से अनुरोध करना चाहते हैं।"
                text.contains("recommend") -> "आप सबसे अच्छे व्यंजन की सलाह लेना चाहते हैं।"
                text.contains("without") || text.contains("onion") || text.contains("allergy") -> "आप बिना किसी विशेष सामग्री के खाना तैयार करने का अनुरोध करना चाहते हैं।"
                text.contains("ready to order") -> "आप वेटर को बताना चाहते हैं कि आप ऑर्डर देने के लिए तैयार हैं।"
                text.contains("bill") || text.contains("check") -> "आप भोजन के बाद विनम्रता से बिल मांगना चाहते हैं।"
                else -> contextNote
            }
            "es" -> when {
                text.contains("window") || text.contains("table") -> "Deseas pedir una mesa agradable junto a la ventana."
                text.contains("recommend") -> "Deseas pedir una recomendación especial de platos."
                text.contains("without") || text.contains("onion") || text.contains("allergy") -> "Deseas pedir comida sin un ingrediente específico."
                text.contains("ready to order") -> "Quieres avisar que ya estás listo para ordenar."
                text.contains("bill") || text.contains("check") -> "Quieres pedir la cuenta de manera educada."
                else -> contextNote
            }
            "ar" -> when {
                text.contains("window") || text.contains("table") -> "تريد طلب طاولة بجانب النافذة بأدب."
                text.contains("recommend") -> "تريد أن تطلب توصية بالطبق المفضل."
                text.contains("without") || text.contains("onion") || text.contains("allergy") -> "تريد طلب الطعام بدون مكون معين."
                text.contains("ready to order") -> "تريد إخبار النادل بأنك جاهز للطلب."
                text.contains("bill") || text.contains("check") -> "تريد طلب الحساب والفاتورة بلباقة."
                else -> contextNote
            }
            else -> ""
        }

        return Pair(en, native)
    }

    /**
     * Resolves native translation for the expression safely.
     */
    fun resolveExpressionNative(item: ScenarioExpression, langCode: String): String {
        return item.translations[langCode]
            ?: item.translations["bn"]
            ?: item.contextNote
    }
}
