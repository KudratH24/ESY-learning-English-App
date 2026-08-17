package com.example.esy_learnenglishsmarter.features.reallife.domain.repository

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import kotlinx.coroutines.flow.Flow

interface RealLifeRepository {
    fun getAllScenarios(): Flow<List<RealLifeScenarioDomain>>
    fun getScenarioById(id: String): Flow<RealLifeScenarioDomain?>
    suspend fun completeScenario(id: String, rewardXp: Int)
}
