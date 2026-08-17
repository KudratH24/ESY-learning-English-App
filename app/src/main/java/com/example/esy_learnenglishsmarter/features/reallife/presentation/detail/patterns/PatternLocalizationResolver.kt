package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioSentencePattern

/**
 * Multilingual localization resolver for Section 05 Sentence Pattern Lab.
 * Provides localized pattern intents, sentence anatomy deconstructions, slot replacements,
 * "why it works" micro-explanations, takeaways, and comprehension anchors across
 * Bengali, Hindi, Spanish, Arabic, French, and German.
 */
object PatternLocalizationResolver {

    fun resolveHeroTitle(langCode: String): Pair<String, String> {
        val english = "SENTENCE PATTERN LAB"
        val native = when (langCode) {
            "bn" -> "বাক্য তৈরির সহজ প্যাটার্ন ল্যাব"
            "hi" -> "वाक्य निर्माण पैटर्न लैब"
            "es" -> "Laboratorio de Patrones"
            "ar" -> "مختبر أنماط الجمل الإنجليزية"
            "fr" -> "Laboratoire de Modèles de Phrases"
            "de" -> "Satzmuster-Labor"
            else -> ""
        }
        return Pair(english, native)
    }

    fun resolveHeroSubtitle(scenario: RealLifeScenarioDomain, langCode: String): Pair<String, String> {
        val english = "Learn the core reusable sentence patterns for ${scenario.title.lowercase()} so you can build dozens of real-life sentences."
        val native = when (langCode) {
            "bn" -> "একটি নির্দিষ্ট প্যাটার্ন মনে রেখে বাস্তব জীবনের অসংখ্য বাক্য তৈরি করতে শিখুন।"
            "hi" -> "एक पैटर्न सीखकर वास्तविक जीवन के अनगिनत वाक्य आत्मविश्वास से बनाना सीखें।"
            "es" -> "Aprende los patrones clave reutilizables para construir decenas de oraciones reales."
            "ar" -> "تعلم الأنماط الأساسية لبناء عشرات الجمل الإنجليزية الحقيقية بسهولة."
            "fr" -> "Maîtrisez les structures réutilisables pour construire des dizaines de phrases utiles."
            "de" -> "Lerne die wichtigsten Satzmuster, um mühelos viele Alltagssätze zu bilden."
            else -> ""
        }
        return Pair(english, native)
    }

    fun resolveIntentHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "আপনি কী বলতে চান?"
            "hi" -> "आप क्या कहना चाहते हैं?"
            "es" -> "¿Qué deseas expresar?"
            "ar" -> "ماذا تريد أن تقول؟"
            "fr" -> "Que souhaitez-vous dire ?"
            "de" -> "Was möchtest du sagen?"
            else -> "WHAT DO YOU WANT TO SAY?"
        }
    }

    fun resolveAnatomyHeader(langCode: String): Pair<String, String> {
        val en = "SENTENCE ANATOMY"
        val native = when (langCode) {
            "bn" -> "বাক্যের অংশ ও গঠন বিশ্লেষণ"
            "hi" -> "वाक्य संरचना और घटक"
            "es" -> "Anatomía de la Oración"
            "ar" -> "تشريح هيكل الجملة"
            "fr" -> "Anatomie de la Phrase"
            "de" -> "Satzstruktur & Bausteine"
            else -> "How the sentence is built"
        }
        return Pair(en, native)
    }

    fun resolveAnatomyInstruction(langCode: String): String {
        return when (langCode) {
            "bn" -> "বাক্যের কোন অংশে এটি বসেছে দেখতে কার্ডে ট্যাপ করুন"
            "hi" -> "वाक्य में इसका स्थान देखने के लिए कार्ड पर टैप करें"
            "es" -> "Toca una tarjeta para resaltar su parte en la oración"
            "ar" -> "المس أي بطاقة لإبراز موقعها في الجملة"
            "fr" -> "Touchez une carte pour surligner son rôle dans la phrase"
            "de" -> "Tippe auf eine Karte, um ihren Teil im Satz hervorzuheben"
            else -> "Tap a card to highlight its part in the sentence"
        }
    }

    fun resolveRememberTakeaway(langCode: String): Pair<String, String> {
        val en = "Don't memorize the whole sentence! Remember the pattern formula and just change the slot."
        val native = when (langCode) {
            "bn" -> "পুরো বাক্য মুখস্থ করার প্রয়োজন নেই! মূল প্যাটার্ন মনে রাখুন এবং প্রয়োজনমতো শব্দ পরিবর্তন করুন।"
            "hi" -> "पूरा वाक्य रटने की जरूरत नहीं है! केवल पैटर्न याद रखें और आवश्यकतानुसार शब्द बदलें।"
            "es" -> "¡No memorices toda la oración! Recuerda la fórmula del patrón y cambia las partes clave."
            "ar" -> "لا تحفظ الجملة بالكامل! احفظ قالب النمط وقم بتبديل الكلمات حسب الموقف."
            "fr" -> "Inutile d'apprendre par cœur toute la phrase ! Retenez la structure et variez les mots."
            "de" -> "Lerne nicht den ganzen Satz auswendig! Merke dir die Struktur und tausche die Bausteine aus."
            else -> ""
        }
        return Pair(en, native)
    }

    fun resolveCategoryTitle(categoryKey: String, langCode: String): String {
        val lower = categoryKey.lowercase().trim()
        val map = when {
            lower.contains("all") -> mapOf(
                "bn" to "সবগুলো প্যাটার্ন",
                "hi" to "सभी पैटर्न",
                "es" to "Todos los Patrones",
                "ar" to "جميع الأنماط",
                "fr" to "Tous les Modèles",
                "de" to "Alle Muster"
            )
            lower.contains("request") || lower.contains("polite") -> mapOf(
                "bn" to "বিনম্র অনুরোধ",
                "hi" to "विनम्र अनुरोध",
                "es" to "Peticiones Educadas",
                "ar" to "الطلبات المهذبة",
                "fr" to "Demandes Polies",
                "de" to "Höfliche Bitten"
            )
            lower.contains("order") || lower.contains("preference") -> mapOf(
                "bn" to "অর্ডার ও পছন্দ",
                "hi" to "ऑर्डर और प्राथमिकताएं",
                "es" to "Pedidos y Preferencias",
                "ar" to "الطلب والتفضيل",
                "fr" to "Commandes et Choix",
                "de" to "Bestellungen & Wünsche"
            )
            lower.contains("question") || lower.contains("ask") -> mapOf(
                "bn" to "প্রশ্ন ও জিজ্ঞাসা",
                "hi" to "प्रश्न और पूछताछ",
                "es" to "Preguntas y Consultas",
                "ar" to "الأسئلة والاستفسارات",
                "fr" to "Questions et Informations",
                "de" to "Fragen & Auskunft"
            )
            lower.contains("opinion") || lower.contains("express") -> mapOf(
                "bn" to "মতামত প্রকাশ",
                "hi" to "राय और अभिव्यक्ति",
                "es" to "Opinión y Expresión",
                "ar" to "إبداء الرأي",
                "fr" to "Exprimer son Avis",
                "de" to "Meinung & Eindruck"
            )
            lower.contains("problem") || lower.contains("apology") -> mapOf(
                "bn" to "সমস্যা ও দুঃখ প্রকাশ",
                "hi" to "समस्या और क्षमा",
                "es" to "Problemas y Disculpas",
                "ar" to "المشكلات والاعتذار",
                "fr" to "Problèmes et Excuses",
                "de" to "Probleme & Entschuldigung"
            )
            else -> mapOf(
                "bn" to "অন্যান্য প্যাটার্ন",
                "hi" to "अन्य पैटर्न",
                "es" to "Otros Patrones",
                "ar" to "أنماط أخرى",
                "fr" to "Autres Modèles",
                "de" to "Weitere Muster"
            )
        }
        return map[langCode] ?: categoryKey
    }

    fun deriveCategory(formula: String, explanation: String): String {
        val fLower = formula.lowercase()
        val eLower = explanation.lowercase()
        return when {
            fLower.contains("could") || fLower.contains("would") || fLower.contains("can i") || fLower.contains("may i") || eLower.contains("request") -> "Polite Requests"
            fLower.contains("i'd like") || fLower.contains("i would like") || fLower.contains("i'll have") || eLower.contains("order") -> "Ordering & Preferences"
            fLower.contains("do you have") || fLower.contains("is there") || fLower.contains("are there") || fLower.contains("how much") || fLower.contains("which") || fLower.contains("where") -> "Questions & Inquiry"
            fLower.contains("sorry") || fLower.contains("excuse me") || fLower.contains("mistake") || eLower.contains("problem") -> "Problems & Apologies"
            else -> "Essential Sentence Patterns"
        }
    }

    fun deriveIntent(formula: String, explanation: String, langCode: String): Pair<String, String> {
        val fLower = formula.lowercase()
        val eLower = explanation.lowercase()

        val (en, bn, hi, es, ar, fr, de) = when {
            fLower.contains("could i / we have") || fLower.contains("could i have") -> Tuple7(
                "Ask politely to receive an item, menu, or bill",
                "বিনয়ের সাথে কোনো জিনিস, মেনু বা বিল চাইতে",
                "विनम्रता से कोई वस्तु, मेनू या बिल माँगने के लिए",
                "Pedir educadamente recibir un artículo, menú o cuenta",
                "لطلب شيء أو قائمة أو الحساب بأدب",
                "Demander poliment un article, le menu ou l'addition",
                "Höflich nach einem Gegenstand, der Karte oder der Rechnung fragen"
            )
            fLower.contains("i'd like") || fLower.contains("i would like") -> Tuple7(
                "State what you want to order or choose naturally",
                "আপনি কী অর্ডার করতে চান তা ভদ্রভাবে জানাতে",
                "आप क्या ऑर्डर करना चाहते हैं यह स्वाभाविक रूप से बताने के लिए",
                "Indicar lo que deseas ordenar o elegir de forma natural",
                "للتعبير عما تود طلبه أو اختياره بلباقة",
                "Indiquer ce que vous souhaitez commander ou choisir naturellement",
                "Höflich mitteilen, was du bestellen oder wählen möchtest"
            )
            fLower.contains("do you have") || fLower.contains("do you have any") -> Tuple7(
                "Ask if something is available or in stock",
                "কোনো কিছু পাওয়া যাবে কি না তা নিশ্চিত হতে",
                "पूछें कि क्या कुछ उपलब्ध या स्टॉक में है",
                "Preguntar si algo está disponible o en stock",
                "للسؤال عما إذا كان الشيء متوفراً",
                "Demander si quelque chose est disponible",
                "Fragen, ob etwas verfügbar oder vorrätig ist"
            )
            fLower.contains("how long") || fLower.contains("how much") -> Tuple7(
                "Ask for duration, wait time, or cost",
                "সময়কাল, অপেক্ষার সময় বা খরচ জানতে",
                "अवधि, प्रतीक्षा समय या लागत के बारे में पूछें",
                "Preguntar por la duración, tiempo de espera o costo",
                "للسؤال عن المدة أو وقت الانتظار أو التكلفة",
                "Demander la durée, le temps d'attente ou le prix",
                "Nach Dauer, Wartezeit oder Preis fragen"
            )
            fLower.contains("is there") || fLower.contains("where is") -> Tuple7(
                "Inquire about a location or facility",
                "কোনো স্থান বা সুবিধার অবস্থান সম্পর্কে জানতে",
                "किसी स्थान या सुविधा के बारे में पूछताछ करें",
                "Consultar sobre una ubicación o servicio",
                "للاستفسار عن موقع أو خدمة معينة",
                "Demander l'emplacement d'un lieu ou d'un service",
                "Nach einem Ort oder einer Einrichtung fragen"
            )
            else -> Tuple7(
                if (explanation.isNotBlank()) explanation else "Express your thought with this sentence pattern",
                "এই বাক্য কাঠামোর মাধ্যমে আপনার মনের ভাব প্রকাশ করতে",
                "इस वाक्य संरचना के साथ अपनी बात कहें",
                "Expresa tu idea con este patrón",
                "عبّر عن فكرتك باستخدام هذا النمط",
                "Exprimez votre pensée avec ce modèle de phrase",
                "Drücke deinen Gedanken mit diesem Satzmuster aus"
            )
        }

        val native = when (langCode) {
            "bn" -> bn
            "hi" -> hi
            "es" -> es
            "ar" -> ar
            "fr" -> fr
            "de" -> de
            else -> ""
        }
        return Pair(en, native)
    }

    private data class Tuple7(
        val a: String, val b: String, val c: String, val d: String,
        val e: String, val f: String, val g: String
    )
}
