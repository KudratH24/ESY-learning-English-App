package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SentenceBuildingExercise

/**
 * Multilingual localization resolver for Section 06 Sentence Construction Engine.
 * Supports Bengali (bn), Hindi (hi), Spanish (es), Arabic (ar), French (fr), German (de),
 * with graceful English fallback for all missing or unsupported locales.
 */
object SentenceBuildingLocalizationResolver {

    fun resolveHeroTitle(langCode: String): Pair<String, String> {
        val en = "BUILD A SENTENCE"
        val native = when (langCode) {
            "bn" -> "বাক্য তৈরির বাস্তব ল্যাব"
            "hi" -> "वाक्य निर्माण लैब"
            "es" -> "Construcción de Oraciones"
            "ar" -> "مختبر بناء الجمل الإنجليزية"
            "fr" -> "Construction de Phrases"
            "de" -> "Satzbau-Labor"
            else -> ""
        }
        return Pair(en, native)
    }

    fun resolveHeroSubtitle(scenario: RealLifeScenarioDomain, langCode: String): Pair<String, String> {
        val en = "Assemble real English sentences word by word for ${scenario.title.lowercase()}."
        val native = when (langCode) {
            "bn" -> "শব্দগুলোকে সঠিকভাবে সাজিয়ে বাস্তব জীবনের সম্পূর্ণ ইংরেজি বাক্য গঠন করুন।"
            "hi" -> "शब्दों को सही क्रम में रखकर वास्तविक जीवन के सम्पूर्ण वाक्य बनाएं।"
            "es" -> "Construye oraciones completas palabra por palabra para situaciones reales."
            "ar" -> "قم بتركيب جمل إنجليزية واقعية كلمة بكلمة بسهولة وثقة."
            "fr" -> "Assemblez des phrases complètes mot à mot pour des situations réelles."
            "de" -> "Setze Wörter Schritt für Schritt zu vollständigen Alltagssätzen zusammen."
            else -> ""
        }
        return Pair(en, native)
    }

    fun resolveStageBadge(langCode: String): String {
        return "STAGE 06"
    }

    fun resolveDifficultyLabel(difficulty: SentenceDifficulty, langCode: String): String {
        return when (difficulty) {
            SentenceDifficulty.EASY -> when (langCode) {
                "bn" -> "সহজ"
                "hi" -> "सरल"
                "es" -> "Fácil"
                "ar" -> "سهل"
                "fr" -> "Facile"
                "de" -> "Leicht"
                else -> "Easy"
            }
            SentenceDifficulty.MEDIUM -> when (langCode) {
                "bn" -> "মাঝারি"
                "hi" -> "मध्यम"
                "es" -> "Medio"
                "ar" -> "متوسط"
                "fr" -> "Moyen"
                "de" -> "Mittel"
                else -> "Medium"
            }
            SentenceDifficulty.HARD -> when (langCode) {
                "bn" -> "কঠিন"
                "hi" -> "कठिन"
                "es" -> "Difícil"
                "ar" -> "متقدم"
                "fr" -> "Difficile"
                "de" -> "Schwer"
                else -> "Hard"
            }
            SentenceDifficulty.CHALLENGE -> when (langCode) {
                "bn" -> "মাস্টারি চ্যালেঞ্জ"
                "hi" -> "मास्टरी चुनौती"
                "es" -> "Desafío Maestro"
                "ar" -> "تحدي الإتقان"
                "fr" -> "Défi Maîtrise"
                "de" -> "Meister-Challenge"
                else -> "Mastery Challenge"
            }
        }
    }

    fun resolveNativeChallengeHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "আপনার মাতৃভাষার চ্যালেঞ্জ"
            "hi" -> "मातृभाषा चुनौती"
            "es" -> "Desafío en tu idioma"
            "ar" -> "التحدي بلغتك الأم"
            "fr" -> "Défi dans votre langue"
            "de" -> "Deine muttersprachliche Aufgabe"
            else -> "YOUR NATIVE CHALLENGE"
        }
    }

    fun resolveTransformationBadge(langCode: String): String {
        return when (langCode) {
            "bn" -> "🔄 রূপান্তর চ্যালেঞ্জ"
            "hi" -> "🔄 परिवर्तन चुनौती"
            "es" -> "🔄 Desafío de Transformación"
            "ar" -> "🔄 تحدي التحويل اللغوي"
            "fr" -> "🔄 Défi de Transformation"
            "de" -> "🔄 Umwandlungsaufgabe"
            else -> "🔄 Transformation Challenge"
        }
    }

    fun resolveContextualHintLabel(langCode: String): String {
        return when (langCode) {
            "bn" -> "💡 আপনার শেখা প্যাটার্ন মনে করে বাক্যটি তৈরি করুন"
            "hi" -> "💡 सीखे गए पैटर्न को याद करके वाक्य बनाएं"
            "es" -> "💡 Piensa en el patrón que aprendiste para construir la oración"
            "ar" -> "💡 تذكر النمط الذي تعلمته لتركيب الجملة"
            "fr" -> "💡 Pensez à la structure apprise pour formuler la phrase"
            "de" -> "💡 Nutze das gelernte Satzmuster, um den Satz zu bauen"
            else -> "💡 Think about the pattern you learned to construct the sentence"
        }
    }

    fun resolvePatternBridgeHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "🧩 আপনি যে প্যাটার্নটি শিখেছেন"
            "hi" -> "🧩 सीखा हुआ पैटर्न"
            "es" -> "🧩 PATRÓN APRENDIDO"
            "ar" -> "🧩 النمط الذي تعلمته"
            "fr" -> "🧩 MODÈLE APPRIS"
            "de" -> "🧩 GELERNTES MUSTER"
            else -> "🧩 PATTERN YOU LEARNED"
        }
    }

    fun resolvePatternBridgePrompt(langCode: String): String {
        return when (langCode) {
            "bn" -> "এখন নিচের ওয়ার্ড ব্যাংক ব্যবহার করে নিজের বাক্যটি তৈরি করুন।"
            "hi" -> "अब नीचे दिए गए वर्ड बैंक से अपना वाक्य बनाएं।"
            "es" -> "Ahora construye tu oración usando el banco de palabras."
            "ar" -> "الآن قم ببناء جملتك باستخدام بنك الكلمات أدناه."
            "fr" -> "Construisez maintenant votre phrase à l'aide de la banque de mots."
            "de" -> "Bilde nun deinen eigenen Satz mit der folgenden Wortbank."
            else -> "Now build your own sentence using the word bank below."
        }
    }

    fun resolveVocabBridgeHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "🏷️ সংশ্লিষ্ট শব্দভাণ্ডার"
            "hi" -> "🏷️ संबंधित शब्दावली"
            "es" -> "🏷️ Vocabulario Relacionado"
            "ar" -> "🏷️ المفردات ذات الصلة"
            "fr" -> "🏷️ Vocabulaire Associé"
            "de" -> "🏷️ Relevanter Wortschatz"
            else -> "🏷️ Related Vocabulary"
        }
    }

    fun resolveExpressionBridgeHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "💬 দরকারী অভিব্যক্তি"
            "hi" -> "💬 उपयोगी अभिव्यक्ति"
            "es" -> "💬 Expresión Útil"
            "ar" -> "💬 تعبير مفيد"
            "fr" -> "💬 Expression Utile"
            "de" -> "💬 Nützliche Redewendung"
            else -> "💬 Useful Expression"
        }
    }

    fun resolveWorkspaceTitle(langCode: String): Pair<String, String> {
        val en = "SENTENCE WORKSPACE"
        val native = when (langCode) {
            "bn" -> "বাক্য তৈরির স্থান"
            "hi" -> "वाक्य निर्माण क्षेत्र"
            "es" -> "Espacio de Construcción"
            "ar" -> "مساحة بناء الجملة"
            "fr" -> "Espace de Construction"
            "de" -> "Satzbau-Bereich"
            else -> ""
        }
        return Pair(en, native)
    }

    fun resolveEmptyPlaceholder(langCode: String): Pair<String, String> {
        val en = "Tap words below to build your sentence"
        val native = when (langCode) {
            "bn" -> "নিচের শব্দগুলোতে ট্যাপ করে বাক্য তৈরি করুন"
            "hi" -> "नीचे दिए गए शब्दों पर टैप करके वाक्य बनाएं"
            "es" -> "Toca las palabras de abajo para formar la oración"
            "ar" -> "اضغط على الكلمات بالأسفل لتركيب الجملة"
            "fr" -> "Touchez les mots ci-dessous pour former votre phrase"
            "de" -> "Tippe auf die Wörter unten, um den Satz zu bauen"
            else -> ""
        }
        return Pair(en, native)
    }

    fun resolveWordBankHeader(langCode: String): Pair<String, String> {
        val en = "WORD BANK"
        val native = when (langCode) {
            "bn" -> "ওয়ার্ড ব্যাংক"
            "hi" -> "वर्ड बैंक"
            "es" -> "BANCO DE PALABRAS"
            "ar" -> "بنك الكلمات"
            "fr" -> "BANQUE DE MOTS"
            "de" -> "WORT-SPEICHER"
            else -> ""
        }
        return Pair(en, native)
    }

    fun resolveCheckButtonText(langCode: String): String {
        return when (langCode) {
            "bn" -> "বাক্য পরীক্ষা করুন"
            "hi" -> "वाक्य जांचें"
            "es" -> "COMPROBAR ORACIÓN"
            "ar" -> "تحقق من الجملة"
            "fr" -> "VÉRIFIER LA PHRASE"
            "de" -> "SATZ PRÜFEN"
            else -> "CHECK SENTENCE"
        }
    }

    fun resolveCheckingText(langCode: String): String {
        return when (langCode) {
            "bn" -> "যাচাই করা হচ্ছে..."
            "hi" -> "जांच जारी है..."
            "es" -> "Comprobando..."
            "ar" -> "جارٍ التحقق..."
            "fr" -> "Vérification..."
            "de" -> "Prüfe..."
            else -> "CHECKING..."
        }
    }

    fun resolveClearButtonText(langCode: String): String {
        return when (langCode) {
            "bn" -> "মুছুন"
            "hi" -> "हटाएं"
            "es" -> "Borrar"
            "ar" -> "مسح"
            "fr" -> "Effacer"
            "de" -> "Leeren"
            else -> "Clear"
        }
    }

    fun resolveUndoButtonText(langCode: String): String {
        return when (langCode) {
            "bn" -> "পূর্বাবস্থা"
            "hi" -> "पूर्ववत"
            "es" -> "Deshacer"
            "ar" -> "تراجع"
            "fr" -> "Annuler"
            "de" -> "Rückgängig"
            else -> "Undo"
        }
    }

    fun resolveHintButtonText(langCode: String): String {
        return when (langCode) {
            "bn" -> "ইঙ্গিত"
            "hi" -> "संकेत"
            "es" -> "Pista"
            "ar" -> "تلميح"
            "fr" -> "Indice"
            "de" -> "Hinweis"
            else -> "Hint"
        }
    }

    fun resolveTryAgainText(langCode: String): String {
        return when (langCode) {
            "bn" -> "আবার চেষ্টা করুন"
            "hi" -> "पुनः प्रयास करें"
            "es" -> "Intentar de nuevo"
            "ar" -> "حاول مرة أخرى"
            "fr" -> "Réessayer"
            "de" -> "Nochmal versuchen"
            else -> "Try Again"
        }
    }

    fun resolveShowAnswerText(langCode: String): String {
        return when (langCode) {
            "bn" -> "উত্তর দেখুন"
            "hi" -> "उत्तर देखें"
            "es" -> "Ver respuesta"
            "ar" -> "إظهار الإجابة"
            "fr" -> "Voir la réponse"
            "de" -> "Antwort anzeigen"
            else -> "Show Answer"
        }
    }

    fun resolveNextExerciseText(langCode: String): String {
        return when (langCode) {
            "bn" -> "পরবর্তী বাক্য ➡️"
            "hi" -> "अगला वाक्य ➡️"
            "es" -> "Siguiente Oración ➡️"
            "ar" -> "الجملة التالية ➡️"
            "fr" -> "Phrase Suivante ➡️"
            "de" -> "Nächster Satz ➡️"
            else -> "Next Sentence ➡️"
        }
    }

    fun resolveListenRepeatText(langCode: String): String {
        return when (langCode) {
            "bn" -> "শুনুন ও উচ্চারণ করুন"
            "hi" -> "सुनें और दोहराएं"
            "es" -> "Escuchar y Repetir"
            "ar" -> "استمع وكرر"
            "fr" -> "Écouter et Répéter"
            "de" -> "Hören & Nachsprechen"
            else -> "Listen & Repeat"
        }
    }

    fun resolveWhyThisWorksHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "🧠 বাক্যটি যেভাবে কাজ করে"
            "hi" -> "🧠 यह वाक्य कैसे काम करता है"
            "es" -> "🧠 Por qué funciona esta oración"
            "ar" -> "🧠 لماذا تعمل هذه الجملة"
            "fr" -> "🧠 Pourquoi cette phrase fonctionne"
            "de" -> "🧠 Warum dieser Satz funktioniert"
            else -> "🧠 Why this works"
        }
    }

    fun resolveCompletionHeader(langCode: String): Pair<String, String> {
        val en = "Sentence Building Complete! 🎯"
        val native = when (langCode) {
            "bn" -> "অভিনন্দন! আপনি বাক্য তৈরির সব ধাপ সম্পন্ন করেছেন 🎯"
            "hi" -> "बधाई! आपने वाक्य निर्माण के सभी चरण पूरे कर लिए 🎯"
            "es" -> "¡Felicitaciones! Has completado la construcción de oraciones 🎯"
            "ar" -> "تهانينا! لقد أتقنت بناء جميع الجمل بنجاح 🎯"
            "fr" -> "Félicitations ! Vous avez terminé la construction des phrases 🎯"
            "de" -> "Glückwunsch! Du hast alle Sätze erfolgreich gebaut 🎯"
            else -> ""
        }
        return Pair(en, native)
    }

    fun resolveCompletionSubtitle(langCode: String): Pair<String, String> {
        val en = "You have mastered the natural sentence structures for this real-life scenario."
        val native = when (langCode) {
            "bn" -> "আপনি এই বাস্তব পরিস্থিতির প্রয়োজনীয় সবগুলো বাক্য সাবলীলভাবে তৈরি করতে শিখেছেন।"
            "hi" -> "आपने इस परिस्थिति के सभी आवश्यक वाक्यों को स्वाभाविक रूप से बनाना सीख लिया है।"
            "es" -> "Has dominado las estructuras esenciales de oraciones para este escenario."
            "ar" -> "لقد أتقنت التراكيب الأساسية للتحدث بطلاقة في هذا الموقف."
            "fr" -> "Vous maîtrisez les structures essentielles pour ce scénario réel."
            "de" -> "Du beherrschst nun die wichtigsten Satzstrukturen für diese Alltagssituation."
            else -> ""
        }
        return Pair(en, native)
    }

    fun resolveMasteryAccuracyLabel(langCode: String): String {
        return when (langCode) {
            "bn" -> "প্রথম প্রচেষ্টায় নির্ভুলতা"
            "hi" -> "प्रथम प्रयास सटीकता"
            "es" -> "Precisión en 1.er intento"
            "ar" -> "دقة المحاولة الأولى"
            "fr" -> "Précision 1er essai"
            "de" -> "Erstversuchs-Genauigkeit"
            else -> "1st Attempt Accuracy"
        }
    }

    fun resolveHintsUsedLabel(langCode: String): String {
        return when (langCode) {
            "bn" -> "ব্যবহৃত ইঙ্গিত"
            "hi" -> "प्रयुक्त संकेत"
            "es" -> "Pistas utilizadas"
            "ar" -> "التلميحات المستخدمة"
            "fr" -> "Indices utilisés"
            "de" -> "Genutzte Hinweise"
            else -> "Hints Used"
        }
    }

    fun resolveMasteryScoreLabel(langCode: String): String {
        return when (langCode) {
            "bn" -> "মাস্টারি স্কোর"
            "hi" -> "मास्टरी स्कोर"
            "es" -> "Puntuación de Maestría"
            "ar" -> "درجة الإتقان"
            "fr" -> "Score de Maîtrise"
            "de" -> "Meister-Score"
            else -> "Mastery Score"
        }
    }

    fun resolvePrimaryErrorFocus(tendency: String, langCode: String): String {
        return when (tendency) {
            "WORD_ORDER" -> when (langCode) {
                "bn" -> "শব্দের ক্রম পুনর্বিবেচনা করুন"
                "hi" -> "शब्द क्रम पर ध्यान दें"
                "es" -> "Enfócate en el orden de palabras"
                "ar" -> "ركز على ترتيب الكلمات"
                "fr" -> "Attention à l'ordre des mots"
                "de" -> "Achte auf die Wortstellung"
                else -> "Focus on Word Order"
            }
            "MISSING_WORDS" -> when (langCode) {
                "bn" -> "বাক্যের সব পদ সম্পূর্ণ করুন"
                "hi" -> "वाक्य के सभी पद पूरे करें"
                "es" -> "Completa todos los elementos"
                "ar" -> "أكمل جميع أركان الجملة"
                "fr" -> "Complétez tous les mots requis"
                "de" -> "Vervollständige alle Satzteile"
                else -> "Complete All Key Words"
            }
            "WORD_CHOICE" -> when (langCode) {
                "bn" -> "শব্দ চয়নে মনোযোগ দিন"
                "hi" -> "शब्द चयन पर ध्यान दें"
                "es" -> "Revisa la elección de palabras"
                "ar" -> "انتبه لاختيار الكلمات"
                "fr" -> "Attention au choix des mots"
                "de" -> "Wähle passende Wörter"
                else -> "Word Choice Precision"
            }
            else -> when (langCode) {
                "bn" -> "চমৎকার সামগ্রিক পারফর্মেন্স"
                "hi" -> "शानदार समग्र प्रदर्शन"
                "es" -> "Excelente desempeño general"
                "ar" -> "أداء متميز ومتوازن"
                "fr" -> "Excellente maîtrise générale"
                "de" -> "Hervorragende Gesamtleistung"
                else -> "Balanced Strong Mastery"
            }
        }
    }

    /**
     * Resolves the primary native challenge prompt from exercise hints or fallback.
     */
    fun resolveNativePrompt(exercise: SentenceBuildingExercise, langCode: String): String {
        val hint = exercise.nativeHint[langCode]
            ?: exercise.nativeHint["bn"]
            ?: exercise.nativeHint.values.firstOrNull()

        if (!hint.isNullOrBlank()) {
            return hint
        }

        // Context-aware fallback if nativeHint is not explicitly provided in JSON
        val prompt = exercise.prompt
        return when (langCode) {
            "bn" -> prompt.replace("Construct a polite request for", "অনুরোধ করুন:")
                .replace("Build a sentence requesting", "অনুরোধ করুন:")
                .replace("Construct a request asking to", "অনুরোধ করুন:")
                .ifEmpty { "সঠিক বাক্যটি তৈরি করুন।" }
            "hi" -> prompt.replace("Construct a polite request for", "अनुरोध करें:")
                .replace("Build a sentence requesting", "अनुरोध करें:")
                .ifEmpty { "सही वाक्य बनाएं।" }
            "es" -> prompt.replace("Construct a polite request for", "Solicita educadamente:")
                .ifEmpty { "Construye la oración correcta." }
            "ar" -> prompt.replace("Construct a polite request for", "اطلب بلباقة:")
                .ifEmpty { "قم بتركيب الجملة الصحيحة." }
            "fr" -> prompt.replace("Construct a polite request for", "Demandez poliment :")
                .ifEmpty { "Formez la phrase correcte." }
            "de" -> prompt.replace("Construct a polite request for", "Bitte höflich um:")
                .ifEmpty { "Bilde den richtigen Satz." }
            else -> prompt.ifEmpty { "Construct the correct English sentence." }
        }
    }

    /**
     * Progressive Hint Generator based on hint level (1 to 4).
     */
    fun resolveProgressiveHint(
        hintLevel: Int,
        targetSentence: String,
        patternFormula: String?,
        customHintList: List<String> = emptyList(),
        langCode: String
    ): Pair<String, String> {
        // If custom hint list is provided for this level, prioritize it
        val customHint = customHintList.getOrNull(hintLevel - 1)
        if (!customHint.isNullOrBlank()) {
            val en = "Hint: $customHint"
            val native = when (langCode) {
                "bn" -> "ইঙ্গিত: $customHint"
                "hi" -> "संकेत: $customHint"
                "es" -> "Pista: $customHint"
                "ar" -> "تلميح: $customHint"
                "fr" -> "Indice : $customHint"
                "de" -> "Hinweis: $customHint"
                else -> ""
            }
            return Pair(en, native)
        }

        return when (hintLevel) {
            1 -> {
                val en = "Semantic Hint: Start with the polite opening words before stating what you want."
                val native = when (langCode) {
                    "bn" -> "ইঙ্গিত: মূল বিষয়ের আগে প্রথমে বিনম্র সূচনা শব্দ (যেমন: Could I / Could we) দিয়ে শুরু করুন।"
                    "hi" -> "संकेत: मुख्य बात से पहले विनम्र शुरुआती शब्दों (जैसे: Could I / Could we) से शुरू करें।"
                    "es" -> "Pista: Comienza con la frase de cortesía antes de especificar tu petición."
                    "ar" -> "تلميح: ابدأ بالعبارات اللطيفة قبل تحديد ما تريده."
                    "fr" -> "Indice : Commencez par la formule de politesse avant de formuler votre demande."
                    "de" -> "Hinweis: Beginne mit der Höflichkeitsformel, bevor du dein Anliegen nennst."
                    else -> ""
                }
                Pair(en, native)
            }
            2 -> {
                val formulaText = patternFormula?.ifBlank { "Subject + Verb + Object" } ?: "Subject + Verb + Object"
                val en = "Pattern Hint: Follow the structure: $formulaText"
                val native = when (langCode) {
                    "bn" -> "প্যাটার্ন ইঙ্গিত: বাক্যটির কাঠামো অনুসরণ করুন: $formulaText"
                    "hi" -> "पैटर्न संकेत: इस संरचना का पालन करें: $formulaText"
                    "es" -> "Estructura: Sigue la fórmula: $formulaText"
                    "ar" -> "النمط: اتبع التركيب التالي: $formulaText"
                    "fr" -> "Structure : Suivez le modèle : $formulaText"
                    "de" -> "Satzmuster: Folge der Struktur: $formulaText"
                    else -> ""
                }
                Pair(en, native)
            }
            3 -> {
                val firstWords = targetSentence.split(" ").take(2).joinToString(" ")
                val en = "First Words: The sentence begins with \"$firstWords...\""
                val native = when (langCode) {
                    "bn" -> "প্রথম শব্দ: বাক্যটি শুরু হবে \"$firstWords...\" দিয়ে।"
                    "hi" -> "शुरुआती शब्द: वाक्य \"$firstWords...\" से शुरू होगा।"
                    "es" -> "Primeras palabras: La oración comienza con \"$firstWords...\""
                    "ar" -> "الكلمات الأولى: تبدأ الجملة بـ \"$firstWords...\""
                    "fr" -> "Premiers mots : La phrase commence par « $firstWords... »"
                    "de" -> "Erste Wörter: Der Satz beginnt mit \"$firstWords...\""
                    else -> ""
                }
                Pair(en, native)
            }
            else -> {
                val en = "Full Structure: $targetSentence"
                val native = when (langCode) {
                    "bn" -> "সম্পূর্ণ কাঠামো: $targetSentence"
                    "hi" -> "सम्पूर्ण संरचना: $targetSentence"
                    "es" -> "Estructura completa: $targetSentence"
                    "ar" -> "الجملة الكاملة: $targetSentence"
                    "fr" -> "Structure complète : $targetSentence"
                    "de" -> "Vollständiger Satz: $targetSentence"
                    else -> ""
                }
                Pair(en, native)
            }
        }
    }

    /**
     * Resolves the "X remaining" counter text.
     */
    fun resolveRemainingCount(remaining: Int, langCode: String): String {
        return when (langCode) {
            "bn" -> "$remaining টি বাকি"
            "hi" -> "$remaining शेष"
            "es" -> "$remaining restantes"
            "ar" -> "$remaining متبقية"
            "fr" -> "$remaining restantes"
            "de" -> "$remaining übrig"
            else -> "$remaining remaining"
        }
    }

    /**
     * Resolves the native challenge helper badge ("Think in your language -> Build in English").
     */
    fun resolveNativeChallengeHelper(langCode: String): String {
        return when (langCode) {
            "bn" -> "মাতৃভাষায় চিন্তা করুন ➔ ইংরেজিতে রূপান্তর করুন"
            "hi" -> "अपनी भाषा में सोचें ➔ अंग्रेजी में बनाएं"
            "es" -> "Piensa en tu idioma ➔ Construye en inglés"
            "ar" -> "فكر بلغتك ➔ ابنِ بالإنجليزية"
            "fr" -> "Pensez dans votre langue ➔ Construisez en anglais"
            "de" -> "Denke in deiner Sprache ➔ Baue auf Englisch"
            else -> "Think in your language ➔ Build in English"
        }
    }

    /**
     * Resolves the Answer Revealed badge text for Hint Level 4.
     */
    fun resolveAnswerRevealedBadge(langCode: String): String {
        return when (langCode) {
            "bn" -> "🔓 উত্তর প্রকাশিত"
            "hi" -> "🔓 उत्तर प्रकट हुआ"
            "es" -> "🔓 RESPUESTA REVELADA"
            "ar" -> "🔓 الإجابة مكشوفة"
            "fr" -> "🔓 RÉPONSE RÉVÉLÉE"
            "de" -> "🔓 ANTWORT ENTHÜLLT"
            else -> "🔓 ANSWER REVEALED"
        }
    }

    /**
     * Adaptive toast / feedback when streak scales up.
     */
    fun resolveAdaptiveChallengeIncreased(langCode: String): String {
        return when (langCode) {
            "bn" -> "⚡ চ্যালেঞ্জ বেড়েছে: আপনি নির্ভুলভাবে বাক্য তৈরি করছেন!"
            "hi" -> "⚡ चुनौती बढ़ी: आप सटीक रूप से वाक्य बना रहे हैं!"
            "es" -> "⚡ Desafío aumentado: ¡Estás construyendo con gran precisión!"
            "ar" -> "⚡ زاد التحدي: أنت تبني الجمل بدقة ممتازة!"
            "fr" -> "⚡ Défi augmenté : Vous construisez avec une grande précision !"
            "de" -> "⚡ Herausforderung erhöht: Du baust Sätze sehr präzise!"
            else -> "⚡ Challenge increased: You're building sentences accurately!"
        }
    }

    /**
     * Adaptive toast / feedback when difficulty eases down.
     */
    fun resolveAdaptiveChallengeEasier(langCode: String): String {
        return when (langCode) {
            "bn" -> "🌱 চলুন এটি একটু সহজ করি: সময় নিন ও প্রয়োজনে ইঙ্গিত ব্যবহার করুন।"
            "hi" -> "🌱 आइए इसे थोड़ा आसान बनाएं: समय लें और आवश्यकता पड़ने पर संकेत लें।"
            "es" -> "🌱 Hagámoslo un poco más fácil: tómate tu tiempo y usa una pista si la necesitas."
            "ar" -> "🌱 لنجعل هذا التمرين أسهل قليلاً: خذ وقتك واستخدم تلميحاً عند الحاجة."
            "fr" -> "🌱 Rendons cela un peu plus simple : prenez votre temps et utilisez un indice si besoin."
            "de" -> "🌱 Machen wir es etwas einfacher: Lass dir Zeit und nutze bei Bedarf einen Hinweis."
            else -> "🌱 Let's make this one easier: Take your time and use a hint if needed."
        }
    }

    /**
     * Header for the Mastered Sentence Showcase list.
     */
    fun resolveMasteredSentencesHeader(langCode: String): Pair<String, String> {
        val en = "YOUR MASTERED SENTENCES"
        val native = when (langCode) {
            "bn" -> "আপনার আয়ত্ত করা বাক্যসমূহ"
            "hi" -> "आपके सीखे हुए वाक्य"
            "es" -> "Tus Oraciones Dominadas"
            "ar" -> "الجمل التي أتقنتها"
            "fr" -> "Vos Phrases Maîtrisées"
            "de" -> "Deine gemeisterten Sätze"
            else -> ""
        }
        return Pair(en, native)
    }

    /**
     * Repeat aloud prompt text for the post-success speaking bridge.
     */
    fun resolveRepeatAloudPrompt(langCode: String): String {
        return when (langCode) {
            "bn" -> "উচ্চস্বরে বলুন ও জড়তা কাটান 🗣️"
            "hi" -> "ज़ोर से बोलें और अभ्यास करें 🗣️"
            "es" -> "Repite en voz alta 🗣️"
            "ar" -> "كرر بصوت عالٍ 🗣️"
            "fr" -> "Répétez à voix haute 🗣️"
            "de" -> "Sprich laut nach 🗣️"
            else -> "Repeat it aloud 🗣️"
        }
    }

    /**
     * Header for diagnostic feedback ("WHAT NEEDS FIXING?").
     */
    fun resolveErrorDiagnosisTitle(langCode: String): String {
        return when (langCode) {
            "bn" -> "কী সংশোধন করতে হবে? 🔍"
            "hi" -> "क्या सुधारना है? 🔍"
            "es" -> "¿QUÉ NECESITA CORREGIRSE? 🔍"
            "ar" -> "ما الذي يحتاج إلى تصحيح؟ 🔍"
            "fr" -> "QUE FAUT-IL CORRIGER ? 🔍"
            "de" -> "WAS MUSS KORRIGIERT WERDEN? 🔍"
            else -> "WHAT NEEDS FIXING? 🔍"
        }
    }

    /**
     * Detailed diagnostic error header based on error category.
     */
    fun resolveErrorDiagnosisTitle(errorType: String, langCode: String): String {
        return when (errorType.uppercase()) {
            "WRONG_ORDER" -> when (langCode) {
                "bn" -> "শব্দের ক্রম ঠিক নেই ↔"
                "hi" -> "शब्दों का क्रम सही नहीं है ↔"
                "es" -> "ORDEN DE PALABRAS INCORRECTO ↔"
                "ar" -> "ترتيب الكلمات غير صحيح ↔"
                "fr" -> "ORDRE DES MOTS INCORRECT ↔"
                "de" -> "WORTREIHENFOLGE PRÜFEN ↔"
                else -> "CHECK THE WORD ORDER ↔"
            }
            "MISSING_WORD" -> when (langCode) {
                "bn" -> "কিছু শব্দ বাদ পড়েছে 🧩"
                "hi" -> "कुछ शब्द छूट गए हैं 🧩"
                "es" -> "FALTAN PALABRAS 🧩"
                "ar" -> "كلمات مفقودة 🧩"
                "fr" -> "MOTS MANQUANTS 🧩"
                "de" -> "FEHLENDE WÖRTER 🧩"
                else -> "MISSING WORDS 🧩"
            }
            "EXTRA_WORD" -> when (langCode) {
                "bn" -> "অতিরিক্ত শব্দ রয়েছে ✂️"
                "hi" -> "अतिरिक्त शब्द हैं ✂️"
                "es" -> "PALABRAS DE MÁS ✂️"
                "ar" -> "كلمات زائدة ✂️"
                "fr" -> "MOTS EN TROP ✂️"
                "de" -> "ÜBERFLÜSSIGE WÖRTER ✂️"
                else -> "EXTRA WORDS ✂️"
            }
            "WRONG_WORD" -> when (langCode) {
                "bn" -> "ভুল শব্দ নির্বাচন 🔍"
                "hi" -> "गलत शब्द चयन 🔍"
                "es" -> "PALABRA INCORRECTA 🔍"
                "ar" -> "كلمة غير صحيحة 🔍"
                "fr" -> "MOT INCORRECT 🔍"
                "de" -> "FALSCHES WORT 🔍"
                else -> "WRONG WORD CHOICE 🔍"
            }
            else -> resolveErrorDiagnosisTitle(langCode)
        }
    }

    /**
     * Accessibility: Add word action description.
     */
    fun resolveAccessibleAddWord(word: String, langCode: String): String {
        return when (langCode) {
            "bn" -> "শব্দ যোগ করুন $word"
            "hi" -> "शब्द जोड़ें $word"
            "es" -> "Agregar palabra $word"
            "ar" -> "إضافة الكلمة $word"
            "fr" -> "Ajouter le mot $word"
            "de" -> "Wort hinzufügen $word"
            else -> "Add word $word"
        }
    }

    /**
     * Accessibility: Remove word action description.
     */
    fun resolveAccessibleRemoveWord(word: String, langCode: String): String {
        return when (langCode) {
            "bn" -> "শব্দ সরান $word"
            "hi" -> "शब्द हटाएं $word"
            "es" -> "Quitar palabra $word"
            "ar" -> "إزالة الكلمة $word"
            "fr" -> "Retirer le mot $word"
            "de" -> "Wort entfernen $word"
            else -> "Remove word $word"
        }
    }

    /**
     * Accessibility: Exercise progress description.
     */
    fun resolveAccessibleExerciseProgress(current: Int, total: Int, langCode: String): String {
        return when (langCode) {
            "bn" -> "অনুশীলনী $current এর $total"
            "hi" -> "अभ्यास $current का $total"
            "es" -> "Ejercicio $current de $total"
            "ar" -> "التمرين $current من $total"
            "fr" -> "Exercice $current sur $total"
            "de" -> "Übung $current von $total"
            else -> "Exercise $current of $total"
        }
    }

    /**
     * Accessibility: Play pronunciation description.
     */
    fun resolveAccessiblePlayPronunciation(langCode: String): String {
        return when (langCode) {
            "bn" -> "উচ্চারণ শুনুন"
            "hi" -> "उच्चारण सुनें"
            "es" -> "Reproducir pronunciación"
            "ar" -> "استمع إلى النطق"
            "fr" -> "Écouter la prononciation"
            "de" -> "Aussprache abspielen"
            else -> "Play pronunciation"
        }
    }
}

