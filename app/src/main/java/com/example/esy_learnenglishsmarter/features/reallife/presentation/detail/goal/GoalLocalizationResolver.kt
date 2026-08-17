package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.CommunicationGoal
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain

/**
 * Data-driven localization engine for Section 02 Goal / Mission Map.
 * Provides bilingual learning support across Bengali (bn), Hindi (hi),
 * Spanish (es), Arabic (ar), French (fr), German (de), and graceful English fallback.
 */
object GoalLocalizationResolver {

    fun resolveTransformation(
        scenario: RealLifeScenarioDomain,
        langCode: String
    ): GoalTransformation {
        val id = scenario.id.lowercase()

        val beforeMap = mapOf(
            "scenario_restaurant" to mapOf(
                "en" to "Hesitant about asking for tables, ordering dishes, or requesting bills",
                "bn" to "রেস্টুরেন্টে গিয়ে টেবিল চাওয়া, খাবার অর্ডার করা ও বিল চাইতে দ্বিধাবোধ",
                "hi" to "रेस्तरां में टेबल मांगने, खाना ऑर्डर करने या बिल मांगने में झिझक",
                "es" to "Inseguridad al pedir mesa, ordenar comida o solicitar la cuenta",
                "ar" to "التردد عند طلب طاولة أو طلب الطعام أو دفع الفاتورة بالإنجليزية",
                "fr" to "Hésitation pour demander une table, commander ou régler l'addition",
                "de" to "Unsicherheit bei Tischreservierung, Essensbestellung und Bezahlung"
            ),
            "scenario_airport" to mapOf(
                "en" to "Confused by baggage rules, security instructions, and gate announcements",
                "bn" to "লাগেজ নিয়ম, সিকিউরিটি নির্দেশনা ও গেট ঘোষণার অর্থ বুঝতে জড়তা",
                "hi" to "सामान के नियम, सुरक्षा निर्देश और गेट घोषणाएं समझने में भ्रम",
                "es" to "Confusión con el equipaje, seguridad y avisos de puertas de embarque",
                "ar" to "صعوبة في فهم تعليمات الأمتعة والتفتيش الأمني وبوابات الصعود",
                "fr" to "Confusion face aux règles de bagages, sécurité et annonces de portes",
                "de" to "Verwirrung bei Gepäckregeln, Sicherheitskontrolle und Gate-Ansagen"
            ),
            "scenario_hotel" to mapOf(
                "en" to "Unsure how to present reservations, ask for amenities, or report room issues",
                "bn" to "হোটেলে বুকিং দেখানো, সুবিধা জানতে চাওয়া ও রুমের সমস্যা জানাতে দ্বিধা",
                "hi" to "होटल में बुकिंग दिखाने, सुविधाएं पूछने या रूम की समस्या बताने में झिझक",
                "es" to "Inseguridad al presentar la reserva o reportar problemas en la habitación",
                "ar" to "عدم التأكد من كيفية إظهار الحجز أو طلب الخدمات أو الإبلاغ عن مشكلة",
                "fr" to "Hésitation pour présenter la réservation ou signaler un problème de chambre",
                "de" to "Unsicherheit beim Einchecken, Serviceanfragen oder Zimmerproblemen"
            ),
            "scenario_doctor" to mapOf(
                "en" to "Difficulty describing pain, symptoms, and medical history in English",
                "bn" to "ডাক্তারের কাছে শারীরিক ব্যথা, অসুস্থতার লক্ষণ ও ইতিহাস বলতে সমস্যা",
                "hi" to "दर्द, शारीरिक लक्षण और बीमारी का इतिहास अंग्रेजी में बताने में परेशानी",
                "es" to "Dificultad para describir síntomas, dolor y antecedentes médicos en inglés",
                "ar" to "صعوبة في شرح الألم والأعراض والتاريخ الطبي باللغة الإنجليزية",
                "fr" to "Difficulté à décrire la douleur, les symptômes et les antécédents médicaux",
                "de" to "Schwierigkeiten, Schmerzen, Symptome und Vorgeschichte zu beschreiben"
            ),
            "scenario_bank" to mapOf(
                "en" to "Uncertain about financial terms, fees, and transferring funds",
                "bn" to "ব্যাংকিং শব্দ, চার্জ এবং ফান্ড ট্রান্সফারের নিয়ম বুঝতে জড়তা",
                "hi" to "बैंकिंग शब्द, शुल्क और पैसे ट्रांसफर करने में अनिश्चितता",
                "es" to "Inseguridad con términos financieros, comisiones y transferencias",
                "ar" to "عدم الإلمام بالمصطلحات المصرفية والرسوم وتحويل الأموال",
                "fr" to "Incertitude quant aux termes bancaires, aux frais et aux virements",
                "de" to "Unsicherheit bei Finanzbegriffen, Gebühren und Überweisungen"
            ),
            "scenario_shopping" to mapOf(
                "en" to "Hesitant when asking for different sizes, fitting rooms, or return policies",
                "bn" to "দোকানে গিয়ে সাইজ চাওয়া, ট্রায়াল রুম খোঁজা বা রিটার্ন পলিসি জানতে দ্বিধা",
                "hi" to "साइज़ मांगने, ट्रायल रूम पूछने या रिटर्न पॉलिसी समझने में झिझक",
                "es" to "Dudar al pedir otras tallas, probadores o consultar cambios y devoluciones",
                "ar" to "التردد عند طلب مقاسات أخرى أو غرفة القياس أو الاستفسار عن الاسترجاع",
                "fr" to "Hésitation pour demander une taille, la cabine d'essayage ou les retours",
                "de" to "Zögern beim Erfragen von Größen, Umkleidekabinen oder Rückgaberegeln"
            )
        )

        val afterMap = mapOf(
            "scenario_restaurant" to mapOf(
                "en" to "Fluent in seating requests, menu choices, polite modifications, and bill payment",
                "bn" to "টেবিল বুকিং, খাবার পছন্দ, বিশেষ অনুরোধ ও নির্ভুল পেমেন্টে আত্মবিশ্বাসী",
                "hi" to "टेबल मांगने, पसंदीदा खाना ऑर्डर करने और आसानी से बिल भरने में सक्षम",
                "es" to "Fluidez para pedir mesa, ordenar del menú, hacer peticiones y pagar",
                "ar" to "القدرة على طلب الطاولات والوجبات وطلب التعديلات ودفع الحساب بطلاقة",
                "fr" to "Aisance pour demander une table, choisir son repas et régler l'addition",
                "de" to "Souverän bei Tischreservierung, Menüauswahl, Sonderwünschen und Bezahlung"
            ),
            "scenario_airport" to mapOf(
                "en" to "Effortlessly check in bags, clear security, locate gates, and handle flight changes",
                "bn" to "লাগেজ জমা দেওয়া, সিকিউরিটি পার হওয়া ও গেট খুঁজে পাওয়ায় সম্পূর্ণ স্বাচ্ছন্দ্য",
                "hi" to "आसानी से सामान चेक-इन करना, सुरक्षा पार करना और गेट ढूंढना",
                "es" to "Facturar equipaje, pasar seguridad y ubicar puertas de embarque sin esfuerzo",
                "ar" to "إنجاز إجراءات الأمتعة والتفتيش والوصول للبوابات ومتابعة الرحلات بكل سهولة",
                "fr" to "Enregistrer vos bagages, passer la sécurité et trouver votre porte facilement",
                "de" to "Mühelose Gepäckabgabe, Sicherheitskontrolle und Orientierung am Gate"
            ),
            "scenario_hotel" to mapOf(
                "en" to "Smoothly manage check-in, request amenities, report issues, and arrange checkout",
                "bn" to "সহজে চেক-ইন সম্পন্ন করা, রুম সার্ভিস নেওয়া ও নির্ভুল চেক-আউটে দক্ষ",
                "hi" to "आसानी से चेक-इन करना, सेवाएं मांगना और चेक-आउट पूरा करना",
                "es" to "Gestionar check-in, pedir servicios, solucionar problemas y hacer el check-out",
                "ar" to "إجراء تسجيل الدخول وطلب الخدمات وحل المشكلات وتسوية الحساب بمرونة",
                "fr" to "Gérer l'enregistrement, demander des services et faire le check-out en toute fluidité",
                "de" to "Reibungsloser Check-in, Serviceanfragen, Problemlösung und Check-out"
            ),
            "scenario_doctor" to mapOf(
                "en" to "Clearly explain health issues, understand treatments, and ask questions with ease",
                "bn" to "শারীরিক সমস্যা পরিষ্কারভাবে বলা, চিকিৎসা বোঝা ও প্রশ্ন করতে সক্ষম",
                "hi" to "अपनी स्वास्थ्य समस्या स्पष्ट रूप से बताना और डॉक्टर की सलाह समझना",
                "es" to "Explicar problemas de salud, entender tratamientos y consultar dudas con facilidad",
                "ar" to "شرح الحالة الصحية بوضوح وفهم العلاج وطرح الأسئلة بكل راحة",
                "fr" to "Expliquer clairement son état de santé, comprendre le traitement et poser des questions",
                "de" to "Gesundheitliche Probleme klar schildern, Behandlung verstehen und Rückfragen stellen"
            ),
            "scenario_bank" to mapOf(
                "en" to "Confident in opening accounts, setting up transfers, and resolving card questions",
                "bn" to "অ্যাকাউন্ট খোলা, টাকা ট্রান্সফার ও কার্ড সংক্রান্ত সেবা নিতে আত্মবিশ্বাসী",
                "hi" to "खाता खोलने, पैसे भेजने और कार्ड से जुड़े सवालों को हल करने में निपुण",
                "es" to "Seguridad para abrir cuentas, hacer transferencias y gestionar tus tarjetas",
                "ar" to "الثقة في فتح الحسابات وإجراء التحويلات والاستفسار عن البطاقات المصرفية",
                "fr" to "Confiance pour ouvrir un compte, effectuer des virements et gérer ses cartes",
                "de" to "Sicher bei Kontoeröffnung, Überweisungen und Fragen zu Bankkarten"
            ),
            "scenario_shopping" to mapOf(
                "en" to "Comfortably find right fits, ask about discounts, and manage checkout & returns",
                "bn" to "পছন্দের সাইজ খোঁজা, ছাড় সম্পর্কে জানা এবং কেনাকাটা ও রিটার্ন সহজে সম্পন্ন করা",
                "hi" to "सही साइज़ ढूंढना, छूट के बारे में पूछना और खरीदारी व रिटर्न संभालना",
                "es" to "Encontrar la talla ideal, preguntar por descuentos y realizar pagos o devoluciones",
                "ar" to "العثور على المقاس المناسب والاستفسار عن العروض وإتمام الدفع والاسترجاع بسهولة",
                "fr" to "Trouver la bonne taille, se renseigner sur les remises et gérer les retours",
                "de" to "Bequem die passende Größe finden, nach Rabatten fragen und Rückgaben abwickeln"
            )
        )

        val beforeEn = beforeMap[id]?.get("en") ?: "Unsure what to say or how to respond naturally in this situation"
        val beforeNative = beforeMap[id]?.get(langCode) ?: ""
        val afterEn = afterMap[id]?.get("en") ?: "Confidently communicate, ask questions, and handle this real-life situation"
        val afterNative = afterMap[id]?.get(langCode) ?: ""

        return GoalTransformation(
            beforeEn = beforeEn,
            beforeNative = beforeNative,
            afterEn = afterEn,
            afterNative = afterNative
        )
    }

    fun resolveActionNode(
        stepNumber: Int,
        goal: CommunicationGoal?,
        rawFallbackTitle: String,
        langCode: String
    ): GoalActionNode {
        val titleEn = cleanGoalTitle(goal?.goalTitle ?: rawFallbackTitle)
        val titleNative = resolveActionTitleNative(titleEn, langCode)

        val firstSentence = goal?.exampleSentences?.firstOrNull()
        val keyPhraseEn = firstSentence?.textEn
        val keyPhraseNative = if (keyPhraseEn != null) {
            firstSentence.translations[langCode]
                ?: firstSentence.translations["bn"]
                ?: firstSentence.textBn.takeIf { it.isNotBlank() }
        } else null

        val (icon, emoji) = resolveNodeVisuals(titleEn, stepNumber)

        return GoalActionNode(
            stepNumber = stepNumber,
            titleEn = titleEn,
            titleNative = titleNative,
            keyPhraseEn = keyPhraseEn,
            keyPhraseNative = keyPhraseNative,
            icon = icon,
            emoji = emoji
        )
    }

    private fun cleanGoalTitle(title: String): String {
        return title.replace(Regex("^\\d+[\\.\\)]?\\s*"), "").trim()
    }

    private fun resolveNodeVisuals(titleEn: String, stepNumber: Int): Pair<ImageVector, String> {
        val lower = titleEn.lowercase()
        return when {
            lower.contains("seating") || lower.contains("table") || lower.contains("arrival") -> Pair(Icons.Default.Restaurant, "🪑")
            lower.contains("menu") || lower.contains("ingredient") || lower.contains("special") -> Pair(Icons.AutoMirrored.Filled.HelpOutline, "📋")
            lower.contains("order") || lower.contains("food") || lower.contains("drink") -> Pair(Icons.Default.Restaurant, "🍽️")
            lower.contains("during") || lower.contains("refill") || lower.contains("napkin") -> Pair(Icons.Default.ChatBubble, "💬")
            lower.contains("issue") || lower.contains("mistake") || lower.contains("complaint") -> Pair(Icons.Default.ErrorOutline, "⚠️")
            lower.contains("bill") || lower.contains("payment") || lower.contains("check") || lower.contains("receipt") -> Pair(Icons.Default.CreditCard, "💳")
            lower.contains("departure") || lower.contains("leaving") || lower.contains("post-payment") -> Pair(Icons.Default.CheckCircle, "👋")

            lower.contains("check-in") || lower.contains("desk") || lower.contains("counter") -> Pair(Icons.Default.MeetingRoom, "🛂")
            lower.contains("baggage") || lower.contains("luggage") -> Pair(Icons.Default.Place, "🧳")
            lower.contains("security") || lower.contains("screening") -> Pair(Icons.Default.Security, "🛡️")
            lower.contains("gate") || lower.contains("boarding") -> Pair(Icons.Default.Flight, "🛫")
            lower.contains("in-flight") || lower.contains("transit") -> Pair(Icons.Default.SupportAgent, "✈️")

            lower.contains("symptom") || lower.contains("pain") || lower.contains("doctor") -> Pair(Icons.Default.MedicalServices, "🩺")
            lower.contains("discount") || lower.contains("price") || lower.contains("offer") -> Pair(Icons.Default.LocalOffer, "🏷️")
            lower.contains("size") || lower.contains("fit") || lower.contains("clothing") -> Pair(Icons.Default.Edit, "👗")

            else -> {
                when (stepNumber % 4) {
                    1 -> Pair(Icons.Default.Place, "📍")
                    2 -> Pair(Icons.Default.ChatBubble, "💬")
                    3 -> Pair(Icons.Default.SupportAgent, "🤝")
                    else -> Pair(Icons.Default.CheckCircle, "✨")
                }
            }
        }
    }

    private fun resolveActionTitleNative(titleEn: String, langCode: String): String {
        val lower = titleEn.lowercase()

        val map = when {
            lower.contains("arrival") || lower.contains("seating") -> mapOf(
                "bn" to "পৌঁছানো ও টেবিল চাওয়া",
                "hi" to "पहुंचना और टेबल का अनुरोध",
                "es" to "Llegada y solicitud de mesa",
                "ar" to "الوصول وطلب الطاولة",
                "fr" to "Arrivée et demande de table",
                "de" to "Ankunft und Tischplatzierung"
            )
            lower.contains("menu") || lower.contains("dietary") -> mapOf(
                "bn" to "মেনু ও খাবারের উপকরণ সম্পর্কিত প্রশ্ন",
                "hi" to "मेन्यू और भोजन संबंधी प्रश्न",
                "es" to "Consultas sobre el menú y dieta",
                "ar" to "الاستفسار عن القائمة والخيارات الغذائية",
                "fr" to "Questions sur le menu et le régime",
                "de" to "Fragen zur Speisekarte und Zutaten"
            )
            lower.contains("order") && (lower.contains("food") || lower.contains("drink") || lower.contains("meal")) -> mapOf(
                "bn" to "খাবার ও পানীয় অর্ডার করা",
                "hi" to "खाना और पेय पदार्थ ऑर्डर करना",
                "es" to "Ordenar comida y bebidas",
                "ar" to "طلب الوجبات والمشروبات",
                "fr" to "Commander les plats et boissons",
                "de" to "Essen und Getränke bestellen"
            )
            lower.contains("during") || lower.contains("requests") -> mapOf(
                "bn" to "খাবারের সময় প্রয়োজনীয় জিনিস চাওয়া",
                "hi" to "भोजन के दौरान अतिरिक्त चीजें मांगना",
                "es" to "Peticiones durante la comida",
                "ar" to "الطلبات أثناء تناول الوجبة",
                "fr" to "Demandes pendant le repas",
                "de" to "Wünsche während des Essens äußern"
            )
            lower.contains("resolving") || lower.contains("issue") || lower.contains("mistake") -> mapOf(
                "bn" to "অর্ডারে ভুল বা সমস্যার সমাধান করা",
                "hi" to "समस्या या गलत ऑर्डर की शिकायत",
                "es" to "Resolver errores o problemas",
                "ar" to "حل المشكلات والأخطاء بأسلوب مهذب",
                "fr" to "Résoudre les erreurs et problèmes",
                "de" to "Probleme und Fehler höflich klären"
            )
            lower.contains("bill") || lower.contains("payment") -> mapOf(
                "bn" to "বিল চাওয়া ও পেমেন্ট সম্পন্ন করা",
                "hi" to "बिल मांगना और भुगतान करना",
                "es" to "Pedir la cuenta y realizar el pago",
                "ar" to "طلب الحساب وإتمام الدفع",
                "fr" to "Demander l'addition et payer",
                "de" to "Rechnung anfordern und bezahlen"
            )
            lower.contains("post-payment") || lower.contains("departure") -> mapOf(
                "bn" to "ধন্যবাদ জ্ঞাপন ও বিদায় নেওয়া",
                "hi" to "धन्यवाद देना और प्रस्थान करना",
                "es" to "Agradecimiento y despedida",
                "ar" to "الشكر والمغادرة بلباقة",
                "fr" to "Remerciements et départ",
                "de" to "Danksagung und Verabschiedung"
            )
            lower.contains("check-in") || lower.contains("desk") -> mapOf(
                "bn" to "চেক-ইন কাউন্টারে যোগাযোগ",
                "hi" to "चेक-इन काउंटर पर बातचीत",
                "es" to "Registro en el mostrador",
                "ar" to "التسجيل في مكتب الفحص",
                "fr" to "Enregistrement au comptoir",
                "de" to "Vorgang am Check-in-Schalter"
            )
            lower.contains("luggage") || lower.contains("baggage") -> mapOf(
                "bn" to "লাগেজ জমা দেওয়া ও ওজন জানা",
                "hi" to "सामान की जांच और जमा करना",
                "es" to "Facturación de equipaje",
                "ar" to "تسجيل الأمتعة وفحص الوزن",
                "fr" to "Enregistrement des bagages",
                "de" to "Gepäckabgabe und Gewicht"
            )
            lower.contains("security") || lower.contains("screen") -> mapOf(
                "bn" to "সিকিউরিটি নির্দেশাবলী পালন",
                "hi" to "सुरक्षा निर्देशों का पालन",
                "es" to "Control de seguridad",
                "ar" to "إجراءات التفتيش الأمني",
                "fr" to "Contrôle de sécurité",
                "de" to "Sicherheitskontrolle"
            )
            lower.contains("gate") || lower.contains("board") -> mapOf(
                "bn" to "বোর্ডিং গেট ও ফ্লাইটের সময় জানা",
                "hi" to "बोर्डिंग गेट और समय की जानकारी",
                "es" to "Puerta de embarque y avisos",
                "ar" to "بوابة الصعود ومواعيد الرحلة",
                "fr" to "Porte d'embarquement et horaires",
                "de" to "Boarding-Gate und Abflugzeiten"
            )
            else -> emptyMap()
        }

        return map[langCode] ?: ""
    }

    fun resolveDestination(scenario: RealLifeScenarioDomain, langCode: String): GoalDestinationSummary {
        val headline = GoalLocalizedText(
            english = "After completing this mission, you will be able to:",
            native = when (langCode) {
                "bn" -> "এই মিশনটি সম্পন্ন করার পর আপনি যা যা করতে পারবেন:"
                "hi" -> "इस मिशन को पूरा करने के बाद आप यह सब करने में सक्षम होंगे:"
                "es" -> "Al completar esta misión, serás capaz de:"
                "ar" -> "بعد إكمال هذه المهمة، ستكون قادراً على:"
                "fr" -> "Après avoir terminé cette mission, vous serez capable de:"
                "de" -> "Nach Abschluss dieser Mission wirst du folgendes können:"
                else -> ""
            }
        )

        val capabilities = listOf(
            GoalLocalizedText(
                english = "Start interactions naturally and confidently in English",
                native = when (langCode) {
                    "bn" -> "ইংরেজিতে স্বাভাবিক ও আত্মবিশ্বাসের সাথে কথোপকথন শুরু করা"
                    "hi" -> "अंग्रेजी में स्वाभाविक रूप से बातचीत शुरू करना"
                    "es" -> "Iniciar interacciones de forma natural y con confianza"
                    "ar" -> "بدء المحادثات بثقة وبشكل طبيعي باللغة الإنجليزية"
                    "fr" -> "Engager la conversation naturellement en anglais"
                    "de" -> "Gespräche auf Englisch natürlich und sicher beginnen"
                    else -> ""
                }
            ),
            GoalLocalizedText(
                english = "Use polite modal phrases to express requests and preferences",
                native = when (langCode) {
                    "bn" -> "বিনম্র বাক্যের মাধ্যমে নিজের পছন্দ ও অনুরোধ প্রকাশ করা"
                    "hi" -> "विनम्र शब्दों में अपनी पसंद और अनुरोध व्यक्त करना"
                    "es" -> "Usar frases de cortesía para expresar peticiones y preferencias"
                    "ar" -> "استخدام عبارات مهذبة للتعبير عن الطلبات والتفضيلات"
                    "fr" -> "Utiliser des formules de politesse pour exprimer vos besoins"
                    "de" -> "Höfliche Wendungen für Wünsche und Anfragen nutzen"
                    else -> ""
                }
            ),
            GoalLocalizedText(
                english = "Understand native speaker questions and instructions accurately",
                native = when (langCode) {
                    "bn" -> "নেটিভ স্পিকারদের প্রশ্ন ও নির্দেশনা সঠিকভাবে বুঝতে পারা"
                    "hi" -> "सामने वाले के सवाल और निर्देश सही ढंग से समझना"
                    "es" -> "Comprender preguntas e instrucciones con precisión"
                    "ar" -> "فهم أسئلة وتوجيهات المتحدثين بدقة"
                    "fr" -> "Comprendre précisément les questions et instructions"
                    "de" -> "Fragen und Anweisungen fehlerfrei verstehen"
                    else -> ""
                }
            ),
            GoalLocalizedText(
                english = "Handle real-life problems, changes, and transactions independently",
                native = when (langCode) {
                    "bn" -> "যেকোনো অপ্রত্যাশিত সমস্যা বা লেনদেন নিজে সমাধান করা"
                    "hi" -> "अचानक आई समस्याओं और लेनदेन को खुद संभालना"
                    "es" -> "Resolver imprevistos y transacciones de manera independiente"
                    "ar" -> "التعامل مع المشكلات والمستجدات والمعاملات باستقلالية"
                    "fr" -> "Gérer les imprévus et transactions en toute autonomie"
                    "de" -> "Unvorhergesehenes und Bezahlvorgänge eigenständig meistern"
                    else -> ""
                }
            )
        )

        return GoalDestinationSummary(headline = headline, capabilities = capabilities)
    }
}
