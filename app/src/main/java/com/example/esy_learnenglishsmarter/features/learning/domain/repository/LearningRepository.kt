package com.example.esy_learnenglishsmarter.features.learning.domain.repository

import com.example.esy_learnenglishsmarter.features.learning.domain.model.Course
import com.example.esy_learnenglishsmarter.features.learning.domain.model.Unit
import kotlinx.coroutines.flow.Flow

interface LearningRepository {
    fun getCourses(): Flow<List<Course>>
    fun getCourse(courseId: String): Flow<Course?>
    fun getUnits(courseId: String): Flow<List<Unit>>
    fun getUnit(unitId: String): Flow<Unit?>
}
