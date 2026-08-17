package com.example.esy_learnenglishsmarter.features.learning.domain.use_case

import com.example.esy_learnenglishsmarter.features.learning.domain.model.Course
import com.example.esy_learnenglishsmarter.features.learning.domain.repository.LearningRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCourseDetailsUseCase @Inject constructor(
    private val repository: LearningRepository
) {
    operator fun invoke(courseId: String): Flow<Course?> {
        return repository.getCourse(courseId)
    }
}
