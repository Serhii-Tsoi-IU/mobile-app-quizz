package com.example.quizapp.logic

import com.example.quizapp.data.Question
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizEngineTest {

    private fun sampleQuestions(): List<Question> {
        return listOf(
            Question(
                id = 1,
                subject = "Math",
                text = "2 + 2?",
                options = listOf("3", "4", "5", "6"),
                correctAnswer = "4"
            ),
            Question(
                id = 2,
                subject = "Math",
                text = "5 + 5?",
                options = listOf("8", "9", "10", "11"),
                correctAnswer = "10"
            ),
            Question(
                id = 3,
                subject = "Math",
                text = "3 + 4?",
                options = listOf("6", "7", "8", "9"),
                correctAnswer = "7"
            )
        )
    }

    @Test
    fun firstCorrectAnswer_gives10Points() {
        val engine = QuizEngine(sampleQuestions())

        val result = engine.answer("4")

        assertTrue(result.isCorrect)
        assertEquals(10, result.pointsEarned)
        assertEquals(10, engine.score)
        assertEquals(1, engine.correctStreak)
    }

    @Test
    fun consecutiveCorrectAnswers_addStreakBonus() {
        val engine = QuizEngine(sampleQuestions())

        engine.answer("4")   // +10
        val second = engine.answer("10") // +15

        assertTrue(second.isCorrect)
        assertEquals(15, second.pointsEarned)
        assertEquals(25, engine.score)
        assertEquals(2, engine.correctStreak)
    }

    @Test
    fun wrongAnswer_addsNoPoints_andResetsStreak() {
        val engine = QuizEngine(sampleQuestions())

        engine.answer("4") // streak 1
        val wrong = engine.answer("9")

        assertFalse(wrong.isCorrect)
        assertEquals(0, wrong.pointsEarned)
        assertEquals("10", wrong.correctAnswer)
        assertEquals(10, engine.score)
        assertEquals(0, engine.correctStreak)
        assertTrue(engine.hasWrongAnswersToRepeat)
        assertEquals(1, engine.wrongAnswerCount)
    }

    @Test
    fun quizFinishesAfterLastQuestion() {
        val engine = QuizEngine(sampleQuestions())

        engine.answer("4")
        engine.answer("10")
        engine.answer("7")

        assertTrue(engine.isFinished())
        assertNull(engine.currentQuestion)
    }

    @Test
    fun repeatWrongAnswers_startsRoundWithOnlyWrongQuestions() {
        val engine = QuizEngine(sampleQuestions())

        engine.answer("0")   // wrong for Q1
        engine.answer("10")  // correct for Q2
        engine.answer("0")   // wrong for Q3

        assertTrue(engine.isFinished())
        assertEquals(2, engine.wrongAnswerCount)

        engine.repeatWrongAnswers()

        assertFalse(engine.isFinished())
        assertEquals(0, engine.correctStreak)
        assertEquals(0, engine.wrongAnswerCount)
        assertTrue(engine.currentQuestion != null)
    }

    @Test
    fun noWrongAnswers_meansNoRepeatNeeded() {
        val engine = QuizEngine(sampleQuestions())

        engine.answer("4")
        engine.answer("10")
        engine.answer("7")

        assertFalse(engine.hasWrongAnswersToRepeat)
        assertEquals(0, engine.wrongAnswerCount)
    }
}