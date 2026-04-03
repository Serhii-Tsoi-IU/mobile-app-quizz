package com.example.quizapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_sessions")
data class QuizSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subject: String,
    val startedAt: Long,
    val finishedAt: Long? = null,
    val finalScore: Int = 0
)