package com.example.esy_learnenglishsmarter.core.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.esy_learnenglishsmarter.core.data.local.entity.PracticeQuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PracticeDao {

    @Query("SELECT * FROM practice_questions WHERE lessonId = :lessonId")
    fun getPracticeQuestionsByLessonId(lessonId: String): Flow<List<PracticeQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPracticeQuestions(items: List<PracticeQuestionEntity>)
}
