package com.example.quizapp.data

data class Question(
    val id: Int,
    val subject: String,
    val text: String,
    val options: List<String>,
    val correctAnswer: String
)