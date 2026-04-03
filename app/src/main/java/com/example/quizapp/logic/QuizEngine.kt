package com.example.quizapp.logic

import com.example.quizapp.data.Question

/**
 * Logic engine for managing a quiz session, handling question progression,
 * scoring with streak bonuses, and tracking incorrect answers for potential retries.
 *
 * @property questions The initial list of questions to be presented in the quiz.
 * @property basePoints The amount of points awarded for a correct answer without a streak. Default is 10.
 * @property streakBonus The incremental multiplier added to the [basePoints] for consecutive correct answers. Default is 5.
 */
class QuizEngine(
    questions: List<Question>,
    private val basePoints: Int = 10,
    private val streakBonus: Int = 5
) {
    private val questionQueue = questions.toMutableList()
    private val wrongAnswersForRetry = mutableListOf<Question>()

    var score: Int = 0
        private set

    var correctStreak: Int = 0
        private set

    var currentQuestion: Question? = null
        private set

    val hasWrongAnswersToRepeat: Boolean
        get() = wrongAnswersForRetry.isNotEmpty()

    val wrongAnswerCount: Int
        get() = wrongAnswersForRetry.size

    init {
        advance()
    }

    /**
     * Processes the user's answer and updates the game state.
     *
     * If the answer is correct:
     * - Increases the [correctStreak].
     * - Calculates points using the formula: basePoints + (streak - 1) * streakBonus.
     * - Adds points to the total [score].
     *
     * If the answer is incorrect:
     * - Resets [correctStreak] to 0.
     * - Adds the current question to the retry list.
     *
     * @param selectedAnswer The string representation of the user's choice.
     * @return [AnswerResult] containing the outcome, points earned, and the correct answer.
     * @throws IllegalStateException if called when [currentQuestion] is null (quiz finished).
     */
    fun answer(selectedAnswer: String): AnswerResult {
        val question = currentQuestion ?: error("No current question")

        return if (selectedAnswer == question.correctAnswer) {
            correctStreak += 1
            val pointsEarned = basePoints + (correctStreak - 1) * streakBonus
            score += pointsEarned
            advance()
            AnswerResult(
                isCorrect = true,
                pointsEarned = pointsEarned,
                correctAnswer = question.correctAnswer
            )
        } else {
            correctStreak = 0
            wrongAnswersForRetry.add(question)
            advance()
            AnswerResult(
                isCorrect = false,
                pointsEarned = 0,
                correctAnswer = question.correctAnswer
            )
        }
    }

    fun isFinished(): Boolean = currentQuestion == null

    /**
     * Clears the current question queue and replaces it with all questions answered
     * incorrectly during the session. Resets the streak but maintains the current score.
     * If there are no wrong answers, the function returns without effect.
     */
    fun repeatWrongAnswers() {
        if (wrongAnswersForRetry.isEmpty()) return
        questionQueue.clear()
        questionQueue.addAll(wrongAnswersForRetry)
        wrongAnswersForRetry.clear()
        correctStreak = 0
        advance()
    }

    /**
     * Moves the engine to the next available question in the queue.
     * Sets [currentQuestion] to null if the queue is exhausted.
     */
    private fun advance() {
        currentQuestion = if (questionQueue.isNotEmpty()) {
            questionQueue.removeAt(0)
        } else {
            null
        }
    }
}

data class AnswerResult(
    val isCorrect: Boolean,
    val pointsEarned: Int,
    val correctAnswer: String
)