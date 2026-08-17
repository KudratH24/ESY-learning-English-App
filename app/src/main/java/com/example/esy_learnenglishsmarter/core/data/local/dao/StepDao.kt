package com.example.esy_learnenglishsmarter.core.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.esy_learnenglishsmarter.core.data.local.entity.StepEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StepDao {

    @Query("SELECT * FROM step_table ORDER BY stepNumber ASC")
    fun getAllSteps(): Flow<List<StepEntity>>

    @Query("SELECT * FROM step_table WHERE stepNumber = :stepNumber LIMIT 1")
    fun getStepByNumber(stepNumber: Int): Flow<StepEntity?>

    @Query("SELECT * FROM step_table WHERE stepNumber = :stepNumber LIMIT 1")
    suspend fun getStepByNumberSync(stepNumber: Int): StepEntity?

    @Query("UPDATE step_table SET isCompleted = 1 WHERE stepNumber = :stepNumber")
    suspend fun markStepCompleted(stepNumber: Int)

    @Query("UPDATE step_table SET isUnlocked = 1 WHERE stepNumber = :stepNumber")
    suspend fun unlockStep(stepNumber: Int)

    @Transaction
    suspend fun completeStepAndUnlockNext(currentStepNumber: Int) {
        markStepCompleted(currentStepNumber)
        if (currentStepNumber < 100) {
            unlockStep(currentStepNumber + 1)
        }
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSteps(steps: List<StepEntity>)
}
