package com.example.esy_learnenglishsmarter.core.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.esy_learnenglishsmarter.core.data.local.entity.GrammarEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GrammarDao {

    @Query("SELECT * FROM grammar WHERE lessonId = :lessonId")
    fun getGrammarByLessonId(lessonId: String): Flow<List<GrammarEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGrammar(items: List<GrammarEntity>)
}
