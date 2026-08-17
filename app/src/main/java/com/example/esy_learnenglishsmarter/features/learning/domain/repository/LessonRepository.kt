package com.example.esy_learnenglishsmarter.features.learning.domain.repository

import com.example.esy_learnenglishsmarter.features.learning.domain.model.Lesson
import kotlinx.coroutines.flow.Flow

interface LessonRepository {
    fun getLessons(unitId: String): Flow<List<Lesson>>
    fun getLesson(lessonId: String): Flow<Lesson?>
}
