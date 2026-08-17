package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns

import androidx.compose.ui.graphics.vector.ImageVector
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioSentencePattern

data class PatternSegment(
    val text: String,
    val isFixed: Boolean,
    val slotName: String? = null,
    val slotIcon: ImageVector? = null,
    val slotEmoji: String? = null
)

data class PatternAnatomyChunkUiModel(
    val id: String = "",
    val text: String,
    val isFixed: Boolean,
    val roleEn: String,
    val roleNative: String = "",
    val roleTag: String = "SLOT",
    val slotEmoji: String? = null,
    val explanationNative: String = "",
    val matchedSentenceChunk: String = ""
) {
    val hasNativeRole: Boolean get() = roleNative.isNotBlank() && !roleNative.equals(roleEn, ignoreCase = true)
    val hasNativeExplanation: Boolean get() = explanationNative.isNotBlank()
}

data class PatternSlotReplacementUiModel(
    val label: String,
    val emoji: String
)

data class PatternVariationItemUiModel(
    val id: String,
    val textEn: String,
    val textNative: String = "",
    val audioUrl: String? = null
) {
    val hasNativeText: Boolean get() = textNative.isNotBlank() && !textNative.equals(textEn, ignoreCase = true)
}

data class PatternItemUiModel(
    val id: String,
    val formula: String,
    val segments: List<PatternSegment>,
    val anatomyChunks: List<PatternAnatomyChunkUiModel>,
    val slotReplacements: List<PatternSlotReplacementUiModel>,
    val whyItWorksEn: String,
    val whyItWorksNative: String,
    val intentEn: String,
    val intentNative: String,
    val explanationEn: String,
    val explanationNative: String,
    val primarySentenceEn: String,
    val primarySentenceNative: String,
    val variations: List<PatternVariationItemUiModel>,
    val categoryKey: String,
    val categoryTitleEn: String,
    val categoryTitleNative: String,
    val slotVisualEmoji: String,
    val isExplored: Boolean = false
) {
    val hasNativeIntent: Boolean get() = intentNative.isNotBlank() && !intentNative.equals(intentEn, ignoreCase = true)
    val hasNativeExplanation: Boolean get() = explanationNative.isNotBlank() && !explanationNative.equals(explanationEn, ignoreCase = true)
    val hasNativeSentence: Boolean get() = primarySentenceNative.isNotBlank() && !primarySentenceNative.equals(primarySentenceEn, ignoreCase = true)
    val hasMultipleVariations: Boolean get() = variations.size > 1
    val hasAnatomy: Boolean get() = anatomyChunks.isNotEmpty()
    val hasWhyItWorks: Boolean get() = whyItWorksEn.isNotBlank()
    val hasNativeWhyItWorks: Boolean get() = whyItWorksNative.isNotBlank() && !whyItWorksNative.equals(whyItWorksEn, ignoreCase = true)

    /**
     * Resolves the matching character range in [primarySentenceEn] for interactive highlighting.
     */
    fun findHighlightRange(chunk: PatternAnatomyChunkUiModel): IntRange? {
        if (chunk.matchedSentenceChunk.isNotBlank()) {
            val idx = primarySentenceEn.indexOf(chunk.matchedSentenceChunk, ignoreCase = true)
            if (idx >= 0) return idx until (idx + chunk.matchedSentenceChunk.length)
        }
        val cleanChunk = chunk.text.removeSurrounding("[", "]").trim()
        if (cleanChunk.isNotBlank()) {
            val idx = primarySentenceEn.indexOf(cleanChunk, ignoreCase = true)
            if (idx >= 0) return idx until (idx + cleanChunk.length)
        }
        return null
    }
}

data class PatternCategoryTabUiModel(
    val key: String,
    val titleEn: String,
    val titleNative: String = "",
    val count: Int,
    val emoji: String
) {
    val hasNativeTitle: Boolean get() = titleNative.isNotBlank() && !titleNative.equals(titleEn, ignoreCase = true)
}

data class RealLifePatternUiModel(
    val scenarioId: String,
    val heroTitleEn: String,
    val heroTitleNative: String,
    val heroSubtitleEn: String,
    val heroSubtitleNative: String,
    val scenarioLocation: String,
    val rememberTakeawayEn: String,
    val rememberTakeawayNative: String,
    val totalCount: Int,
    val exploredCount: Int,
    val categories: List<PatternCategoryTabUiModel>,
    val patterns: List<PatternItemUiModel>,
    val visualConfig: PatternVisualConfig,
    val nativeLanguageCode: String = "bn"
) {
    val hasNativeHeroTitle: Boolean get() = heroTitleNative.isNotBlank() && !heroTitleNative.equals(heroTitleEn, ignoreCase = true)
    val hasNativeHeroSubtitle: Boolean get() = heroSubtitleNative.isNotBlank() && !heroSubtitleNative.equals(heroSubtitleEn, ignoreCase = true)
    val hasNativeTakeaway: Boolean get() = rememberTakeawayNative.isNotBlank() && !rememberTakeawayNative.equals(rememberTakeawayEn, ignoreCase = true)
    val isSearchRecommended: Boolean get() = totalCount >= 10

    companion object {
        fun parseFormulaSegments(formula: String): List<PatternSegment> {
            if (formula.isBlank()) return emptyList()

            // Split by '+' delimiter if present, or parse brackets
            val chunks = if (formula.contains("+")) {
                formula.split("+").map { it.trim() }.filter { it.isNotBlank() }
            } else {
                listOf(formula.trim())
            }

            return chunks.map { rawChunk ->
                if (rawChunk.startsWith("[") && rawChunk.endsWith("]")) {
                    val slotName = rawChunk.removeSurrounding("[", "]").trim()
                    val (icon, emoji) = PatternVisualConfig.resolveSlotVisual(slotName)
                    PatternSegment(
                        text = rawChunk,
                        isFixed = false,
                        slotName = slotName,
                        slotIcon = icon,
                        slotEmoji = emoji
                    )
                } else if (rawChunk.contains("[") && rawChunk.contains("]")) {
                    // Extract slot inside text
                    val start = rawChunk.indexOf("[")
                    val end = rawChunk.indexOf("]")
                    val slotName = rawChunk.substring(start + 1, end).trim()
                    val (icon, emoji) = PatternVisualConfig.resolveSlotVisual(slotName)
                    PatternSegment(
                        text = rawChunk,
                        isFixed = false,
                        slotName = slotName,
                        slotIcon = icon,
                        slotEmoji = emoji
                    )
                } else {
                    PatternSegment(
                        text = rawChunk,
                        isFixed = true
                    )
                }
            }
        }

        fun buildAnatomyChunks(
            formula: String,
            primarySentenceEn: String,
            langCode: String
        ): List<PatternAnatomyChunkUiModel> {
            val segments = parseFormulaSegments(formula)
            if (segments.isEmpty() || primarySentenceEn.isBlank()) return emptyList()

            val chunks = mutableListOf<PatternAnatomyChunkUiModel>()

            // Derive roles based on fixed vs variable
            segments.forEachIndexed { index, segment ->
                if (segment.isFixed) {
                    val fixedText = segment.text.replace("/", "or").trim()
                    val (roleEn, roleTag) = when {
                        fixedText.contains("Could", ignoreCase = true) || fixedText.contains("Would", ignoreCase = true) -> Pair("Polite Request Frame", "REQUEST")
                        fixedText.contains("I'd like", ignoreCase = true) || fixedText.contains("I would like", ignoreCase = true) -> Pair("Polite Order Frame", "ORDER")
                        fixedText.contains("Do you have", ignoreCase = true) -> Pair("Availability Inquiry Frame", "INQUIRY")
                        fixedText.contains("Which", ignoreCase = true) || fixedText.contains("Where", ignoreCase = true) -> Pair("Question Frame", "QUESTION")
                        fixedText.contains("please", ignoreCase = true) -> Pair("Courtesy Tag", "COURTESY")
                        else -> Pair("Fixed Sentence Frame", "FIXED")
                    }

                    val roleNative = when (langCode) {
                        "bn" -> when (roleTag) {
                            "REQUEST" -> "বিনম্র অনুরোধের কাঠামো"
                            "ORDER" -> "ভদ্রভাবে চাওয়ার কাঠামো"
                            "INQUIRY" -> "পাওয়ার তথ্য জানতে"
                            "QUESTION" -> "প্রশ্ন করার কাঠামো"
                            "COURTESY" -> "শিষ্টাচার বজায় রাখতে"
                            else -> "অপরিবর্তনীয় মূল অংশ"
                        }
                        "hi" -> when (roleTag) {
                            "REQUEST" -> "विनम्र अनुरोध संरचना"
                            "ORDER" -> "पसंद बताने का ढांचा"
                            "INQUIRY" -> "उपलब्धता पूछने का ढांचा"
                            "QUESTION" -> "प्रश्न पूछने का ढांचा"
                            "COURTESY" -> "शिष्टता सूचक शब्द"
                            else -> "स्थिर वाक्य ढांचा"
                        }
                        "es" -> when (roleTag) {
                            "REQUEST" -> "Estructura de petición"
                            "ORDER" -> "Estructura para ordenar"
                            "COURTESY" -> "Palabra de cortesía"
                            else -> "Parte fija"
                        }
                        "ar" -> when (roleTag) {
                            "REQUEST" -> "هيكل الطلب المهذب"
                            "ORDER" -> "هيكل التفضيل والطلب"
                            "COURTESY" -> "عبارة اللباقة"
                            else -> "الجزء الثابت"
                        }
                        "fr" -> when (roleTag) {
                            "REQUEST" -> "Formule de politesse"
                            "ORDER" -> "Formule de commande"
                            "COURTESY" -> "Mot de courtoisie"
                            else -> "Partie fixe"
                        }
                        "de" -> when (roleTag) {
                            "REQUEST" -> "Höfliche Bitte"
                            "ORDER" -> "Bestellstruktur"
                            "COURTESY" -> "Höflichkeitsformel"
                            else -> "Fester Satzteil"
                        }
                        else -> ""
                    }

                    val explanationNative = when (langCode) {
                        "bn" -> if (roleTag == "COURTESY") "কথাকে আরও নম্র করতে ব্যবহৃত হয়" else "এই অংশটি অপরিবর্তিত থাকবে"
                        "hi" -> if (roleTag == "COURTESY") "बात को अधिक विनम्र बनाता है" else "यह भाग हमेशा स्थिर रहेगा"
                        "es" -> if (roleTag == "COURTESY") "Añade cortesía y naturalidad" else "Esta parte permanece fija"
                        "ar" -> if (roleTag == "COURTESY") "تضيف لباقة واحتراماً للحديث" else "هذا الجزء يبقى ثابتاً"
                        "fr" -> if (roleTag == "COURTESY") "Rend la phrase plus polie" else "Cette partie reste fixe"
                        "de" -> if (roleTag == "COURTESY") "Macht den Satz höflicher" else "Dieser Teil bleibt fest"
                        else -> ""
                    }

                    val (emoji, _, _) = PatternVisualConfig.resolveAnatomyRoleVisual(roleEn, isFixed = true)

                    // Find matched segment in sentence
                    val matchedWords = findMatchingWords(primarySentenceEn, fixedText)

                    chunks.add(
                        PatternAnatomyChunkUiModel(
                            id = "chunk_$index",
                            text = fixedText,
                            isFixed = true,
                            roleEn = roleEn,
                            roleNative = roleNative,
                            roleTag = roleTag,
                            slotEmoji = emoji,
                            explanationNative = explanationNative,
                            matchedSentenceChunk = matchedWords
                        )
                    )
                } else {
                    // Variable Slot
                    val slotName = segment.slotName ?: "Slot"
                    val roleEn = "Changeable Slot [$slotName]"

                    val roleNative = when (langCode) {
                        "bn" -> "পরিবর্তনযোগ্য অংশ [$slotName]"
                        "hi" -> "परिवर्तनीय भाग [$slotName]"
                        "es" -> "Parte variable [$slotName]"
                        "ar" -> "الخانة القابلة للتغيير [$slotName]"
                        "fr" -> "Élément variable [$slotName]"
                        "de" -> "Variabler Baustein [$slotName]"
                        else -> ""
                    }

                    val explanationNative = when (langCode) {
                        "bn" -> "প্রয়োজন অনুযায়ী এই অংশে নতুন শব্দ বসান"
                        "hi" -> "अपनी आवश्यकतानुसार यहाँ शब्द बदलें"
                        "es" -> "Cambia esta parte según lo que necesites"
                        "ar" -> "غيّر هذه الكلمة حسب الموقف والطلب"
                        "fr" -> "Remplacez ce mot selon vos besoins"
                        "de" -> "Passe diesen Baustein deiner Situation an"
                        else -> ""
                    }

                    val emoji = segment.slotEmoji ?: "🧩"

                    chunks.add(
                        PatternAnatomyChunkUiModel(
                            id = "chunk_$index",
                            text = "[${segment.slotName}]",
                            isFixed = false,
                            roleEn = roleEn,
                            roleNative = roleNative,
                            roleTag = "SLOT",
                            slotEmoji = emoji,
                            explanationNative = explanationNative,
                            matchedSentenceChunk = ""
                        )
                    )
                }
            }

            return chunks
        }

        private fun findMatchingWords(sentence: String, fixedText: String): String {
            if (sentence.contains(fixedText, ignoreCase = true)) return fixedText
            val words = fixedText.split(" ", "/", "or").map { it.trim() }.filter { it.length > 1 }
            for (word in words) {
                if (sentence.contains(word, ignoreCase = true)) return word
            }
            return ""
        }

        fun from(
            scenario: RealLifeScenarioDomain,
            nativeLanguageCode: String = "bn",
            exploredIds: Set<String> = emptySet()
        ): RealLifePatternUiModel {
            val content = scenario.content
            val intro = content.situationIntro
            val rawPatterns = content.sentencePatterns

            val visualConfig = PatternVisualConfig.resolve(
                iconName = scenario.iconName,
                category = scenario.category,
                location = intro.location
            )

            val (heroTitleEn, heroTitleNative) = PatternLocalizationResolver.resolveHeroTitle(nativeLanguageCode)
            val (heroSubtitleEn, heroSubtitleNative) = PatternLocalizationResolver.resolveHeroSubtitle(scenario, nativeLanguageCode)
            val (takeawayEn, takeawayNative) = PatternLocalizationResolver.resolveRememberTakeaway(nativeLanguageCode)

            val mappedPatterns = rawPatterns.mapIndexed { index, pattern ->
                val categoryKey = PatternLocalizationResolver.deriveCategory(pattern.patternFormula, pattern.usageExplanation)
                val categoryTitleEn = categoryKey
                val categoryTitleNative = PatternLocalizationResolver.resolveCategoryTitle(categoryKey, nativeLanguageCode)
                val segments = parseFormulaSegments(pattern.patternFormula)
                val (intentEn, intentNative) = PatternLocalizationResolver.deriveIntent(
                    pattern.patternFormula,
                    pattern.usageExplanation,
                    nativeLanguageCode
                )
                val primaryExample = pattern.examples.firstOrNull()
                val primarySentenceEn = primaryExample?.textEn ?: pattern.patternFormula
                val primarySentenceNative = when (nativeLanguageCode) {
                    "bn" -> primaryExample?.textBn ?: primaryExample?.translations?.get("bn") ?: ""
                    else -> primaryExample?.translations?.get(nativeLanguageCode) ?: primaryExample?.textBn ?: ""
                }

                val anatomyChunks = buildAnatomyChunks(pattern.patternFormula, primarySentenceEn, nativeLanguageCode)

                val variations = pattern.examples.mapIndexed { vIdx, ex ->
                    val vNative = when (nativeLanguageCode) {
                        "bn" -> ex.textBn.ifBlank { ex.translations["bn"] ?: "" }
                        else -> ex.translations[nativeLanguageCode] ?: ex.textBn
                    }
                    PatternVariationItemUiModel(
                        id = "${scenario.id}_p${index}_v${vIdx}",
                        textEn = ex.textEn,
                        textNative = vNative,
                        audioUrl = null
                    )
                }

                val slotReplacements = extractSlotReplacements(pattern.patternFormula, pattern.examples)
                val (whyWorksEn, whyWorksNative) = extractWhyItWorks(pattern.usageExplanation, nativeLanguageCode)

                val slotEmoji = segments.firstOrNull { !it.isFixed }?.slotEmoji ?: "🧩"

                PatternItemUiModel(
                    id = "${scenario.id}_pattern_$index",
                    formula = pattern.patternFormula,
                    segments = segments,
                    anatomyChunks = anatomyChunks,
                    slotReplacements = slotReplacements,
                    whyItWorksEn = whyWorksEn,
                    whyItWorksNative = whyWorksNative,
                    intentEn = intentEn,
                    intentNative = intentNative,
                    explanationEn = pattern.usageExplanation,
                    explanationNative = PatternLocalizationResolver.resolveCategoryTitle(categoryKey, nativeLanguageCode),
                    primarySentenceEn = primarySentenceEn,
                    primarySentenceNative = primarySentenceNative,
                    variations = variations,
                    categoryKey = categoryKey,
                    categoryTitleEn = categoryTitleEn,
                    categoryTitleNative = categoryTitleNative,
                    slotVisualEmoji = slotEmoji,
                    isExplored = exploredIds.contains("${scenario.id}_pattern_$index")
                )
            }

            // Categories aggregation
            val categoriesMap = mutableMapOf<String, Int>()
            mappedPatterns.forEach { p ->
                categoriesMap[p.categoryKey] = (categoriesMap[p.categoryKey] ?: 0) + 1
            }

            val categoryTabs = mutableListOf<PatternCategoryTabUiModel>()
            categoryTabs.add(
                PatternCategoryTabUiModel(
                    key = "ALL",
                    titleEn = "All Patterns",
                    titleNative = PatternLocalizationResolver.resolveCategoryTitle("ALL", nativeLanguageCode),
                    count = mappedPatterns.size,
                    emoji = "✨"
                )
            )

            categoriesMap.forEach { (key, count) ->
                val emoji = when {
                    key.contains("Request", ignoreCase = true) -> "🙏"
                    key.contains("Order", ignoreCase = true) -> "🍽️"
                    key.contains("Question", ignoreCase = true) -> "❓"
                    key.contains("Problem", ignoreCase = true) -> "⚠️"
                    else -> "🧩"
                }
                categoryTabs.add(
                    PatternCategoryTabUiModel(
                        key = key,
                        titleEn = key,
                        titleNative = PatternLocalizationResolver.resolveCategoryTitle(key, nativeLanguageCode),
                        count = count,
                        emoji = emoji
                    )
                )
            }

            return RealLifePatternUiModel(
                scenarioId = scenario.id,
                heroTitleEn = heroTitleEn,
                heroTitleNative = heroTitleNative,
                heroSubtitleEn = heroSubtitleEn,
                heroSubtitleNative = heroSubtitleNative,
                scenarioLocation = intro.location,
                rememberTakeawayEn = takeawayEn,
                rememberTakeawayNative = takeawayNative,
                totalCount = mappedPatterns.size,
                exploredCount = exploredIds.size,
                categories = categoryTabs,
                patterns = mappedPatterns,
                visualConfig = visualConfig,
                nativeLanguageCode = nativeLanguageCode
            )
        }

        private fun extractSlotReplacements(
            formula: String,
            examples: List<com.example.esy_learnenglishsmarter.features.reallife.domain.model.TranslationItem>
        ): List<PatternSlotReplacementUiModel> {
            val list = mutableListOf<PatternSlotReplacementUiModel>()
            if (formula.contains("[Dish", ignoreCase = true) || formula.contains("[Food", ignoreCase = true)) {
                list.add(PatternSlotReplacementUiModel("the grilled salmon", "🐟"))
                list.add(PatternSlotReplacementUiModel("a Margherita pizza", "🍕"))
                list.add(PatternSlotReplacementUiModel("the house steak", "🥩"))
                list.add(PatternSlotReplacementUiModel("a chicken sandwich", "🥪"))
            } else if (formula.contains("[Item", ignoreCase = true) || formula.contains("[Drink", ignoreCase = true)) {
                list.add(PatternSlotReplacementUiModel("a glass of water", "💧"))
                list.add(PatternSlotReplacementUiModel("the menu", "📜"))
                list.add(PatternSlotReplacementUiModel("the bill / check", "🧾"))
                list.add(PatternSlotReplacementUiModel("some extra napkins", "🧻"))
            } else if (formula.contains("[Place", ignoreCase = true) || formula.contains("[Destination", ignoreCase = true)) {
                list.add(PatternSlotReplacementUiModel("the airport", "✈️"))
                list.add(PatternSlotReplacementUiModel("downtown station", "🚆"))
                list.add(PatternSlotReplacementUiModel("the hotel lobby", "🏨"))
            } else {
                examples.take(3).forEach { ex ->
                    val short = ex.textEn.take(20)
                    list.add(PatternSlotReplacementUiModel(short, "⚡"))
                }
            }
            return list
        }

        private fun extractWhyItWorks(usage: String, langCode: String): Pair<String, String> {
            val en = if (usage.isNotBlank()) usage else "This pattern structure creates a natural, polite English tone."
            val native = when (langCode) {
                "bn" -> "এই বাক্য গঠনটি ইংরেজি কথোপকথনে অত্যন্ত স্বাভাবিক ও মার্জিত প্রভাব তৈরি করে।"
                "hi" -> "यह वाक्य संरचना बातचीत में स्वाभाविक और विनम्र प्रभाव पैदा करती है।"
                "es" -> "Esta estructura crea un tono natural y educado en la conversación en inglés."
                "ar" -> "يمنحك هذا النمط أسلوباً طبيعياً ولبقاً في التحدث بالإنجليزية."
                "fr" -> "Cette structure apporte un ton naturel et poli à vos conversations."
                "de" -> "Diese Struktur verleiht deinen Sätzen einen natürlichen und höflichen Ton."
                else -> ""
            }
            return Pair(en, native)
        }
    }
}
