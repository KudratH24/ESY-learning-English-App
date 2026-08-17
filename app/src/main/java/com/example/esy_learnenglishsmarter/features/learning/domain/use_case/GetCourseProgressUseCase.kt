package com.example.esy_learnenglishsmarter.features.learning.domain.use_case

import com.example.esy_learnenglishsmarter.features.learning.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCourseProgressUseCase @Inject constructor(
    private val repository: ProgressRepository
) {
    operator fun invoke(courseId: String): Flow<Float> {
        return repository.getCourseProgress(courseId)
    }
}
