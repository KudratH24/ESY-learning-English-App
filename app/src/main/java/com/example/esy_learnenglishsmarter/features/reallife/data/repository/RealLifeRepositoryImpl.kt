package com.example.esy_learnenglishsmarter.features.reallife.data.repository

import com.example.esy_learnenglishsmarter.core.data.local.dao.RealLifeScenarioDao
import com.example.esy_learnenglishsmarter.core.domain.usecase.UpdateGamificationProgressUseCase
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.repository.RealLifeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RealLifeRepositoryImpl @Inject constructor(
    private val scenarioDao: RealLifeScenarioDao,
    private val updateGamificationProgressUseCase: UpdateGamificationProgressUseCase
) : RealLifeRepository {

    private val json = Json { ignoreUnknownKeys = true }

    override fun getAllScenarios(): Flow<List<RealLifeScenarioDomain>> {
        return combine(
            scenarioDao.getAllScenarios(),
            scenarioDao.getCompletedScenarioIds()
        ) { entities, completedIds ->
            val completedSet = completedIds.toSet()
            entities.mapNotNull { entity ->
                val content = try {
                    json.decodeFromString<RealLifeScenarioContent>(entity.contentJson)
                } catch (e: Exception) {
                    null
                }
                if (content != null) {
                    val prereqId = entity.prerequisiteScenarioId
                    val isCalculatedUnlocked = if (prereqId.isNullOrBlank()) {
                        entity.isUnlocked
                    } else {
                        completedSet.contains(prereqId)
                    }

                    RealLifeScenarioDomain(
                        id = entity.id,
                        title = entity.title,
                        subtitle = entity.subtitle,
                        category = entity.category,
                        difficulty = entity.difficulty,
                        estimatedMinutes = entity.estimatedMinutes,
                        iconName = entity.iconName,
                        imageResName = entity.imageResName,
                        sortOrder = entity.sortOrder,
                        prerequisiteScenarioId = prereqId,
                        content = content,
                        isCompleted = entity.isCompleted,
                        isUnlocked = isCalculatedUnlocked
                    )
                } else null
            }
        }
    }

    override fun getScenarioById(id: String): Flow<RealLifeScenarioDomain?> {
        return combine(
            scenarioDao.getScenarioById(id),
            scenarioDao.getCompletedScenarioIds()
        ) { entity, completedIds ->
            if (entity == null) return@combine null
            val completedSet = completedIds.toSet()
            val content = try {
                json.decodeFromString<RealLifeScenarioContent>(entity.contentJson)
            } catch (e: Exception) {
                null
            }
            if (content != null) {
                val prereqId = entity.prerequisiteScenarioId
                val isCalculatedUnlocked = if (prereqId.isNullOrBlank()) {
                    entity.isUnlocked
                } else {
                    completedSet.contains(prereqId)
                }

                RealLifeScenarioDomain(
                    id = entity.id,
                    title = entity.title,
                    subtitle = entity.subtitle,
                    category = entity.category,
                    difficulty = entity.difficulty,
                    estimatedMinutes = entity.estimatedMinutes,
                    iconName = entity.iconName,
                    imageResName = entity.imageResName,
                    sortOrder = entity.sortOrder,
                    prerequisiteScenarioId = prereqId,
                    content = content,
                    isCompleted = entity.isCompleted,
                    isUnlocked = isCalculatedUnlocked
                )
            } else null
        }
    }

    override suspend fun completeScenario(id: String, rewardXp: Int) {
        val currentEntity = scenarioDao.getScenarioByIdSync(id)
        val wasAlreadyCompleted = currentEntity?.isCompleted == true

        scenarioDao.markScenarioCompleted(id)

        if (!wasAlreadyCompleted) {
            updateGamificationProgressUseCase("reallife_$id", customXp = rewardXp)
        }
    }
}
