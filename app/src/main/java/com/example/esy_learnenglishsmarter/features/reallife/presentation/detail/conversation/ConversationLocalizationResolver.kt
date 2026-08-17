package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationAdaptiveModifier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationMasteryRank
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueDifficulty
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueEvaluationType
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTone
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ResponseQualityTier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioDialogue

/**
 * High-quality multi-language localization resolver for Section 07 Conversation Studio (Phase 2).
 * Supports Bengali (bn), Hindi (hi), Spanish (es), Arabic (ar), French (fr), German (de) with English fallback.
 */
object ConversationLocalizationResolver {

    fun resolveHeroTitle(langCode: String): Pair<String, String> {
        val titleEn = "CONVERSATION RESPONSE STUDIO"
        val titleNative = when (langCode) {
            "bn" -> "বাস্তব কথোপকথন অনুশীলন স্টুডিও"
            "hi" -> "वास्तविक वार्तालाप अभ्यास स्टूडियो"
            "es" -> "Estudio de Conversación en Vivo"
            "ar" -> "استوديو المحادثة التفاعلية الحية"
            "fr" -> "Studio de Conversation en Situation Réelle"
            "de" -> "Praxis-Konversationsstudio"
            else -> "Real-Life Conversation Studio"
        }
        return Pair(titleEn, titleNative)
    }

    fun resolveHeroSubtitle(scenario: RealLifeScenarioDomain, langCode: String): Pair<String, String> {
        val subEn = "Listen to what people say and respond naturally with confidence."
        val subNative = when (langCode) {
            "bn" -> "পরিস্থিতি অনুযায়ী অপরপক্ষের কথা শুনুন এবং স্বাভাবিক ইংরেজিতে সাবলীল উত্তর দিন।"
            "hi" -> "स्थिति के अनुसार दूसरे व्यक्ति की बात सुनें और स्वाभाविक अंग्रेजी में आत्मविश्वास से उत्तर दें।"
            "es" -> "Escucha lo que dicen y responde con naturalidad y confianza en inglés."
            "ar" -> "استمع إلى ما يقوله الآخرون وأجب بثقة وطلاقة باللغة الإنجليزية."
            "fr" -> "Écoutez attentivement et répondez en anglais avec naturel et assurance."
            "de" -> "Hören Sie zu und antworten Sie auf Englisch natürlich und souverän."
            else -> subEn
        }
        return Pair(subEn, subNative)
    }

    fun resolveStageBadge(langCode: String): String {
        return when (langCode) {
            "bn" -> "ধাপ ০৭ • কথোপকথন স্টুডিও 🎭"
            "hi" -> "चरण 07 • वार्तालाप स्टूडियो 🎭"
            "es" -> "ETAPA 07 • ESTUDIO DE CONVERSACIÓN 🎭"
            "ar" -> "المرحلة 07 • استوديو المحادثة 🎭"
            "fr" -> "ÉTAPE 07 • STUDIO DE CONVERSATION 🎭"
            "de" -> "STUFE 07 • KONVERSATIONSSTUDIO 🎭"
            else -> "STAGE 07 • CONVERSATION STUDIO 🎭"
        }
    }

    fun resolveDialogueProgress(current: Int, total: Int, langCode: String): String {
        val paddedCurrent = current.toString().padStart(2, '0')
        val paddedTotal = total.toString().padStart(2, '0')
        return when (langCode) {
            "bn" -> "কথোপকথন $paddedCurrent / $paddedTotal"
            "hi" -> "संवाद $paddedCurrent / $paddedTotal"
            "es" -> "Diálogo $paddedCurrent / $paddedTotal"
            "ar" -> "محادثة $paddedCurrent / $paddedTotal"
            "fr" -> "Dialogue $paddedCurrent / $paddedTotal"
            "de" -> "Dialog $paddedCurrent / $paddedTotal"
            else -> "Dialogue $paddedCurrent / $paddedTotal"
        }
    }

    fun resolveRemainingCount(remaining: Int, langCode: String): String {
        return when (langCode) {
            "bn" -> "$remaining টি বাকি"
            "hi" -> "$remaining शेष"
            "es" -> "$remaining restantes"
            "ar" -> "$remaining متبقي"
            "fr" -> "$remaining restant(s)"
            "de" -> "$remaining übrig"
            else -> "$remaining remaining"
        }
    }

    fun resolveOtherPersonHeader(speakerName: String, langCode: String): String {
        return when (langCode) {
            "bn" -> "অপর ব্যক্তি ($speakerName)"
            "hi" -> "अन्य व्यक्ति ($speakerName)"
            "es" -> "La otra persona ($speakerName)"
            "ar" -> "الطرف الآخر ($speakerName)"
            "fr" -> "L'interlocuteur ($speakerName)"
            "de" -> "Ihr Gegenüber ($speakerName)"
            else -> "OTHER PERSON ($speakerName)"
        }
    }

    fun resolveYourIdeaHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "আপনার উদ্দেশ্য ও চিন্তা 🎯"
            "hi" -> "आपका विचार और उद्देश्य 🎯"
            "es" -> "TU IDEA Y OBJETIVO 🎯"
            "ar" -> "فكرتك وهدفك 🎯"
            "fr" -> "VOTRE IDÉE ET OBJECTIF 🎯"
            "de" -> "IHRE INTENTION & IDEE 🎯"
            else -> "YOUR IDEA 🎯"
        }
    }

    fun resolveNativeChallengeHelper(langCode: String): String {
        return when (langCode) {
            "bn" -> "মাতৃভাষায় চিন্তা করুন ➔ ইংরেজিতে স্বাভাবিক উত্তর বেছে নিন"
            "hi" -> "अपनी भाषा में सोचें ➔ अंग्रेजी में स्वाभाविक उत्तर चुनें"
            "es" -> "Piensa en tu idioma ➔ Elige la respuesta natural en inglés"
            "ar" -> "فكر بلغتك الأم ➔ اختر الرد الطبيعي بالإنجليزية"
            "fr" -> "Pensez dans votre langue ➔ Choisissez la réponse naturelle en anglais"
            "de" -> "In der Muttersprache denken ➔ Natürliche Antwort auf Englisch wählen"
            else -> "Think in your language ➔ Choose a natural English response"
        }
    }

    fun resolveChooseResponseHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "স্বাভাবিক উত্তরটি নির্বাচন করুন"
            "hi" -> "एक स्वाभाविक उत्तर चुनें"
            "es" -> "Elige una respuesta natural"
            "ar" -> "اختر رداً طبيعياً ومناسباً"
            "fr" -> "Choisissez une réponse naturelle"
            "de" -> "Wählen Sie eine natürliche Antwort"
            else -> "Choose a natural response"
        }
    }

    fun resolveWhyThisWorksHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "কেন এটি সঠিক ও কার্যকর? 💡"
            "hi" -> "यह क्यों प्रभावी और सही है? 💡"
            "es" -> "¿Por qué funciona esta respuesta? 💡"
            "ar" -> "لماذا يعتبر هذا الرد مناسباً؟ 💡"
            "fr" -> "Pourquoi cette réponse fonctionne ? 💡"
            "de" -> "Warum diese Antwort passend ist 💡"
            else -> "WHY THIS WORKS 💡"
        }
    }

    fun resolvePatternBridgeHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "🧩 আপনি যে প্যাটার্নটি শিখেছেন"
            "hi" -> "🧩 पैटर्न जो आपने सीखा है"
            "es" -> "🧩 PATRÓN QUE APRENDISTE"
            "ar" -> "🧩 النمط اللغوي الذي تعلمته"
            "fr" -> "🧩 STRUCTURE QUE VOUS AVEZ APPRISE"
            "de" -> "🧩 GELERNTE SATZSTRUKTUR"
            else -> "🧩 FROM YOUR PATTERN LAB"
        }
    }

    fun resolveVocabularyBridgeHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "📚 পরিচিত দরকারি শব্দাবলি"
            "hi" -> "📚 उपयोगी शब्द जो आप जानते हैं"
            "es" -> "📚 PALABRAS QUE YA CONOCES"
            "ar" -> "📚 كلمات مفيدة تعلمتها سابقاً"
            "fr" -> "📚 MOTS CLÉS DE VOTRE VOCABULAIRE"
            "de" -> "📚 WICHTIGER WORTSCHATZ"
            else -> "📚 WORDS YOU KNOW"
        }
    }

    fun resolveExpressionBridgeHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "💬 প্রয়োজনীয় বাক্যবন্ধ ও প্রকাশভঙ্গি"
            "hi" -> "💬 उपयोगी वाक्यांश और अभिव्यक्तियाँ"
            "es" -> "💬 EXPRESIONES ÚTILES"
            "ar" -> "💬 تعبيرات وعبارات شائعة مفيدة"
            "fr" -> "💬 EXPRESSIONS UTILES"
            "de" -> "💬 NÜTZLICHE REDEWENDUNGEN"
            else -> "💬 USEFUL EXPRESSION"
        }
    }

    fun resolveSentenceBuilderBridgeHeader(langCode: String): String {
        return when (langCode) {
            "bn" -> "🔤 বাক্য গঠন দক্ষতা"
            "hi" -> "🔤 वाक्य निर्माण कौशल"
            "es" -> "🔤 CONSTRUCCIÓN DE ORACIONES"
            "ar" -> "🔤 مهارة تركيب الجمل"
            "fr" -> "🔤 CONSTRUCTION DE PHRASE"
            "de" -> "🔤 SATZBAU-KOMPETENZ"
            else -> "🔤 SENTENCE BUILDER"
        }
    }

    fun resolveListenButtonLabel(langCode: String): String {
        return when (langCode) {
            "bn" -> "শুনুন 🔊"
            "hi" -> "सुनें 🔊"
            "es" -> "Escuchar 🔊"
            "ar" -> "استمع 🔊"
            "fr" -> "Écouter 🔊"
            "de" -> "Anhören 🔊"
            else -> "Listen 🔊"
        }
    }

    fun resolveListenAndRepeatLabel(langCode: String): String {
        return when (langCode) {
            "bn" -> "শুনুন ও মুখে বলুন 🗣️"
            "hi" -> "सुनें और दोहराएं 🗣️"
            "es" -> "Escuchar y repetir 🗣️"
            "ar" -> "استمع وردد بصوت مسموع 🗣️"
            "fr" -> "Écouter et répéter 🗣️"
            "de" -> "Anhören & nachsprechen 🗣️"
            else -> "Listen & Repeat 🗣️"
        }
    }

    fun resolveRepeatAloudPrompt(langCode: String): String {
        return when (langCode) {
            "bn" -> "উচ্চস্বরে বাক্যটি কয়েকবার বলুন এবং কথা বলার জড়তা দূর করুন!"
            "hi" -> "वाक्य को जोर से बोलें और बोलने की झिझक दूर करें!"
            "es" -> "¡Repite la frase en voz alta para ganar fluidez!"
            "ar" -> "ردد الجملة بصوت عالٍ لبناء طلاقة لسانك!"
            "fr" -> "Répétez la phrase à voix haute pour développer votre fluidité !"
            "de" -> "Sprechen Sie den Satz laut nach, um Sprachgefühl zu entwickeln!"
            else -> "Say it aloud to build speaking confidence!"
        }
    }

    fun resolveContinueConversationLabel(langCode: String): String {
        return when (langCode) {
            "bn" -> "কথোপকথন চালিয়ে যান ➔"
            "hi" -> "वार्तालाप जारी रखें ➔"
            "es" -> "Continuar conversación ➔"
            "ar" -> "متابعة المحادثة ➔"
            "fr" -> "Continuer la conversation ➔"
            "de" -> "Gespräch fortsetzen ➔"
            else -> "Continue Conversation ➔"
        }
    }

    fun resolveNextDialogueLabel(langCode: String): String {
        return when (langCode) {
            "bn" -> "পরবর্তী কথোপকথন ➔"
            "hi" -> "अगला संवाद ➔"
            "es" -> "Siguiente diálogo ➔"
            "ar" -> "المحادثة التالية ➔"
            "fr" -> "Dialogue suivant ➔"
            "de" -> "Nächster Dialog ➔"
            else -> "Next Dialogue ➔"
        }
    }

    fun resolveConversationCompleteTitle(langCode: String): String {
        return when (langCode) {
            "bn" -> "🎉 কথোপকথন সফলভাবে সম্পন্ন!"
            "hi" -> "🎉 संवाद सफलतापूर्वक संपन्न!"
            "es" -> "🎉 ¡Conversación Completada!"
            "ar" -> "🎉 اكتملت المحادثة بنجاح!"
            "fr" -> "🎉 Conversation Terminée avec Succès !"
            "de" -> "🎉 Gespräch erfolgreich abgeschlossen!"
            else -> "🎉 CONVERSATION COMPLETE!"
        }
    }

    // --- Progressive Hint Localizations ---
    fun resolveHintButtonLabel(currentLevel: Int, maxLevel: Int = 4, langCode: String): String {
        return if (currentLevel == 0) {
            when (langCode) {
                "bn" -> "💡 ইঙ্গিত নিন (1/$maxLevel)"
                "hi" -> "💡 संकेत प्राप्त करें (1/$maxLevel)"
                "es" -> "💡 Pedir Pista (1/$maxLevel)"
                "ar" -> "💡 طلب تلميح (1/$maxLevel)"
                "fr" -> "💡 Indice (1/$maxLevel)"
                "de" -> "💡 Hinweis anzeigen (1/$maxLevel)"
                else -> "💡 Hint (1/$maxLevel)"
            }
        } else {
            when (langCode) {
                "bn" -> "💡 আরও ইঙ্গিত ($currentLevel/$maxLevel)"
                "hi" -> "💡 और संकेत ($currentLevel/$maxLevel)"
                "es" -> "💡 Siguiente Pista ($currentLevel/$maxLevel)"
                "ar" -> "💡 تلميح تالٍ ($currentLevel/$maxLevel)"
                "fr" -> "💡 Prochain Indice ($currentLevel/$maxLevel)"
                "de" -> "💡 Weiterer Hinweis ($currentLevel/$maxLevel)"
                else -> "💡 Next Hint ($currentLevel/$maxLevel)"
            }
        }
    }

    fun resolveHintLevelHeader(level: Int, langCode: String): String {
        return when (level) {
            1 -> when (langCode) {
                "bn" -> "💡 স্তর ১: উদ্দেশ্যটি চিন্তা করুন"
                "hi" -> "💡 स्तर 1: अपने उद्देश्य पर विचार करें"
                "es" -> "💡 Nivel 1: Reflexiona tu intención"
                "ar" -> "💡 المستوى 1: تأمل في هدفك التواصلي"
                "fr" -> "💡 Niveau 1: Réfléchissez à votre intention"
                "de" -> "💡 Stufe 1: Absicht bedenken"
                else -> "💡 Level 1: Reflect on your goal"
            }
            2 -> when (langCode) {
                "bn" -> "🧩 স্তর ২: যোগাযোগের ধরণ শনাক্তকরণ"
                "hi" -> "🧩 स्तर 2: संचार के प्रकार की पहचान"
                "es" -> "🧩 Nivel 2: Identifica la función"
                "ar" -> "🧩 المستوى 2: تحديد الوظيفة اللغوية"
                "fr" -> "🧩 Niveau 2: Identifiez la fonction"
                "de" -> "🧩 Stufe 2: Sprachliche Funktion"
                else -> "🧩 Level 2: Identify communication type"
            }
            3 -> when (langCode) {
                "bn" -> "🔎 স্তর ৩: সাহায্যকারী বাক্যাংশ সূচনা"
                "hi" -> "🔎 स्तर 3: वाक्य की शुरुआत"
                "es" -> "🔎 Nivel 3: Frase inicial útil"
                "ar" -> "🔎 المستوى 3: بداية العبارة المفيدة"
                "fr" -> "🔎 Niveau 3: Début de phrase utile"
                "de" -> "🔎 Stufe 3: Satzanfang"
                else -> "🔎 Level 3: Phrase starter"
            }
            4 -> when (langCode) {
                "bn" -> "🎯 স্তর ৪: আদর্শ উত্তর প্রকাশ"
                "hi" -> "🎯 स्तर 4: आदर्श उत्तर देखें"
                "es" -> "🎯 Nivel 4: Respuesta modelo revelada"
                "ar" -> "🎯 المستوى 4: كشف النموذج المثالي"
                "fr" -> "🎯 Niveau 4: Modèle de réponse révélé"
                "de" -> "🎯 Stufe 4: Musterantwort aufgedeckt"
                else -> "🎯 Level 4: Model response revealed"
            }
            else -> ""
        }
    }

    // --- Adaptive Modifier Localizations ---
    fun resolveAdaptiveNudge(modifier: ConversationAdaptiveModifier, langCode: String): String? {
        return when (modifier) {
            ConversationAdaptiveModifier.CHALLENGE_BOOST -> when (langCode) {
                "bn" -> "⚡ দারুণ পারফরম্যান্স! একটু কঠিন কথোপকথনের জন্য প্রস্তুত তো?"
                "hi" -> "⚡ उत्कृष्ट प्रदर्शन! थोड़ी अधिक चुनौतीपूर्ण बातचीत के लिए तैयार?"
                "es" -> "⚡ ¡Excelente racha! ¿Listo para un reto más avanzado?"
                "ar" -> "⚡ أداء متميز! هل أنت مستعد لتحدٍ محادثة أكثر تقدماً؟"
                "fr" -> "⚡ Excellente progression ! Prêt pour un dialogue plus avancé ?"
                "de" -> "⚡ Tolle Leistung! Bereit für etwas mehr Herausforderung?"
                else -> "⚡ Great momentum! Ready for a little more challenge?"
            }
            ConversationAdaptiveModifier.SUPPORT_CONFIDENCE -> when (langCode) {
                "bn" -> "🌱 ধীরেসুস্থে সহজ বাক্য দিয়ে আত্মবিশ্বাস বাড়িয়ে নিন।"
                "hi" -> "🌱 आराम से सरल वाक्यों के साथ आत्मविश्वास बढ़ाएं।"
                "es" -> "🌱 Vamos con calma para reforzar tu confianza."
                "ar" -> "🌱 دعنا نتمهل ونبني ثقتك خطوة بخطوة."
                "fr" -> "🌱 Prenons le temps de consolider votre confiance."
                "de" -> "🌱 Lassen Sie uns Schritt für Schritt Selbstvertrauen aufbauen."
                else -> "🌱 Let's slow it down and build confidence."
            }
            ConversationAdaptiveModifier.STANDARD -> null
        }
    }

    fun resolveMasteryRankTitle(rank: ConversationMasteryRank, langCode: String): String {
        return when (rank) {
            ConversationMasteryRank.GETTING_STARTED -> when (langCode) {
                "bn" -> "🌱 প্রাথমিক পর্যায়"
                "hi" -> "🌱 प्रारंभिक स्तर"
                "es" -> "🌱 Iniciando"
                "ar" -> "🌱 البداية"
                "fr" -> "🌱 Débutant"
                "de" -> "🌱 Einstieg"
                else -> "🌱 Getting Started"
            }
            ConversationMasteryRank.BUILDING_CONFIDENCE -> when (langCode) {
                "bn" -> "🧩 আত্মবিশ্বাস গঠন"
                "hi" -> "🧩 आत्मविश्वास निर्माण"
                "es" -> "🧩 Construyendo Confianza"
                "ar" -> "🧩 بناء الثقة"
                "fr" -> "🧩 Prise de Confiance"
                "de" -> "🧩 Vertrauensaufbau"
                else -> "🧩 Building Confidence"
            }
            ConversationMasteryRank.STRONG_COMMUNICATOR -> when (langCode) {
                "bn" -> "⚡ দক্ষ বক্তা"
                "hi" -> "⚡ कुशल वक्ता"
                "es" -> "⚡ Buen Comunicador"
                "ar" -> "⚡ متحدث متمكن"
                "fr" -> "⚡ Bon Communicateur"
                "de" -> "⚡ Starker Sprecher"
                else -> "⚡ Strong Communicator"
            }
            ConversationMasteryRank.CONVERSATION_MASTERY -> when (langCode) {
                "bn" -> "⭐ কথোপকথনে পারদর্শী"
                "hi" -> "⭐ बातचीत में दक्ष"
                "es" -> "⭐ Dominio de Conversación"
                "ar" -> "⭐ إتقان المحادثة"
                "fr" -> "⭐ Maîtrise de la Conversation"
                "de" -> "⭐ Konversationsprofi"
                else -> "⭐ Conversation Mastery"
            }
            ConversationMasteryRank.REAL_LIFE_COMMUNICATOR -> when (langCode) {
                "bn" -> "🏆 বাস্তব জীবনের সাবলীল বক্তা"
                "hi" -> "🏆 वास्तविक जीवन के निपुण वक्ता"
                "es" -> "🏆 Comunicador Real y Fluido"
                "ar" -> "🏆 متحدث بارع في الحياة الواقعية"
                "fr" -> "🏆 Communicateur de la Vie Réelle"
                "de" -> "🏆 Alltags-Sprachmeister"
                else -> "🏆 Real-Life Communicator"
            }
        }
    }

    fun resolveEvaluationFeedback(type: DialogueEvaluationType, tone: DialogueTone, langCode: String): Pair<String, String> {
        val title = when (type) {
            DialogueEvaluationType.BEST_NATURAL -> when (langCode) {
                "bn" -> "অত্যন্ত চমৎকার ও স্বাভাবিক উত্তর! 🌿"
                "hi" -> "बहुत बढ़िया और स्वाभाविक उत्तर! 🌿"
                "es" -> "¡Excelente respuesta natural! 🌿"
                "ar" -> "إجابة ممتازة وطبيعية جداً! 🌿"
                "fr" -> "Excellente réponse naturelle ! 🌿"
                "de" -> "Ausgezeichnete, natürliche Antwort! 🌿"
                else -> "Excellent & Natural Response! 🌿"
            }
            DialogueEvaluationType.GOOD_ACCEPTABLE -> when (langCode) {
                "bn" -> "ভালো উত্তর! ✓"
                "hi" -> "अच्छा उत्तर! ✓"
                "es" -> "Buena opción ✓"
                "ar" -> "خيار جيد ومقبول ✓"
                "fr" -> "Bonne option ✓"
                "de" -> "Gute Antwort ✓"
                else -> "Good Choice ✓"
            }
            DialogueEvaluationType.TOO_DIRECT -> when (langCode) {
                "bn" -> "একটু বেশি সোজাসাপ্টা / কর্কশ শোনাতে পারে ⚠️"
                "hi" -> "थोड़ा अधिक सीधा/रूखा लग सकता है ⚠️"
                "es" -> "Un poco demasiado directo ⚠️"
                "ar" -> "مباشر أكثر من اللازم ⚠️"
                "fr" -> "Un peu trop direct ⚠️"
                "de" -> "Etwas zu direkt formuliert ⚠️"
                else -> "A little too direct ⚠️"
            }
            DialogueEvaluationType.WRONG_INTENT -> when (langCode) {
                "bn" -> "উদ্দেশ্য মিলছে না 💡"
                "hi" -> "उद्देश्य मेल नहीं खा रहा है 💡"
                "es" -> "Intención diferente 💡"
                "ar" -> "النية والهدف مختلفان 💡"
                "fr" -> "Intention différente 💡"
                "de" -> "Andere Absicht 💡"
                else -> "Different Intention 💡"
            }
            DialogueEvaluationType.CONTEXTUALLY_INAPPROPRIATE -> when (langCode) {
                "bn" -> "এই পরিস্থিতির জন্য মানানসই নয় 🔎"
                "hi" -> "इस स्थिति के लिए उपयुक्त नहीं 🔎"
                "es" -> "No encaja en esta situación 🔎"
                "ar" -> "غير مناسب لهذا الموقف 🔎"
                "fr" -> "Pas adapté à cette situation 🔎"
                "de" -> "In dieser Situation unpassend 🔎"
                else -> "Not the best fit here 🔎"
            }
        }

        val subtitle = when (type) {
            DialogueEvaluationType.BEST_NATURAL -> when (langCode) {
                "bn" -> "এই পরিস্থিতিতে নেটিভ স্পিকাররা এভাবেই বিনয়ী ও স্বাভাবিকভাবে কথা বলেন।"
                "hi" -> "इस स्थिति में स्थानीय लोग इसी तरह विनम्रता और सहजता से बात करते हैं।"
                "es" -> "Los hablantes nativos usan esta fórmula para sonar educados y naturales."
                "ar" -> "المتحدثون الأصليون يستخدمون هذا الأسلوب ليكونوا مهذبين وطبيعيين."
                "fr" -> "C'est ainsi que les locuteurs natifs s'expriment avec politesse et naturel."
                "de" -> "So drücken sich Muttersprachler höflich und natürlich aus."
                else -> "Native speakers use this phrasing to sound polite and natural."
            }
            DialogueEvaluationType.GOOD_ACCEPTABLE -> when (langCode) {
                "bn" -> "বাক্যটি ব্যাকরণগতভাবে সঠিক এবং বক্তব্য বোঝাবে, তবে আরও মার্জিত বিকল্প রয়েছে।"
                "hi" -> "यह व्याकरण की दृष्टि से सही है, लेकिन अधिक विनम्र विकल्प भी मौजूद हैं।"
                "es" -> "Se entiende bien, aunque existe una opción ligeramente más natural."
                "ar" -> "المعنى مفهوم وصحيح، لكن هناك خيار أكثر تهذيباً وطلاقة."
                "fr" -> "La phrase est correcte, même s'il existe une option encore plus polie."
                "de" -> "Verständlich und korrekt, aber es gibt noch natürlichere Formulierungen."
                else -> "Understandable and correct, though a slightly more natural phrasing exists."
            }
            DialogueEvaluationType.TOO_DIRECT -> when (langCode) {
                "bn" -> "অর্থ বোঝা গেলেও এটি শুনতে কিছুটা রুক্ষ বা আদেশসূচক মনে হতে পারে। সর্বদা বিনয়ী মডাল ব্যবহার করুন।"
                "hi" -> "अर्थ समझ में आता है लेकिन यह थोड़ा कठोर लग सकता है। विनम्र शब्दों का प्रयोग करें।"
                "es" -> "Aunque se entiende, puede sonar descortés. Usa fórmulas de cortesía."
                "ar" -> "رغم وضوح المعنى، إلا أنه قد يبدو فجاً. يفضل استخدام عبارات مهذبة دائماً."
                "fr" -> "Bien que compréhensible, cela peut sembler impoli. Privilégiez les formules de politesse."
                "de" -> "Zwar verständlich, klingt aber fordernd. Nutzen Sie höfliche Formeln."
                else -> "Meaning is clear, but this can sound blunt or demanding. Prefer polite modal phrasing."
            }
            DialogueEvaluationType.WRONG_INTENT -> when (langCode) {
                "bn" -> "বাক্যটি সঠিক ইংরেজি হলেও অপর ব্যক্তি যা জানতে চেয়েছে বা আপনি যা বলতে চান তার সাথে মেলে না।"
                "hi" -> "वाक्य सही है लेकिन यह वह उत्तर नहीं है जो स्थिति में आवश्यक है।"
                "es" -> "La frase es gramaticalmente correcta, pero no responde a la situación."
                "ar" -> "الجملة صحيحة قواعدياً، لكنها لا تطابق ما يريد الطرف الآخر معرفته."
                "fr" -> "La phrase est correcte mais ne correspond pas à ce qui est demandé."
                "de" -> "Grammatikalisch korrekt, antwortet aber nicht auf die eigentliche Frage."
                else -> "Grammatically sound, but does not address what was asked or intended."
            }
            DialogueEvaluationType.CONTEXTUALLY_INAPPROPRIATE -> when (langCode) {
                "bn" -> "এই বাস্তব পরিস্থিতিতে এমন বাক্য ব্যবহার বিভ্রান্তি তৈরি করতে পারে।"
                "hi" -> "इस वास्तविक स्थिति में ऐसा वाक्य भ्रम पैदा कर सकता है।"
                "es" -> "Usar esta frase en este contexto específico puede causar confusión."
                "ar" -> "استخدام هذه الجملة في هذا السياق قد يسبب سوء فهم."
                "fr" -> "Cette phrase n'est pas adaptée à ce contexte précis."
                "de" -> "Diese Formulierung passt nicht zum geschilderten Kontext."
                else -> "Using this sentence in this specific context could cause confusion."
            }
        }

        return Pair(title, subtitle)
    }

    // --- Accessibility Helpers ---
    fun resolveAccessibleSpeakerTurn(speakerName: String, message: String): String {
        return "$speakerName says: $message"
    }

    fun resolveAccessibleResponseOption(index: Int, text: String, isSelected: Boolean): String {
        val selectedStatus = if (isSelected) "selected" else "not selected"
        return "Option $index: $text, $selectedStatus"
    }

    fun resolveAccessiblePlayAudio(text: String): String {
        return "Listen to pronunciation: $text"
    }
}
