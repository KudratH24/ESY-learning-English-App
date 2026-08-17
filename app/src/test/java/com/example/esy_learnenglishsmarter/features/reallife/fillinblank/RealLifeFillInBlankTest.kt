package com.example.esy_learnenglishsmarter.features.reallife.fillinblank

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.FillInBlankQuestion
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeFillInBlankTest {

    private fun createSampleQuestions(): List<FillInBlankQuestion> {
        return listOf(
            FillInBlankQuestion(
                id = "fib1",
                sentenceWithBlank = "I'd like to ___ a table for two, please.",
                options = listOf("book", "eat", "cook", "sit"),
                correctAnswer = "book",
                explanation = "In English, we use 'to book a table' to make a restaurant reservation."
            ),
            FillInBlankQuestion(
                id = "fib2",
                sentenceWithBlank = "Could you bring us the ___, please?",
                options = listOf("check", "food", "table", "cook"),
                correctAnswer = "check",
                explanation = "'Check' or 'bill' is requested when finishing a restaurant meal."
            )
        )
    }

    @Test
    fun testFillInBlankDataIntegrity() {
        val questions = createSampleQuestions()
        assertEquals(2, questions.size)

        questions.forEach { q ->
            assertTrue("Question ID must not be blank", q.id.isNotBlank())
            assertTrue("Sentence with blank must contain '___'", q.sentenceWithBlank.contains("___"))
            assertTrue("Options list must have at least 2 choices", q.options.size >= 2)
            assertTrue("Options must contain the correct answer", q.options.contains(q.correctAnswer))
            assertTrue("Explanation must not be blank", q.explanation.isNotBlank())
        }
    }

    @Test
    fun testSentenceSplitting() {
        val q = createSampleQuestions().first()
        val parts = q.sentenceWithBlank.split("___")

        assertEquals(2, parts.size)
        assertEquals("I'd like to ", parts[0])
        assertEquals(" a table for two, please.", parts[1])

        val fullReconstructed = "${parts[0]}${q.correctAnswer}${parts[1]}"
        assertEquals("I'd like to book a table for two, please.", fullReconstructed)
    }

    @Test
    fun testAnswerValidation() {
        val q = createSampleQuestions().first()

        assertTrue(q.correctAnswer == "book")
        assertFalse(q.correctAnswer == "eat")
        assertFalse(q.correctAnswer == "cook")
        assertFalse(q.correctAnswer == "sit")
    }

    @Test
    fun testVisualUxDimensionsAndTouchTargets() {
        assertTrue(
            "Minimum touch target must be at least 48dp",
            RealLifeVisualTokens.Dimensions.minTouchTargetSize.value >= 48f
        )
        assertTrue(
            "Large card corner radius must be >= 16dp",
            RealLifeVisualTokens.Dimensions.largeCardCornerRadius.value >= 16f
        )
    }

    @Test
    fun testScoreAndAccuracyCalculation() {
        val questions = createSampleQuestions()
        val total = questions.size

        var correct = 0
        var percentage = (correct * 100) / total
        assertEquals(0, percentage)

        correct = 1
        percentage = (correct * 100) / total
        assertEquals(50, percentage)

        correct = 2
        percentage = (correct * 100) / total
        assertEquals(100, percentage)
    }
}
