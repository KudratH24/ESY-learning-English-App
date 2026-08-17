package com.example.esy_learnenglishsmarter.core.data.repository

import com.example.esy_learnenglishsmarter.core.data.local.dao.DialogueDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.GrammarDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.LessonDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.PracticeDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.UserProgressDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.VocabularyDao
import com.example.esy_learnenglishsmarter.core.data.local.entity.UserProgressEntity
import com.example.esy_learnenglishsmarter.core.data.local.seeder.DatabaseSeeder
import com.example.esy_learnenglishsmarter.core.domain.model.CommonMistake
import com.example.esy_learnenglishsmarter.core.domain.model.DialogueDomain
import com.example.esy_learnenglishsmarter.core.domain.model.DialogueLine
import com.example.esy_learnenglishsmarter.core.domain.model.GrammarTopic
import com.example.esy_learnenglishsmarter.core.domain.model.KeyExpression
import com.example.esy_learnenglishsmarter.core.domain.model.LessonDomain
import com.example.esy_learnenglishsmarter.core.domain.model.PracticeQuestion
import com.example.esy_learnenglishsmarter.core.domain.model.PracticeQuestionType
import com.example.esy_learnenglishsmarter.core.domain.model.UserProgress
import com.example.esy_learnenglishsmarter.core.domain.model.VocabularyItem
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

import com.example.esy_learnenglishsmarter.core.data.local.dao.StepDao
import com.example.esy_learnenglishsmarter.core.data.local.entity.StepEntity

@Singleton
class LearningRepositoryImpl @Inject constructor(
    private val lessonDao: LessonDao,
    private val vocabularyDao: VocabularyDao,
    private val grammarDao: GrammarDao,
    private val dialogueDao: DialogueDao,
    private val practiceDao: PracticeDao,
    private val userProgressDao: UserProgressDao,
    private val stepDao: StepDao,
    private val databaseSeeder: DatabaseSeeder
) : LearningRepository {

    private val json = Json { ignoreUnknownKeys = true }

    override fun getAllLessons(): Flow<List<LessonDomain>> {
        return lessonDao.getAllLessons().map { entities ->
            entities.map { entity ->
                LessonDomain(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description,
                    level = entity.level,
                    unitNumber = entity.unitNumber,
                    totalSteps = entity.totalSteps
                )
            }
        }
    }

    override fun getLessonById(id: String): Flow<LessonDomain?> {
        return lessonDao.getLessonById(id).map { entity ->
            entity?.let {
                LessonDomain(
                    id = it.id,
                    title = it.title,
                    description = it.description,
                    level = it.level,
                    unitNumber = it.unitNumber,
                    totalSteps = it.totalSteps
                )
            }
        }
    }

    override fun getVocabularyForLesson(lessonId: String): Flow<List<VocabularyItem>> {
        return vocabularyDao.getVocabularyByLessonId(lessonId).map { entities ->
            entities.map { entity ->
                VocabularyItem(
                    id = entity.id,
                    lessonId = entity.lessonId,
                    word = entity.word,
                    ipa = entity.ipa,
                    meaning = entity.meaning,
                    exampleSentence = entity.exampleSentence,
                    audioUrl = entity.audioUrl
                )
            }
        }
    }

    override fun getGrammarForLesson(lessonId: String): Flow<List<GrammarTopic>> {
        return grammarDao.getGrammarByLessonId(lessonId).map { entities ->
            entities.map { entity ->
                val examples = try {
                    json.decodeFromString<List<String>>(entity.examplesJson)
                } catch (e: Exception) {
                    emptyList()
                }

                val commonMistakes = entity.commonMistakesJson?.let {
                    try {
                        json.decodeFromString<List<CommonMistake>>(it)
                    } catch (e: Exception) {
                        null
                    }
                }

                GrammarTopic(
                    id = entity.id,
                    lessonId = entity.lessonId,
                    title = entity.title,
                    rule = entity.rule,
                    pattern = entity.pattern,
                    examples = examples,
                    commonMistakes = commonMistakes
                )
            }
        }
    }

    override fun getDialoguesForLesson(lessonId: String): Flow<List<DialogueDomain>> {
        return dialogueDao.getDialoguesByLessonId(lessonId).map { entities ->
            entities.map { entity ->
                val lines = try {
                    json.decodeFromString<List<DialogueLine>>(entity.linesJson)
                } catch (e: Exception) {
                    emptyList()
                }

                val keyExpressions = entity.keyExpressionsJson?.let {
                    try {
                        json.decodeFromString<List<KeyExpression>>(it)
                    } catch (e: Exception) {
                        null
                    }
                }

                DialogueDomain(
                    id = entity.id,
                    lessonId = entity.lessonId,
                    title = entity.title,
                    lines = lines,
                    keyExpressions = keyExpressions
                )
            }
        }
    }

    override fun getPracticeQuestionsForLesson(lessonId: String): Flow<List<PracticeQuestion>> {
        return practiceDao.getPracticeQuestionsByLessonId(lessonId).map { entities ->
            entities.map { entity ->
                val options = try {
                    json.decodeFromString<List<String>>(entity.optionsJson)
                } catch (e: Exception) {
                    emptyList()
                }

                val typeEnum = try {
                    PracticeQuestionType.valueOf(entity.type)
                } catch (e: Exception) {
                    PracticeQuestionType.MultipleChoice
                }

                PracticeQuestion(
                    id = entity.id,
                    lessonId = entity.lessonId,
                    type = typeEnum,
                    prompt = entity.prompt,
                    options = options,
                    correctAnswer = entity.correctAnswer,
                    explanation = entity.explanation
                )
            }
        }
    }

    override fun getUserProgress(): Flow<UserProgress?> {
        return userProgressDao.getUserProgress().map { entity ->
            entity?.let {
                val completedLessons = try {
                    json.decodeFromString<List<String>>(it.completedLessonsJson)
                } catch (e: Exception) {
                    emptyList()
                }

                UserProgress(
                    id = it.id,
                    completedLessons = completedLessons,
                    streakCount = it.streakCount,
                    totalXp = it.totalXp,
                    lastActiveDate = it.lastActiveDate
                )
            }
        }
    }

    override suspend fun updateUserProgress(progress: UserProgress) {
        val entity = UserProgressEntity(
            id = progress.id,
            completedLessonsJson = json.encodeToString(progress.completedLessons),
            streakCount = progress.streakCount,
            totalXp = progress.totalXp,
            lastActiveDate = progress.lastActiveDate
        )
        userProgressDao.insertOrUpdateProgress(entity)
    }

    override suspend fun seedDatabaseIfNeeded() {
        databaseSeeder.seedIfNeeded()
    }

    override fun getAllSteps(): Flow<List<StepEntity>> {
        return stepDao.getAllSteps()
    }

    override fun getStepByNumber(stepNumber: Int): Flow<StepEntity?> {
        return stepDao.getStepByNumber(stepNumber)
    }

    override suspend fun completeStepAndUnlockNext(currentStepNumber: Int) {
        stepDao.completeStepAndUnlockNext(currentStepNumber)
    }

    override suspend fun insertSteps(steps: List<StepEntity>) {
        stepDao.insertSteps(steps)
    }
}
