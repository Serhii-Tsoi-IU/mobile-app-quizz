package com.example.quizapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.quizapp.data.entity.QuizSessionEntity

@Dao
interface QuizSessionDao {

    @Insert
    fun insert(session: QuizSessionEntity): Long

    @Query("""
        UPDATE quiz_sessions
        SET finishedAt = :finishedAt, finalScore = :finalScore
        WHERE id = :sessionId
    """)
    fun finishSession(sessionId: Int, finishedAt: Long, finalScore: Int)

    @Query("SELECT * FROM quiz_sessions ORDER BY startedAt DESC")
    fun getAllSessions(): List<QuizSessionEntity>
}