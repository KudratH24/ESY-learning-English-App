package com.example.esy_learnenglishsmarter.features.reallife.patterns

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioReviewSummary
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioSentencePattern
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SituationIntro
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.TranslationItem
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.PatternLocalizationResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.PatternVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.RealLifePatternUiModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifePatternBilingualTest {

    private fun createTestScenario(
        id: String = "scenario_restaurant",
        title: String = "How to Speak English at a Restaurant",
        category: String = "Dining & Social",
        location: String = "Cozy Italian Bistro",
        patterns: List<ScenarioSentencePattern> = listOf(
            ScenarioSentencePattern(
                patternFormula = "Could I / we have + [Item] + please?",
                usageExplanation = "The core polite pattern for requesting seating, menus, items, or the bill.",
                examples = listOf(
                    TranslationItem(
                        textEn = "Could we have a table for four, please?",
                        textBn = "দয়া করে চারজনের জন্য একটি টেবিল দেওয়া যাবে?",
                        translations = mapOf(
                            "bn" to "দয়া করে চারজনের জন্য একটি টেবিল দেওয়া যাবে?",
                            "hi" to "क्या चार लोगों के लिए टेबल मिल सकती है?",
                            "es" to "¿Podríamos tener una mesa para cuatro, por favor?",
                            "ar" to "هل يمكننا الحصول على طاولة لأربعة أشخاص، من فضلك؟",
                            "fr" to "Pourrions-nous avoir une table pour quatre, s'il vous plaît ?",
                            "de" to "Könnten wir bitte einen Tisch für vier haben?"
                        )
                    ),
                    TranslationItem(
                        textEn = "Could I have the check, please?",
                        textBn = "বিলটা পাওয়া যাবে, দয়া করে?",
                        translations = mapOf(
                            "bn" to "বিলটা পাওয়া যাবে, দয়া করে?",
                            "hi" to "क्या मुझे बिल मिल सकता है, कृपया?",
                            "es" to "¿Podría traerme la cuenta, por favor?",
                            "ar" to "هل يمكنني الحصول على الفاتورة، من فضلك؟",
                            "fr" to "Puis-je avoir l'addition, s'il vous plaît ?",
                            "de" to "Könnte ich bitte die Rechnung haben?"
                        )
                    )
                )
            ),
            ScenarioSentencePattern(
                patternFormula = "I'd like + [Dish / Drink] + please.",
                usageExplanation = "Natural, polite formula for placing food and drink orders.",
                examples = listOf(
                    TranslationItem(
                        textEn = "I'd like the grilled salmon with a side salad, please.",
                        textBn = "আমি সাইড সালাডসহ গ্রিল্ড স্যামন নিতে চাই।",
                        translations = mapOf(
                            "bn" to "আমি সাইড সালাডসহ গ্রিল্ড স্যামন নিতে চাই।",
                            "hi" to "मैं साइड सलाद के साथ ग्रिल्ड साल्मन लेना चाहूँगा।",
                            "es" to "Me gustaría el salmón a la parrilla con ensalada, por favor.",
                            "ar" to "أود السلمون المشوي مع سلطة جانبية، من فضلك.",
                            "fr" to "Je voudrais le saumon grillé avec une salade accompagnement.",
                            "de" to "Ich hätte gerne den gegrillten Lachs mit Beilagensalat."
                        )
                    )
                )
            )
        )
    ): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = id,
            title = title,
            subtitle = "Master dining patterns in English",
            category = category,
            difficulty = "Intermediate",
            estimatedMinutes = 20,
            iconName = id.replace("scenario_", ""),
            sortOrder = 1,
            content = RealLifeScenarioContent(
                situationIntro = SituationIntro(
                    title = title,
                    location = location,
                    description = "You are dining out at a restaurant.",
                    communicationGoals = listOf("Build patterns"),
                    culturalTips = listOf("Tipping is customary.")
                ),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = emptyList(),
                usefulExpressions = emptyList(),
                sentencePatterns = patterns,
                sentenceBuildingExercises = emptyList(),
                miniDialogues = emptyList(),
                listeningSpeakingExercises = emptyList(),
                multipleChoiceQuestions = emptyList(),
                fillInTheBlankQuestions = emptyList(),
                arrangeSentenceQuestions = emptyList(),
                realLifeResponseExercises = emptyList(),
                mistakeCorrections = emptyList(),
                reviewSummary = ScenarioReviewSummary(
                    keyTakeaways = emptyList(),
                    essentialVocabularyRecap = emptyList(),
                    topExpressionsRecap = emptyList()
                ),
                completionRewardXp = 50
            )
        )
    }

    @Test
    fun testRestaurantBengaliPatternsMapping() {
        val scenario = createTestScenario()
        val uiModel = RealLifePatternUiModel.from(scenario, "bn")

        // 1. Hero bilingual assertions
        assertEquals("SENTENCE PATTERN LAB", uiModel.heroTitleEn)
        assertEquals("বাক্য তৈরির সহজ প্যাটার্ন ল্যাব", uiModel.heroTitleNative)
        assertTrue(uiModel.hasNativeHeroTitle)

        // 2. Count assertions
        assertEquals(2, uiModel.totalCount)
        assertEquals(2, uiModel.patterns.size)

        // 3. Pattern 1 (Could I / we have + [Item] + please?) assertions
        val pat1 = uiModel.patterns[0]
        assertEquals("Could I / we have + [Item] + please?", pat1.formula)
        assertEquals(3, pat1.segments.size)
        assertTrue(pat1.segments[0].isFixed)
        assertFalse(pat1.segments[1].isFixed)
        assertEquals("Item", pat1.segments[1].slotName)
        assertTrue(pat1.segments[2].isFixed)

        assertEquals("Could we have a table for four, please?", pat1.primarySentenceEn)
        assertEquals("দয়া করে চারজনের জন্য একটি টেবিল দেওয়া যাবে?", pat1.primarySentenceNative)
        assertTrue(pat1.hasNativeSentence)
        assertEquals(2, pat1.variations.size)

        // Sentence Anatomy assertions
        assertTrue(pat1.hasAnatomy)
        assertEquals(3, pat1.anatomyChunks.size)
        assertTrue(pat1.anatomyChunks[0].isFixed)
        assertEquals("Polite Request Frame", pat1.anatomyChunks[0].roleEn)
        assertEquals("বিনম্র অনুরোধের কাঠামো", pat1.anatomyChunks[0].roleNative)
        assertFalse(pat1.anatomyChunks[1].isFixed)
        assertEquals("[Item]", pat1.anatomyChunks[1].text)
        assertEquals("পরিবর্তনযোগ্য অংশ [Item]", pat1.anatomyChunks[1].roleNative)

        // Slot replacements assertions
        assertTrue(pat1.slotReplacements.isNotEmpty())

        // Why it works micro explanation assertions
        assertTrue(pat1.hasWhyItWorks)
        assertTrue(pat1.whyItWorksEn.isNotBlank())
        assertTrue(pat1.whyItWorksNative.isNotBlank())

        // 4. Pattern 2 (I'd like + [Dish / Drink] + please.) assertions
        val pat2 = uiModel.patterns[1]
        assertEquals("I'd like + [Dish / Drink] + please.", pat2.formula)
        assertEquals("Dish / Drink", pat2.segments[1].slotName)
        assertEquals("🍽️", pat2.segments[1].slotEmoji)

        // 5. Category Tabs assertions
        assertTrue(uiModel.categories.isNotEmpty())
        assertEquals("ALL", uiModel.categories[0].key)
        assertEquals(2, uiModel.categories[0].count)

        // 6. Takeaway assertion
        assertTrue(uiModel.hasNativeTakeaway)
        assertTrue(uiModel.rememberTakeawayNative.contains("প্যাটার্ন"))
    }

    @Test
    fun testAirportHindiPatternsMapping() {
        val scenario = createTestScenario(
            id = "scenario_airport",
            title = "How to Speak English at an Airport",
            category = "Travel & Flight",
            location = "Terminal 3",
            patterns = listOf(
                ScenarioSentencePattern(
                    patternFormula = "Which gate does the flight to + [Destination] + depart from?",
                    usageExplanation = "Formula for inquiring about departure gates.",
                    examples = listOf(
                        TranslationItem(
                            textEn = "Which gate does the flight to New York depart from?",
                            translations = mapOf("hi" to "न्यूयॉर्क जाने वाली फ्लाइट किस गेट से जाएगी?")
                        )
                    )
                )
            )
        )
        val uiModel = RealLifePatternUiModel.from(scenario, "hi")

        assertEquals("वाक्य निर्माण पैटर्न लैब", uiModel.heroTitleNative)
        assertEquals("✈️", uiModel.visualConfig.primaryEmoji)
        assertEquals("Destination", uiModel.patterns[0].segments[1].slotName)
        assertEquals("📍", uiModel.patterns[0].segments[1].slotEmoji)

        // Hindi Anatomy assertions
        val pat = uiModel.patterns[0]
        assertTrue(pat.hasAnatomy)
        assertEquals("परिवर्तनीय भाग [Destination]", pat.anatomyChunks[1].roleNative)
    }

    @Test
    fun testHotelSpanishPatternsMapping() {
        val scenario = createTestScenario(
            id = "scenario_hotel",
            title = "How to Speak English at a Hotel",
            category = "Hospitality",
            location = "Grand Palace Hotel",
            patterns = listOf(
                ScenarioSentencePattern(
                    patternFormula = "Is + [Amenity] + included in my reservation?",
                    usageExplanation = "Formula for confirming hotel inclusions.",
                    examples = listOf(
                        TranslationItem(
                            textEn = "Is breakfast included in my reservation?",
                            translations = mapOf("es" to "¿El desayuno está incluido en mi reserva?")
                        )
                    )
                )
            )
        )
        val uiModel = RealLifePatternUiModel.from(scenario, "es")

        assertEquals("Laboratorio de Patrones", uiModel.heroTitleNative)
        assertEquals("🏨", uiModel.visualConfig.primaryEmoji)
        assertEquals("Amenity", uiModel.patterns[0].segments[1].slotName)
        assertTrue(uiModel.patterns[0].hasAnatomy)
        assertEquals("Parte variable [Amenity]", uiModel.patterns[0].anatomyChunks[1].roleNative)
    }

    @Test
    fun testDoctorArabicPatternsMapping() {
        val scenario = createTestScenario(
            id = "scenario_doctor",
            title = "How to Speak English at a Doctor's Clinic",
            category = "Healthcare",
            location = "Central Clinic",
            patterns = listOf(
                ScenarioSentencePattern(
                    patternFormula = "I have been experiencing + [Symptom] + for + [Duration]",
                    usageExplanation = "Formula for explaining health issues.",
                    examples = listOf(
                        TranslationItem(
                            textEn = "I have been experiencing chest pain for two days.",
                            translations = mapOf("ar" to "أعاني من ألم في الصدر منذ يومين.")
                        )
                    )
                )
            )
        )
        val uiModel = RealLifePatternUiModel.from(scenario, "ar")

        assertEquals("مختبر أنماط الجمل الإنجليزية", uiModel.heroTitleNative)
        assertEquals("🩺", uiModel.visualConfig.primaryEmoji)
        assertTrue(uiModel.patterns[0].hasAnatomy)
        assertEquals("الخانة القابلة للتغيير [Symptom]", uiModel.patterns[0].anatomyChunks[1].roleNative)
    }

    @Test
    fun testBankGermanPatternsMapping() {
        val scenario = createTestScenario(
            id = "scenario_bank",
            title = "How to Speak English at a Bank",
            category = "Finance",
            location = "Financial District",
            patterns = listOf(
                ScenarioSentencePattern(
                    patternFormula = "I would like to + [Banking Action] + please.",
                    usageExplanation = "Formula for initiating bank counter requests.",
                    examples = listOf(
                        TranslationItem(
                            textEn = "I would like to deposit a check, please.",
                            translations = mapOf("de" to "Ich möchte bitte einen Scheck einzahlen.")
                        )
                    )
                )
            )
        )
        val uiModel = RealLifePatternUiModel.from(scenario, "de")

        assertEquals("Satzmuster-Labor", uiModel.heroTitleNative)
        assertEquals("🏦", uiModel.visualConfig.primaryEmoji)
        assertTrue(uiModel.patterns[0].hasAnatomy)
        assertEquals("Variabler Baustein [Banking Action]", uiModel.patterns[0].anatomyChunks[1].roleNative)
    }

    @Test
    fun testEnglishOnlyFallback() {
        val scenario = createTestScenario()
        val uiModel = RealLifePatternUiModel.from(scenario, "en")

        assertFalse(uiModel.hasNativeHeroTitle)
        assertFalse(uiModel.hasNativeHeroSubtitle)
        assertFalse(uiModel.hasNativeTakeaway)
        assertFalse(uiModel.patterns[0].anatomyChunks[0].hasNativeRole)
    }

    @Test
    fun testFormulaSegmentParser() {
        // Multi-slot formula
        val multiSlot = "I would like to share + [Suggestion] + regarding + [Topic]"
        val segments = RealLifePatternUiModel.parseFormulaSegments(multiSlot)
        assertEquals(4, segments.size)
        assertTrue(segments[0].isFixed)
        assertFalse(segments[1].isFixed)
        assertEquals("Suggestion", segments[1].slotName)
        assertTrue(segments[2].isFixed)
        assertFalse(segments[3].isFixed)
        assertEquals("Topic", segments[3].slotName)

        // Single fixed
        val fixedOnly = "Please follow me"
        val fixedSegments = RealLifePatternUiModel.parseFormulaSegments(fixedOnly)
        assertEquals(1, fixedSegments.size)
        assertTrue(fixedSegments[0].isFixed)
    }

    @Test
    fun testSlotVisualResolutions() {
        assertEquals("🍽️", PatternVisualConfig.resolveSlotVisual("Dish / Drink").second)
        assertEquals("📦", PatternVisualConfig.resolveSlotVisual("Item").second)
        assertEquals("📍", PatternVisualConfig.resolveSlotVisual("Destination").second)
        assertEquals("⏰", PatternVisualConfig.resolveSlotVisual("Time / Date").second)
        assertEquals("🏷️", PatternVisualConfig.resolveSlotVisual("Size / Color").second)
        assertEquals("⚡", PatternVisualConfig.resolveSlotVisual("Action").second)
    }

    @Test
    fun testAnatomyRoleVisuals() {
        val (iconReq, _, _) = PatternVisualConfig.resolveAnatomyRoleVisual("Polite Request Frame", true)
        assertEquals("💬", iconReq)

        val (iconSlot, _, _) = PatternVisualConfig.resolveAnatomyRoleVisual("Changeable Slot", false)
        assertEquals("🧩", iconSlot)

        val (iconCourtesy, _, _) = PatternVisualConfig.resolveAnatomyRoleVisual("Courtesy Tag", true)
        assertEquals("🙏", iconCourtesy)
    }

    @Test
    fun testAnatomyHighlightRangeMatching() {
        val scenario = createTestScenario()
        val uiModel = RealLifePatternUiModel.from(scenario, "en")
        val pattern = uiModel.patterns[0]

        // Pattern 1 sentence: "Could we have a table for four, please?"
        val fixedChunk = pattern.anatomyChunks[0] // "Could I or we have" -> matched: "Could we have"
        val range = pattern.findHighlightRange(fixedChunk)
        assertNotNull(range)
        assertTrue(range!!.first >= 0)
        assertTrue(range.last < pattern.primarySentenceEn.length)
    }

    @Test
    fun testAnatomyMultilingualHeaders() {
        val (bnTitle, bnNative) = PatternLocalizationResolver.resolveAnatomyHeader("bn")
        assertEquals("SENTENCE ANATOMY", bnTitle)
        assertEquals("বাক্যের অংশ ও গঠন বিশ্লেষণ", bnNative)

        val (arTitle, arNative) = PatternLocalizationResolver.resolveAnatomyHeader("ar")
        assertEquals("SENTENCE ANATOMY", arTitle)
        assertEquals("تشريح هيكل الجملة", arNative)

        val instructionEs = PatternLocalizationResolver.resolveAnatomyInstruction("es")
        assertTrue(instructionEs.contains("Toca", ignoreCase = true))
    }

    @Test
    fun testScalabilityThreshold() {
        // Small dataset (2 patterns) -> Search not recommended
        val smallScenario = createTestScenario()
        val smallUi = RealLifePatternUiModel.from(smallScenario, "bn")
        assertFalse(smallUi.isSearchRecommended)

        // Large dataset (12 patterns) -> Search recommended
        val largeList = (1..12).map {
            ScenarioSentencePattern(
                patternFormula = "Formula $it + [Slot $it]",
                usageExplanation = "Usage explanation $it",
                examples = emptyList()
            )
        }
        val largeScenario = createTestScenario(patterns = largeList)
        val largeUi = RealLifePatternUiModel.from(largeScenario, "bn")
        assertTrue(largeUi.isSearchRecommended)
        assertEquals(12, largeUi.totalCount)
    }

    @Test
    fun testVisualConfigFallback() {
        val unknownConfig = PatternVisualConfig.resolve(
            iconName = "unknown_icon_xyz",
            category = "Custom Category",
            location = "Somewhere Unknown"
        )
        assertNotNull(unknownConfig)
        assertEquals("🧩", unknownConfig.primaryEmoji)
    }

    @Test
    fun testLongSentenceAndTranslations() {
        val longSentence = "Could you please be so kind as to inform me where I can locate the nearest departure gate for international flights?"
        val longTranslation = "আন্তর্জাতিক ফ্লাইটের জন্য সবচেয়ে কাছের ডিপার্চার গেটটি কোথায় অবস্থিত তা কি দয়া করে আমাকে জানিয়ে সাহায্য করতে পারেন?"
        val longScenario = createTestScenario(
            patterns = listOf(
                ScenarioSentencePattern(
                    patternFormula = "Could you please inform me where + [Facility] + is?",
                    usageExplanation = "A very polite long sentence formula for inquiring about airport facilities.",
                    examples = listOf(
                        TranslationItem(
                            textEn = longSentence,
                            textBn = longTranslation,
                            translations = mapOf("bn" to longTranslation)
                        )
                    )
                )
            )
        )
        val uiModel = RealLifePatternUiModel.from(longScenario, "bn")
        val pat = uiModel.patterns[0]

        assertEquals(longSentence, pat.primarySentenceEn)
        assertEquals(longTranslation, pat.primarySentenceNative)
        assertTrue(pat.hasAnatomy)
        assertEquals(3, pat.anatomyChunks.size)
        assertEquals("[Facility]", pat.anatomyChunks[1].text)
    }
}
