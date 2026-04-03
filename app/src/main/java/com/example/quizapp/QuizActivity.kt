package com.example.quizapp

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.quizapp.data.Question
import com.example.quizapp.data.entity.QuestionAttemptEntity
import com.example.quizapp.data.entity.QuestionEntity
import com.example.quizapp.data.QuizDatabase
import com.example.quizapp.data.QuizRepository
import com.example.quizapp.data.entity.QuizSessionEntity
import com.example.quizapp.logic.QuizEngine
import androidx.core.content.edit

class QuizActivity : AppCompatActivity() {

    private lateinit var subject: String
    private lateinit var db: QuizDatabase
    private lateinit var engine: QuizEngine

    private var highScore = 0
    private var currentSessionId: Int = 0

    private lateinit var tvSubject: TextView
    private lateinit var tvScore: TextView
    private lateinit var tvStreak: TextView
    private lateinit var tvHighScore: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var tvFeedback: TextView

    private lateinit var btnOption1: Button
    private lateinit var btnOption2: Button
    private lateinit var btnOption3: Button
    private lateinit var btnOption4: Button
    private lateinit var btnBackToDashboard: Button
    private lateinit var btnRepeatWrong: Button
    private lateinit var btnExitQuiz: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        subject = intent.getStringExtra("subject") ?: "Unknown"

        tvSubject = findViewById(R.id.tvSubject)
        tvScore = findViewById(R.id.tvScore)
        tvStreak = findViewById(R.id.tvStreak)
        tvHighScore = findViewById(R.id.tvHighScore)
        tvQuestion = findViewById(R.id.tvQuestion)
        tvFeedback = findViewById(R.id.tvFeedback)

        btnOption1 = findViewById(R.id.btnOption1)
        btnOption2 = findViewById(R.id.btnOption2)
        btnOption3 = findViewById(R.id.btnOption3)
        btnOption4 = findViewById(R.id.btnOption4)
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard)
        btnRepeatWrong = findViewById(R.id.btnRepeatWrong)
        btnExitQuiz = findViewById(R.id.btnExitQuiz)

        db = Room.databaseBuilder(
            applicationContext,
            QuizDatabase::class.java,
            "quiz_db"
        )
            .allowMainThreadQueries()
            .fallbackToDestructiveMigration(true)
            .build()

        seedDatabaseIfNeeded()

        highScore = getHighScore()

        tvSubject.text = "Subject: $subject"
        tvHighScore.text = "High Score: $highScore"

        btnBackToDashboard.setOnClickListener {
            finish()
        }

        btnRepeatWrong.setOnClickListener {
            repeatWrongAnswers()
        }

        btnExitQuiz.setOnClickListener {
            if (currentSessionId != 0) {
                db.quizSessionDao().finishSession(
                    sessionId = currentSessionId,
                    finishedAt = System.currentTimeMillis(),
                    finalScore = engine.score
                )
            }
            finish()
        }

        startQuiz()
    }

    private fun seedDatabaseIfNeeded() {
        if (db.questionDao().getQuestionCount() == 0) {
            db.questionDao().insertAll(QuizRepository.getInitialQuestions())
        }
    }

    private fun createQuizSession() {
        val sessionId = db.quizSessionDao().insert(
            QuizSessionEntity(
                subject = subject,
                startedAt = System.currentTimeMillis()
            )
        )
        currentSessionId = sessionId.toInt()
    }

    private fun startQuiz() {
        val dbQuestions = db.questionDao().getQuestionsBySubject(subject)
        val questions = dbQuestions.map { it.toQuestion() }.shuffled()

        engine = QuizEngine(questions)
        createQuizSession()

        tvScore.text = "Score: ${engine.score}"
        tvStreak.text = "Streak: ${engine.correctStreak}"
        tvFeedback.text = ""

        btnBackToDashboard.visibility = View.GONE
        btnRepeatWrong.visibility = View.GONE
        btnExitQuiz.visibility = View.VISIBLE

        setQuizButtonsEnabled(true)
        renderCurrentQuestion()
    }

    private fun renderCurrentQuestion() {
        val question = engine.currentQuestion
        if (question == null) {
            finishQuiz()
            return
        }

        tvQuestion.text = question.text
        tvFeedback.text = ""

        val options = question.options
        btnOption1.text = options[0]
        btnOption2.text = options[1]
        btnOption3.text = options[2]
        btnOption4.text = options[3]

        btnOption1.setOnClickListener { submitAnswer(options[0]) }
        btnOption2.setOnClickListener { submitAnswer(options[1]) }
        btnOption3.setOnClickListener { submitAnswer(options[2]) }
        btnOption4.setOnClickListener { submitAnswer(options[3]) }
    }

    private fun submitAnswer(selectedAnswer: String) {
        val question = engine.currentQuestion ?: return
        val result = engine.answer(selectedAnswer)

        db.questionAttemptDao().insert(
            QuestionAttemptEntity(
                sessionId = currentSessionId,
                questionId = question.id,
                questionText = question.text,
                selectedAnswer = selectedAnswer,
                correctAnswer = result.correctAnswer,
                isCorrect = result.isCorrect,
                answeredAt = System.currentTimeMillis()
            )
        )

        tvFeedback.text = if (result.isCorrect) {
            "Correct! +${result.pointsEarned} points"
        } else {
            "Wrong! Correct answer: ${result.correctAnswer}"
        }

        tvScore.text = "Score: ${engine.score}"
        tvStreak.text = "Streak: ${engine.correctStreak}"

        if (engine.score > highScore) {
            highScore = engine.score
            saveHighScore(highScore)
            tvHighScore.text = "High Score: $highScore"
        }

        renderCurrentQuestion()
    }

    private fun repeatWrongAnswers() {
        engine.repeatWrongAnswers()

        btnBackToDashboard.visibility = View.GONE
        btnRepeatWrong.visibility = View.GONE
        btnExitQuiz.visibility = View.VISIBLE

        setQuizButtonsEnabled(true)
        tvStreak.text = "Streak: ${engine.correctStreak}"
        renderCurrentQuestion()
    }

    private fun finishQuiz() {
        setQuizButtonsEnabled(false)

        tvQuestion.text = "Quiz Finished!"
        tvFeedback.text = "Final Score: ${engine.score}"
        tvStreak.text = "Streak: ${engine.correctStreak}"

        db.quizSessionDao().finishSession(
            sessionId = currentSessionId,
            finishedAt = System.currentTimeMillis(),
            finalScore = engine.score
        )

        btnBackToDashboard.visibility = View.VISIBLE
        btnRepeatWrong.visibility =
            if (engine.hasWrongAnswersToRepeat) View.VISIBLE else View.GONE
        btnExitQuiz.visibility = View.GONE
    }

    private fun setQuizButtonsEnabled(enabled: Boolean) {
        btnOption1.isEnabled = enabled
        btnOption2.isEnabled = enabled
        btnOption3.isEnabled = enabled
        btnOption4.isEnabled = enabled
    }

    private fun getHighScore(): Int {
        val prefs = getSharedPreferences("quiz_prefs", Context.MODE_PRIVATE)
        return prefs.getInt("high_score", 0)
    }

    private fun saveHighScore(value: Int) {
        val prefs = getSharedPreferences("quiz_prefs", Context.MODE_PRIVATE)
        prefs.edit { putInt("high_score", value) }
    }

    private fun QuestionEntity.toQuestion(): Question {
        return Question(
            id = id,
            subject = subject,
            text = text,
            options = listOf(option1, option2, option3, option4),
            correctAnswer = correctAnswer
        )
    }
}