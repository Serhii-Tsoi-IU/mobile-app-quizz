package com.example.quizapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.quizapp.data.entity.QuestionAttemptEntity

@Dao
interface QuestionAttemptDao {

    @Insert
    fun insert(attempt: QuestionAttemptEntity)

    @Query("SELECT * FROM question_attempts WHERE sessionId = :sessionId ORDER BY answeredAt")
    fun getAttemptsBySession(sessionId: Int): List<QuestionAttemptEntity>

    @Query("SELECT * FROM question_attempts ORDER BY answeredAt DESC")
    fun getAllAttempts(): List<QuestionAttemptEntity>
}