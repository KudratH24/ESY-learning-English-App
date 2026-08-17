package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding

/**
 * Categorized validation outcome error types.
 */
enum class ValidationErrorType {
    CORRECT,
    EMPTY,
    MISSING_WORDS,
    EXTRA_WORDS,
    WRONG_WORD,
    WRONG_ORDER,
    INCOMPLETE
}

/**
 * Diagnostic result model for sentence construction validation.
 */
data class SentenceValidationResult(
    val isCorrect: Boolean,
    val errorType: ValidationErrorType,
    val expectedSentence: String,
    val constructedSentence: String,
    val problematicTokens: List<String> = emptyList(),
    val missingTokens: List<String> = emptyList(),
    val extraTokens: List<String> = emptyList(),
    val feedbackTitleEn: String,
    val feedbackTitleNative: String = "",
    val feedbackMessageEn: String,
    val feedbackMessageNative: String = "",
    val diagnosticExplanationEn: String = "",
    val diagnosticExplanationNative: String = ""
)

/**
 * Robust Data-Driven Sentence Validator.
 * Normalizes punctuation, case, whitespace, apostrophes, and generates
 * pedagogical diagnostic feedback on errors.
 */
object SentenceValidator {

    fun validate(
        selectedWords: List<String>,
        expectedSentence: String,
        langCode: String = "bn"
    ): SentenceValidationResult {
        if (selectedWords.isEmpty()) {
            return buildEmptyResult(expectedSentence, langCode)
        }

        val constructedSentence = selectedWords.joinToString(" ")
        val expectedTokens = tokenizeAndNormalize(expectedSentence)
        val actualTokens = selectedWords.flatMap { tokenizeAndNormalize(it) }

        // 1. Exact match check
        if (actualTokens == expectedTokens) {
            return buildCorrectResult(expectedSentence, constructedSentence, langCode)
        }

        // 2. Frequency map comparison to detect order vs word difference
        val expectedFreq = expectedTokens.groupingBy { it }.eachCount().toMutableMap()
        val actualFreq = actualTokens.groupingBy { it }.eachCount().toMutableMap()

        val missing = mutableListOf<String>()
        val extra = mutableListOf<String>()

        expectedTokens.forEach { token ->
            val countInExpected = expectedFreq[token] ?: 0
            val countInActual = actualFreq[token] ?: 0
            if (countInActual < countInExpected && !missing.contains(token)) {
                missing.add(token)
            }
        }

        actualTokens.forEach { token ->
            val countInExpected = expectedFreq[token] ?: 0
            val countInActual = actualFreq[token] ?: 0
            if (countInActual > countInExpected && !extra.contains(token)) {
                extra.add(token)
            }
        }

        // 3. Determine specific error category
        return when {
            // All required words present in correct counts, but order is wrong
            missing.isEmpty() && extra.isEmpty() -> {
                buildWrongOrderResult(expectedSentence, constructedSentence, langCode)
            }

            // Only missing words, no extra distractors used
            missing.isNotEmpty() && extra.isEmpty() -> {
                buildMissingWordsResult(expectedSentence, constructedSentence, missing, langCode)
            }

            // All required words present, plus extra distractor words
            missing.isEmpty() && extra.isNotEmpty() -> {
                buildExtraWordsResult(expectedSentence, constructedSentence, extra, langCode)
            }

            // Missing some words and extra words present -> Wrong words / Incomplete
            else -> {
                buildWrongWordResult(expectedSentence, constructedSentence, missing, extra, langCode)
            }
        }
    }

    fun tokenizeAndNormalize(text: String): List<String> {
        return text
            .replace("’", "'")
            .replace(",", " ")
            .replace(".", " ")
            .replace("?", " ")
            .replace("!", " ")
            .replace(";", " ")
            .replace(":", " ")
            .split("\\s+".toRegex())
            .map { it.trim().lowercase() }
            .filter { it.isNotBlank() }
    }

    private fun buildCorrectResult(
        expectedSentence: String,
        constructedSentence: String,
        langCode: String
    ): SentenceValidationResult {
        val titleEn = "✨ PERFECT BUILD"
        val titleNative = when (langCode) {
            "bn" -> "✨ চমৎকার! সঠিক বাক্য তৈরি হয়েছে"
            "hi" -> "✨ बहुत बढ़िया! सही वाक्य बना है"
            "es" -> "✨ ¡PERFECTO! Oración correcta"
            "ar" -> "✨ رائع! تم بناء الجملة بشكل صحيح"
            "fr" -> "✨ PARFAIT ! Phrase correcte"
            "de" -> "✨ PERFEKT! Richtiger Satz"
            else -> ""
        }

        val msgEn = "Excellent! You constructed a natural, grammatically fluent sentence."
        val msgNative = when (langCode) {
            "bn" -> "অসাধারণ! আপনি সাবলীল ও নির্ভুলভাবে পুরো বাক্যটি সাজাতে পেরেছেন।"
            "hi" -> "उत्कृष्ट! आपने स्वाभाविक और व्याकरण की दृष्टि से सही वाक्य बनाया है।"
            "es" -> "¡Excelente! Has construido una oración natural y correcta."
            "ar" -> "ممتاز! لقد قمت بتركيب جملة طبيعية وصحيحة لغوياً."
            "fr" -> "Excellent ! Vous avez construit une phrase fluide et naturelle."
            "de" -> "Ausgezeichnet! Du hast einen natürlichen, grammatikalisch korrekten Satz gebaut."
            else -> ""
        }

        val diagEn = "All words are in the natural English position."
        val diagNative = when (langCode) {
            "bn" -> "প্রতিটি শব্দ ইংরেজি নিয়মানুযায়ী সঠিক স্থানে বসেছে।"
            "hi" -> "प्रत्येक शब्द अंग्रेजी नियमों के अनुसार सही स्थान पर है।"
            "es" -> "Todas las palabras están en la posición adecuada."
            "ar" -> "جميع الكلمات في مواقعها الإنجليزية الصحيحة."
            "fr" -> "Tous les mots sont à leur place naturelle en anglais."
            "de" -> "Alle Wörter stehen an der richtigen Position."
            else -> ""
        }

        return SentenceValidationResult(
            isCorrect = true,
            errorType = ValidationErrorType.CORRECT,
            expectedSentence = expectedSentence,
            constructedSentence = constructedSentence,
            feedbackTitleEn = titleEn,
            feedbackTitleNative = titleNative,
            feedbackMessageEn = msgEn,
            feedbackMessageNative = msgNative,
            diagnosticExplanationEn = diagEn,
            diagnosticExplanationNative = diagNative
        )
    }

    private fun buildEmptyResult(
        expectedSentence: String,
        langCode: String
    ): SentenceValidationResult {
        val titleEn = "⚠️ Empty Workspace"
        val titleNative = when (langCode) {
            "bn" -> "⚠️ কোনো শব্দ নির্বাচন করা হয়নি"
            "hi" -> "⚠️ कोई शब्द नहीं चुना गया"
            "es" -> "⚠️ Espacio vacío"
            "ar" -> "⚠️ المساحة فارغة"
            "fr" -> "⚠️ Espace vide"
            "de" -> "⚠️ Leerer Satzbau"
            else -> ""
        }

        val msgEn = "Please tap words from the word bank below to assemble your sentence."
        val msgNative = when (langCode) {
            "bn" -> "অনুগ্রহ করে নিচের ওয়ার্ড ব্যাংক থেকে শব্দ নির্বাচন করে বাক্য তৈরি করুন।"
            "hi" -> "कृपया वाक्य बनाने के लिए नीचे दिए गए वर्ड बैंक से शब्द चुनें।"
            "es" -> "Por favor toca las palabras del banco inferior para formar la oración."
            "ar" -> "يرجى الضغط على الكلمات من بنك الكلمات أدناه لتركيب الجملة."
            "fr" -> "Veuillez sélectionner des mots dans la banque de mots ci-dessous."
            "de" -> "Bitte wähle Wörter aus der Wortbank unten aus, um deinen Satz zu bauen."
            else -> ""
        }

        return SentenceValidationResult(
            isCorrect = false,
            errorType = ValidationErrorType.EMPTY,
            expectedSentence = expectedSentence,
            constructedSentence = "",
            feedbackTitleEn = titleEn,
            feedbackTitleNative = titleNative,
            feedbackMessageEn = msgEn,
            feedbackMessageNative = msgNative,
            diagnosticExplanationEn = "Sentence workspace is currently empty.",
            diagnosticExplanationNative = msgNative
        )
    }

    private fun buildWrongOrderResult(
        expectedSentence: String,
        constructedSentence: String,
        langCode: String
    ): SentenceValidationResult {
        val titleEn = "↔️ Check Word Order"
        val titleNative = when (langCode) {
            "bn" -> "↔️ শব্দের ক্রম ঠিক নেই"
            "hi" -> "↔️ शब्दों का क्रम सही नहीं है"
            "es" -> "↔️ Revisa el orden de las palabras"
            "ar" -> "↔️ ترتيب الكلمات غير صحيح"
            "fr" -> "↔️ Vérifiez l'ordre des mots"
            "de" -> "↔️ Wortstellung überprüfen"
            else -> ""
        }

        val msgEn = "You picked all the right words, but their sequence needs to be rearranged."
        val msgNative = when (langCode) {
            "bn" -> "আপনি সবগুলো সঠিক শব্দ বেছে নিয়েছেন, তবে বাক্যটির সঠিক ক্রম অনুযায়ী সাজাতে হবে।"
            "hi" -> "आपने सभी सही शब्द चुने हैं, लेकिन उनके क्रम को व्यवस्थित करने की आवश्यकता है।"
            "es" -> "Elegiste las palabras correctas, pero la secuencia debe reordenarse."
            "ar" -> "لقد اخترت جميع الكلمات الصحيحة، ولكن يلزم إعادة ترتيب تسلسلها."
            "fr" -> "Vous avez choisi les bons mots, mais leur ordre doit être réorganisé."
            "de" -> "Du hast alle richtigen Wörter gewählt, aber die Reihenfolge muss angepasst werden."
            else -> ""
        }

        val diagEn = "Remember: in English, standard polite requests follow [Opening/Auxiliary] + [Subject] + [Verb] + [Object/Phrase]."
        val diagNative = when (langCode) {
            "bn" -> "মনে রাখবেন: ইংরেজিতে অনুরোধ করার ক্ষেত্রে সাধারণত [বিনম্র সূচনা] + [কর্তা/Subject] + [ক্রিয়া/Verb] + [বস্তু/Phrase] নিয়ম মানা হয়।"
            "hi" -> "याद रखें: अंग्रेजी में विनम्र अनुरोध का प्रारूप [शुरुआती शब्द] + [Subject] + [Verb] + [Object] होता है।"
            "es" -> "Recuerda: las peticiones en inglés siguen la estructura [Apertura] + [Sujeto] + [Verbo] + [Complemento]."
            "ar" -> "تذكر: تتبع الطلبات الإنجليزية تركيبة [الأداة] + [الفاعل] + [الفعل] + [المفعول به]."
            "fr" -> "Rappel : en anglais, les demandes suivent la structure [Formule] + [Sujet] + [Verbe] + [Complément]."
            "de" -> "Merke: Höfliche Bitten im Englischen folgen der Struktur [Hilfsverb] + [Subjekt] + [Verb] + [Objekt]."
            else -> ""
        }

        return SentenceValidationResult(
            isCorrect = false,
            errorType = ValidationErrorType.WRONG_ORDER,
            expectedSentence = expectedSentence,
            constructedSentence = constructedSentence,
            feedbackTitleEn = titleEn,
            feedbackTitleNative = titleNative,
            feedbackMessageEn = msgEn,
            feedbackMessageNative = msgNative,
            diagnosticExplanationEn = diagEn,
            diagnosticExplanationNative = diagNative
        )
    }

    private fun buildMissingWordsResult(
        expectedSentence: String,
        constructedSentence: String,
        missing: List<String>,
        langCode: String
    ): SentenceValidationResult {
        val missingStr = missing.joinToString(", ") { "\"$it\"" }
        val titleEn = "⚠️ Missing Key Words"
        val titleNative = when (langCode) {
            "bn" -> "⚠️ কিছু প্রয়োজনীয় শব্দ বাদ পড়েছে"
            "hi" -> "⚠️ कुछ आवश्यक शब्द छूट गए हैं"
            "es" -> "⚠️ Faltan palabras clave"
            "ar" -> "⚠️ تنقصك بعض الكلمات الأساسية"
            "fr" -> "⚠️ Des mots clés sont manquants"
            "de" -> "⚠️ Wichtige Wörter fehlen"
            else -> ""
        }

        val msgEn = "Your sentence is incomplete. It is missing: $missingStr."
        val msgNative = when (langCode) {
            "bn" -> "আপনার বাক্যটি এখনো অসম্পূর্ণ। এতে $missingStr শব্দগুলো যুক্ত করতে হবে।"
            "hi" -> "आपका वाक्य अधूरा है। इसमें $missingStr शब्द जोड़ने होंगे।"
            "es" -> "Tu oración está incompleta. Le falta: $missingStr."
            "ar" -> "جملتك غير مكتملة، تنقصها الكلمات التالية: $missingStr."
            "fr" -> "Votre phrase est incomplète. Il manque : $missingStr."
            "de" -> "Dein Satz ist unvollständig. Es fehlen: $missingStr."
            else -> ""
        }

        val diagEn = "English sentences require all grammatical slots to be filled."
        val diagNative = when (langCode) {
            "bn" -> "ইংরেজিতে সম্পূর্ণ অর্থ প্রকাশের জন্য সব পদ বা শব্দ থাকা আবশ্যক।"
            "hi" -> "पूर्ण अर्थ व्यक्त करने के लिए सभी आवश्यक शब्दों का होना जरूरी है।"
            "es" -> "Las oraciones en inglés requieren completar todas las partes gramaticales."
            "ar" -> "تحتاج الجملة الإنجليزية لاكتمال جميع أركانها لتكون ذات معنى سليم."
            "fr" -> "Les phrases en anglais nécessitent que toutes les cases grammaticales soient remplies."
            "de" -> "Ein vollständiger englischer Satz benötigt alle Satzglieder."
            else -> ""
        }

        return SentenceValidationResult(
            isCorrect = false,
            errorType = ValidationErrorType.MISSING_WORDS,
            expectedSentence = expectedSentence,
            constructedSentence = constructedSentence,
            missingTokens = missing,
            feedbackTitleEn = titleEn,
            feedbackTitleNative = titleNative,
            feedbackMessageEn = msgEn,
            feedbackMessageNative = msgNative,
            diagnosticExplanationEn = diagEn,
            diagnosticExplanationNative = diagNative
        )
    }

    private fun buildExtraWordsResult(
        expectedSentence: String,
        constructedSentence: String,
        extra: List<String>,
        langCode: String
    ): SentenceValidationResult {
        val extraStr = extra.joinToString(", ") { "\"$it\"" }
        val titleEn = "➕ Extra Words Detected"
        val titleNative = when (langCode) {
            "bn" -> "➕ অতিরিক্ত শব্দ যুক্ত হয়েছে"
            "hi" -> "➕ अतिरिक्त शब्द पाए गए"
            "es" -> "➕ Palabras adicionales detectadas"
            "ar" -> "➕ توجد كلمات زائدة"
            "fr" -> "➕ Mots en trop détectés"
            "de" -> "➕ Überflüssige Wörter erkannt"
            else -> ""
        }

        val msgEn = "Your sentence contains unnecessary distractor words: $extraStr."
        val msgNative = when (langCode) {
            "bn" -> "আপনার বাক্যে কিছু অপ্রয়োজনীয় শব্দ ($extraStr) ঢুকে পড়েছে। এগুলো বাদ দিন।"
            "hi" -> "आपके वाक्य में कुछ अतिरिक्त शब्द ($extraStr) आ गए हैं। कृपया इन्हें हटाएं।"
            "es" -> "Tu oración contiene palabras adicionales innecesarias: $extraStr."
            "ar" -> "تحتوي جملتك على كلمات زائدة غير ضرورية: $extraStr."
            "fr" -> "Votre phrase contient des mots superflus : $extraStr."
            "de" -> "Dein Satz enthält nicht benötigte Wörter: $extraStr."
            else -> ""
        }

        val diagEn = "Tap the extra words in the sentence workspace to remove them back to the word bank."
        val diagNative = when (langCode) {
            "bn" -> "অতিরিক্ত শব্দগুলোতে ট্যাপ করে সেগুলো বাক্য থেকে সরিয়ে দিন।"
            "hi" -> "अतिरिक्त शब्दों पर टैप करके उन्हें वाक्य से हटा दें।"
            "es" -> "Toca las palabras sobrantes para devolverlas al banco de palabras."
            "ar" -> "اضغط على الكلمات الزائدة لإزالتها وإعادتها لبنك الكلمات."
            "fr" -> "Touchez les mots en trop pour les retirer de votre phrase."
            "de" -> "Tippe auf die überflüssigen Wörter, um sie zu entfernen."
            else -> ""
        }

        return SentenceValidationResult(
            isCorrect = false,
            errorType = ValidationErrorType.EXTRA_WORDS,
            expectedSentence = expectedSentence,
            constructedSentence = constructedSentence,
            extraTokens = extra,
            feedbackTitleEn = titleEn,
            feedbackTitleNative = titleNative,
            feedbackMessageEn = msgEn,
            feedbackMessageNative = msgNative,
            diagnosticExplanationEn = diagEn,
            diagnosticExplanationNative = diagNative
        )
    }

    private fun buildWrongWordResult(
        expectedSentence: String,
        constructedSentence: String,
        missing: List<String>,
        extra: List<String>,
        langCode: String
    ): SentenceValidationResult {
        val titleEn = "🔄 Try Another Word Choice"
        val titleNative = when (langCode) {
            "bn" -> "🔄 শব্দ নির্বাচন সঠিক হয়নি"
            "hi" -> "🔄 गलत शब्द का चयन"
            "es" -> "🔄 Elección de palabras incorrecta"
            "ar" -> "🔄 اختيار غير دقيق للكلمات"
            "fr" -> "🔄 Choix de mots incorrect"
            "de" -> "🔄 Falsche Wortwahl"
            else -> ""
        }

        val msgEn = "Some words used in this sentence are distractors or in the wrong place."
        val msgNative = when (langCode) {
            "bn" -> "বাক্যের কিছু শব্দ সঠিক নয়। অনুগ্রহ করে শব্দগুলো পুনর্বিবেচনা করে আবার সাজান।"
            "hi" -> "वाक्य में कुछ गलत शब्द चुने गए हैं। कृपया शब्दों पर पुनर्विचार करें और पुनः प्रयास करें।"
            "es" -> "Algunas palabras seleccionadas no pertenecen a esta oración."
            "ar" -> "بعض الكلمات المستخدمة غير مناسبة لهذا السياق."
            "fr" -> "Certains mots choisis ne conviennent pas à cette phrase."
            "de" -> "Einige der gewählten Wörter passen nicht in diesen Satz."
            else -> ""
        }

        val diagEn = "Tip: Think about what the native prompt asks for and use the core pattern."
        val diagNative = when (langCode) {
            "bn" -> "টিপস: মাতৃভাষার প্রশ্নটি ভালো করে খেয়াল করুন এবং মূল প্যাটার্ন অনুযায়ী শব্দ বাছুন।"
            "hi" -> "सुझाव: मातृभाषा की चुनौती को ध्यान से देखें और मुख्य पैटर्न का उपयोग करें।"
            "es" -> "Consejo: Revisa la petición en tu idioma y apóyate en el patrón aprendido."
            "ar" -> "نصيحة: انتبه لمعنى التحدي بلغتك واستعن بالنمط الأساسي."
            "fr" -> "Astuce : Observez bien le défi et appuyez-vous sur la structure apprise."
            "de" -> "Tipp: Achte auf die Vorgabe und orientiere dich am Grundmuster."
            else -> ""
        }

        return SentenceValidationResult(
            isCorrect = false,
            errorType = ValidationErrorType.WRONG_WORD,
            expectedSentence = expectedSentence,
            constructedSentence = constructedSentence,
            missingTokens = missing,
            extraTokens = extra,
            feedbackTitleEn = titleEn,
            feedbackTitleNative = titleNative,
            feedbackMessageEn = msgEn,
            feedbackMessageNative = msgNative,
            diagnosticExplanationEn = diagEn,
            diagnosticExplanationNative = diagNative
        )
    }
}
