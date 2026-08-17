package com.example.esy_learnenglishsmarter.features.learning.domain.use_case

import com.example.esy_learnenglishsmarter.features.learning.domain.model.Unit
import com.example.esy_learnenglishsmarter.features.learning.domain.repository.LearningRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUnitDetailsUseCase @Inject constructor(
    private val repository: LearningRepository
) {
    operator fun invoke(unitId: String): Flow<Unit?> {
        return repository.getUnit(unitId)
    }
}
