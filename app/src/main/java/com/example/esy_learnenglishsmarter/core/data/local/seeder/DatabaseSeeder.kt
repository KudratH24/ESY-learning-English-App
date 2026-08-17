package com.example.esy_learnenglishsmarter.core.data.local.seeder

import android.content.Context
import androidx.room.withTransaction
import com.example.esy_learnenglishsmarter.core.data.local.AppDatabase
import com.example.esy_learnenglishsmarter.core.data.local.entity.DialogueEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.GrammarEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.LessonEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.PracticeQuestionEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.RealLifeScenarioEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.StepEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.UserProgressEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.VocabularyEntity
import com.example.esy_learnenglishsmarter.core.domain.model.step.StepLessonContent
import com.example.esy_learnenglishsmarter.core.domain.model.step.StepQuizQuestion
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
private data class LessonDto(
    val id: String,
    val title: String,
    val description: String,
    val level: String,
    val unitNumber: Int,
    val totalSteps: Int,
    val vocabulary: List<VocabularyDto> = emptyList(),
    val grammar: List<GrammarDto> = emptyList(),
    val dialogue: List<DialogueDto> = emptyList(),
    val practiceQuestions: List<PracticeQuestionDto> = emptyList()
)

@Serializable
private data class VocabularyDto(
    val id: String,
    val word: String,
    val ipa: String,
    val meaning: String,
    val exampleSentence: String,
    val audioUrl: String? = null
)

@Serializable
private data class GrammarDto(
    val id: String,
    val title: String,
    val rule: String,
    val pattern: String,
    val examples: List<String> = emptyList(),
    val commonMistakes: List<CommonMistakeDto>? = null
)

@Serializable
private data class CommonMistakeDto(
    val incorrect: String,
    val correct: String,
    val explanation: String
)

@Serializable
private data class DialogueDto(
    val id: String,
    val title: String,
    val lines: List<DialogueLineDto> = emptyList(),
    val keyExpressions: List<KeyExpressionDto>? = null
)

@Serializable
private data class DialogueLineDto(
    val speaker: String,
    val text: String
)

@Serializable
private data class KeyExpressionDto(
    val expression: String,
    val explanation: String
)

@Serializable
private data class PracticeQuestionDto(
    val id: String,
    val type: String,
    val prompt: String,
    val options: List<String> = emptyList(),
    val correctAnswer: String,
    val explanation: String
)

@Serializable
private data class StepAssetDto(
    val content: StepLessonContent,
    val quizQuestions: List<StepQuizQuestion>
)

@Singleton
class DatabaseSeeder @Inject constructor(
    @ApplicationContext private val context: Context,
    private val db: AppDatabase
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun seedIfNeeded() = withContext(Dispatchers.IO) {
        seedStepsIfNeeded()
        seedScenariosIfNeeded()

        val lessonCount = db.lessonDao().getLessonCount()
        if (lessonCount > 0) return@withContext

        try {
            val jsonString = context.assets.open("initial_lessons.json")
                .bufferedReader()
                .use { it.readText() }

            val lessonDtos = json.decodeFromString<List<LessonDto>>(jsonString)

            db.withTransaction {
                val lessons = mutableListOf<LessonEntity>()
                val vocabularies = mutableListOf<VocabularyEntity>()
                val grammars = mutableListOf<GrammarEntity>()
                val dialogues = mutableListOf<DialogueEntity>()
                val practiceQuestions = mutableListOf<PracticeQuestionEntity>()

                lessonDtos.forEach { dto ->
                    lessons.add(
                        LessonEntity(
                            id = dto.id,
                            title = dto.title,
                            description = dto.description,
                            level = dto.level,
                            unitNumber = dto.unitNumber,
                            totalSteps = dto.totalSteps
                        )
                    )

                    dto.vocabulary.forEach { v ->
                        vocabularies.add(
                            VocabularyEntity(
                                id = v.id,
                                lessonId = dto.id,
                                word = v.word,
                                ipa = v.ipa,
                                meaning = v.meaning,
                                exampleSentence = v.exampleSentence,
                                audioUrl = v.audioUrl
                            )
                        )
                    }

                    dto.grammar.forEach { g ->
                        grammars.add(
                            GrammarEntity(
                                id = g.id,
                                lessonId = dto.id,
                                title = g.title,
                                rule = g.rule,
                                pattern = g.pattern,
                                examplesJson = json.encodeToString(g.examples),
                                commonMistakesJson = g.commonMistakes?.let { json.encodeToString(it) }
                            )
                        )
                    }

                    dto.dialogue.forEach { d ->
                        dialogues.add(
                            DialogueEntity(
                                id = d.id,
                                lessonId = dto.id,
                                title = d.title,
                                linesJson = json.encodeToString(d.lines),
                                keyExpressionsJson = d.keyExpressions?.let { json.encodeToString(it) }
                            )
                        )
                    }

                    dto.practiceQuestions.forEach { q ->
                        practiceQuestions.add(
                            PracticeQuestionEntity(
                                id = q.id,
                                lessonId = dto.id,
                                type = q.type,
                                prompt = q.prompt,
                                optionsJson = json.encodeToString(q.options),
                                correctAnswer = q.correctAnswer,
                                explanation = q.explanation
                            )
                        )
                    }
                }

                db.lessonDao().insertLessons(lessons)
                db.vocabularyDao().insertVocabulary(vocabularies)
                db.grammarDao().insertGrammar(grammars)
                db.dialogueDao().insertDialogues(dialogues)
                db.practiceDao().insertPracticeQuestions(practiceQuestions)

                val existingProgress = db.userProgressDao().getUserProgress().firstOrNull()
                if (existingProgress == null) {
                    db.userProgressDao().insertOrUpdateProgress(
                        UserProgressEntity(
                            id = "default_user",
                            completedLessonsJson = "[]",
                            streakCount = 1,
                            totalXp = 0,
                            lastActiveDate = ""
                        )
                    )
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private suspend fun seedStepsIfNeeded() {
        val existingSteps = db.stepDao().getAllSteps().firstOrNull()
        if (!existingSteps.isNullOrEmpty()) return

        val stepFiles = (1..50).map { "step_$it.json" }
        val stepEntities = mutableListOf<StepEntity>()

        for ((index, fileName) in stepFiles.withIndex()) {
            try {
                val jsonString = context.assets.open("steps/$fileName")
                    .bufferedReader()
                    .use { it.readText() }

                val dto = json.decodeFromString<StepAssetDto>(jsonString)
                val stepNumber = index + 1

                stepEntities.add(
                    StepEntity(
                        stepNumber = stepNumber,
                        title = dto.content.sections.firstOrNull()?.title ?: "Step $stepNumber",
                        category = when (stepNumber) {
                            in 1..10 -> "Foundations"
                            in 11..20 -> "Essential Grammar"
                            in 21..30 -> "Daily Speaking"
                            in 31..40 -> "Intermediate Grammar"
                            else -> "Advanced Communication"
                        },
                        description = dto.content.sections.firstOrNull()?.explanation ?: "Step $stepNumber content",
                        lessonContentJson = json.encodeToString(dto.content),
                        quizQuestionsJson = json.encodeToString(dto.quizQuestions),
                        passScorePercentage = 80,
                        isUnlocked = stepNumber == 1,
                        isCompleted = false
                    )
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        if (stepEntities.isNotEmpty()) {
            db.stepDao().insertSteps(stepEntities)
        }
    }

    private suspend fun seedScenariosIfNeeded() {
        val scenarioFiles = listOf(
            "scenario_restaurant.json",
            "scenario_airport.json",
            "scenario_hotel.json",
            "scenario_shopping.json",
            "scenario_doctor.json",
            "scenario_bank.json",
            "scenario_transportation.json",
            "scenario_postoffice.json",
            "scenario_workplace.json",
            "scenario_trainstation.json",
            "scenario_immigration.json"
        )
        val scenariosToInsert = mutableListOf<RealLifeScenarioEntity>()

        for ((index, fileName) in scenarioFiles.withIndex()) {
            try {
                val jsonString = context.assets.open("scenarios/$fileName")
                    .bufferedReader()
                    .use { it.readText() }

                val jsonObject = json.parseToJsonElement(jsonString).jsonObject
                val id = jsonObject["id"]?.jsonPrimitive?.content ?: "scenario_${index + 1}"
                val title = jsonObject["title"]?.jsonPrimitive?.content ?: ""
                val subtitle = jsonObject["subtitle"]?.jsonPrimitive?.content ?: ""
                val category = jsonObject["category"]?.jsonPrimitive?.content ?: "Real-Life"
                val difficulty = jsonObject["difficulty"]?.jsonPrimitive?.content ?: "Beginner"
                val estimatedMinutes = jsonObject["estimatedMinutes"]?.jsonPrimitive?.int ?: 15
                val iconName = jsonObject["iconName"]?.jsonPrimitive?.content ?: "restaurant"
                val imageResName = jsonObject["imageResName"]?.jsonPrimitive?.content
                val prerequisiteScenarioId = jsonObject["prerequisiteScenarioId"]?.jsonPrimitive?.content
                val sortOrder = jsonObject["sortOrder"]?.jsonPrimitive?.int ?: (index + 1)
                val contentElement = jsonObject["content"]

                val existing = db.realLifeScenarioDao().getScenarioByIdSync(id)

                scenariosToInsert.add(
                    RealLifeScenarioEntity(
                        id = id,
                        title = title,
                        subtitle = subtitle,
                        category = category,
                        difficulty = difficulty,
                        estimatedMinutes = estimatedMinutes,
                        iconName = iconName,
                        imageResName = imageResName,
                        sortOrder = sortOrder,
                        prerequisiteScenarioId = prerequisiteScenarioId,
                        contentJson = contentElement.toString(),
                        isCompleted = existing?.isCompleted ?: false,
                        isUnlocked = existing?.isUnlocked ?: (prerequisiteScenarioId == null)
                    )
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        if (scenariosToInsert.isNotEmpty()) {
            db.realLifeScenarioDao().insertScenarios(scenariosToInsert)
        }
    }
}
