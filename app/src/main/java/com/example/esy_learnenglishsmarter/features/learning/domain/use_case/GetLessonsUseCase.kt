package com.example.esy_learnenglishsmarter.features.learning.domain.use_case

import com.example.esy_learnenglishsmarter.features.learning.domain.model.Lesson
import com.example.esy_learnenglishsmarter.features.learning.domain.repository.LessonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLessonsUseCase @Inject constructor(
    private val repository: LessonRepository
) {
    operator fun invoke(unitId: String): Flow<List<Lesson>> {
        return repository.getLessons(unitId)
    }
}
