package com.example.quizapp.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.quizapp.data.dao.QuestionAttemptDao
import com.example.quizapp.data.dao.QuestionDao
import com.example.quizapp.data.dao.QuizSessionDao
import com.example.quizapp.data.entity.QuestionAttemptEntity
import com.example.quizapp.data.entity.QuestionEntity
import com.example.quizapp.data.entity.QuizSessionEntity

@Database(
    entities = [
        QuestionEntity::class,
        QuizSessionEntity::class,
        QuestionAttemptEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class QuizDatabase : RoomDatabase() {
    abstract fun questionDao(): QuestionDao
    abstract fun quizSessionDao(): QuizSessionDao
    abstract fun questionAttemptDao(): QuestionAttemptDao
}