package com.example.esy_learnenglishsmarter.core.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.esy_learnenglishsmarter.core.data.local.entity.RealLifeScenarioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RealLifeScenarioDao {

    @Query("SELECT * FROM real_life_scenarios ORDER BY sortOrder ASC")
    fun getAllScenarios(): Flow<List<RealLifeScenarioEntity>>

    @Query("SELECT * FROM real_life_scenarios WHERE id = :id LIMIT 1")
    fun getScenarioById(id: String): Flow<RealLifeScenarioEntity?>

    @Query("SELECT * FROM real_life_scenarios WHERE id = :id LIMIT 1")
    suspend fun getScenarioByIdSync(id: String): RealLifeScenarioEntity?

    @Query("SELECT id FROM real_life_scenarios WHERE isCompleted = 1")
    fun getCompletedScenarioIds(): Flow<List<String>>

    @Query("UPDATE real_life_scenarios SET isCompleted = 1 WHERE id = :id")
    suspend fun markScenarioCompleted(id: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScenarios(scenarios: List<RealLifeScenarioEntity>)
}
