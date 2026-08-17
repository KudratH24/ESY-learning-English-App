package com.example.esy_learnenglishsmarter.features.learning.domain.use_case

import com.example.esy_learnenglishsmarter.features.learning.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLessonProgressUseCase @Inject constructor(
    private val repository: ProgressRepository
) {
    operator fun invoke(lessonId: String): Flow<Float> {
        return repository.getLessonProgress(lessonId)
    }
}
