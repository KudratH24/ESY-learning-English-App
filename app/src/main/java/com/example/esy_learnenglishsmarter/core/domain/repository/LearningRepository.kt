package com.example.esy_learnenglishsmarter.core.domain.repository

import com.example.esy_learnenglishsmarter.core.domain.model.DialogueDomain
import com.example.esy_learnenglishsmarter.core.domain.model.GrammarTopic
import com.example.esy_learnenglishsmarter.core.domain.model.LessonDomain
import com.example.esy_learnenglishsmarter.core.domain.model.PracticeQuestion
import com.example.esy_learnenglishsmarter.core.domain.model.UserProgress
import com.example.esy_learnenglishsmarter.core.domain.model.VocabularyItem
import kotlinx.coroutines.flow.Flow

import com.example.esy_learnenglishsmarter.core.data.local.entity.StepEntity

/**
 * Core repository interface for learning content.
 * Provides reactive Flow-based queries for all lesson content types.
 */
interface LearningRepository {
    fun getAllLessons(): Flow<List<LessonDomain>>
    fun getLessonById(id: String): Flow<LessonDomain?>
    fun getVocabularyForLesson(lessonId: String): Flow<List<VocabularyItem>>
    fun getGrammarForLesson(lessonId: String): Flow<List<GrammarTopic>>
    fun getDialoguesForLesson(lessonId: String): Flow<List<DialogueDomain>>
    fun getPracticeQuestionsForLesson(lessonId: String): Flow<List<PracticeQuestion>>
    fun getUserProgress(): Flow<UserProgress?>
    suspend fun updateUserProgress(progress: UserProgress)
    suspend fun seedDatabaseIfNeeded()

    // 100-Step Engine Methods
    fun getAllSteps(): Flow<List<StepEntity>>
    fun getStepByNumber(stepNumber: Int): Flow<StepEntity?>
    suspend fun completeStepAndUnlockNext(currentStepNumber: Int)
    suspend fun insertSteps(steps: List<StepEntity>)
}
