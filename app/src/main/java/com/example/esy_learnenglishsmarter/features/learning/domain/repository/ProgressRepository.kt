package com.example.esy_learnenglishsmarter.features.learning.domain.repository

import kotlinx.coroutines.flow.Flow

interface ProgressRepository {
    fun getLessonProgress(lessonId: String): Flow<Float>
    suspend fun updateLessonProgress(lessonId: String, progress: Float)
    fun getUnitProgress(unitId: String): Flow<Float>
    fun getCourseProgress(courseId: String): Flow<Float>
}
