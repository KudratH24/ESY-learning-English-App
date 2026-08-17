package com.example.esy_learnenglishsmarter.features.learning.domain.use_case

import com.example.esy_learnenglishsmarter.features.learning.domain.repository.ProgressRepository
import javax.inject.Inject

class UpdateLessonProgressUseCase @Inject constructor(
    private val repository: ProgressRepository
) {
    suspend operator fun invoke(lessonId: String, progress: Float) {
        repository.updateLessonProgress(lessonId, progress)
    }
}
