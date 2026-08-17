package com.example.esy_learnenglishsmarter.features.reallife.listeningspeaking

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ListeningSpeakingExercise
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeListeningSpeakingTest {

    private fun createSampleExercises(): List<ListeningSpeakingExercise> {
        return listOf(
            ListeningSpeakingExercise(
                id = "ls1",
                instruction = "Listen and repeat with natural polite intonation.",
                targetPhraseEn = "I'd like to book a table for two, please.",
                phoneticHint = "/aɪd laɪk tuː bʊk ə ˈteɪbl fɔː tuː pliːz/",
                translations = mapOf(
                    "bn" to "আমি দুজনের জন্য একটি টেবিল বুক করতে চাই, অনুগ্রহ করে।",
                    "ar" to "أود حجز طاولة لشخصين، من فضلك.",
                    "hi" to "मैं दो लोगों के लिए एक टेबल बुक करना चाहता हूँ, कृपया।",
                    "es" to "Me gustaría reservar una mesa para dos, por favor."
                )
            ),
            ListeningSpeakingExercise(
                id = "ls2",
                instruction = "Practice asking for recommendations smoothly.",
                targetPhraseEn = "What do you recommend for dinner?",
                phoneticHint = "/wɒt duː juː ˌrek.əˈmend fɔː ˈdɪn.ər/",
                translations = mapOf(
                    "bn" to "রাতের খাবারের জন্য আপনি কী সুপারিশ করবেন?",
                    "ar" to "بماذا تنصح لتناول العشاء؟",
                    "hi" to "आप रात के खाने के लिए क्या सुझाव देंगे?"
                )
            )
        )
    }

    @Test
    fun testExerciseDataIntegrity() {
        val exercises = createSampleExercises()
        assertEquals(2, exercises.size)

        exercises.forEach { exercise ->
            assertTrue("Exercise ID must not be blank", exercise.id.isNotBlank())
            assertTrue("Instruction must not be blank", exercise.instruction.isNotBlank())
            assertTrue("Target English phrase must not be blank", exercise.targetPhraseEn.isNotBlank())
            assertTrue("Phonetic hint should be provided", exercise.phoneticHint.isNotBlank())
            assertTrue("Translations map must contain entries", exercise.translations.isNotEmpty())
        }
    }

    @Test
    fun testBilingualTranslationResolution() {
        val exercise = createSampleExercises().first()

        val bengali = exercise.translations["bn"]
        val arabic = exercise.translations["ar"]
        val spanish = exercise.translations["es"]

        assertNotNull(bengali)
        assertTrue(bengali!!.contains("টেবিল"))

        assertNotNull(arabic)
        assertTrue(arabic!!.contains("طاولة"))

        assertNotNull(spanish)
        assertTrue(spanish!!.contains("mesa"))
    }

    @Test
    fun testArabicRtlDirectionalIntegrity() {
        val exercise = createSampleExercises().first()
        val arabicText = exercise.translations["ar"] ?: ""

        // Arabic text contains right-to-left unicode characters
        val containsArabicChar = arabicText.any { c ->
            Character.UnicodeBlock.of(c) == Character.UnicodeBlock.ARABIC
        }
        assertTrue("Arabic translation must contain valid Arabic characters", containsArabicChar)

        // English target phrase must remain strictly English LTR
        val englishHasArabic = exercise.targetPhraseEn.any { c ->
            Character.UnicodeBlock.of(c) == Character.UnicodeBlock.ARABIC
        }
        assertFalse("English target phrase must not contain Arabic characters", englishHasArabic)
    }

    @Test
    fun testVisualUxDimensionsAndTouchTargets() {
        // Visual UX Contract Verification
        assertTrue(
            "Minimum touch target must be at least 48dp",
            RealLifeVisualTokens.Dimensions.minTouchTargetSize.value >= 48f
        )
        assertTrue(
            "Standard card width must be >= 240dp",
            RealLifeVisualTokens.Dimensions.standardCardWidth.value >= 240f
        )
    }

    @Test
    fun testProgressCalculation() {
        val exercises = createSampleExercises()
        val total = exercises.size
        var completed = 0

        assertEquals(0f, completed.toFloat() / total.toFloat(), 0.01f)

        completed = 1
        assertEquals(0.5f, completed.toFloat() / total.toFloat(), 0.01f)

        completed = 2
        assertEquals(1.0f, completed.toFloat() / total.toFloat(), 0.01f)
    }
}
