package com.example.quizapp.data

import com.example.quizapp.data.entity.QuestionEntity

object QuizRepository {

    private val subjectList = listOf(
        Subject("Math"),
        Subject("Science"),
        Subject("History")
    )

    fun getSubjects(): List<Subject> = subjectList

    fun getInitialQuestions(): List<QuestionEntity> {
        return listOf(
            QuestionEntity(1, "Math", "What is 2 + 2?", "3", "4", "5", "6", "4"),
            QuestionEntity(2, "Math", "What is 10 - 3?", "5", "6", "7", "8", "7"),
            QuestionEntity(3, "Math", "What is 5 x 6?", "11", "25", "30", "35", "30"),
            QuestionEntity(4, "Math", "What is 36 / 6?", "5", "6", "7", "8", "6"),
            QuestionEntity(5, "Math", "What is 9 + 8?", "15", "16", "17", "18", "17"),
            QuestionEntity(6, "Math", "What is 15 - 9?", "4", "5", "6", "7", "6"),
            QuestionEntity(7, "Math", "What is 7 x 7?", "42", "48", "49", "56", "49"),
            QuestionEntity(8, "Math", "What is 81 / 9?", "7", "8", "9", "10", "9"),
            QuestionEntity(9, "Math", "What is 12 + 15?", "25", "26", "27", "28", "27"),
            QuestionEntity(10, "Math", "What is 20% of 50?", "5", "10", "15", "20", "10"),

            QuestionEntity(
                11,
                "Science",
                "What planet is known as the Red Planet?",
                "Earth",
                "Mars",
                "Venus",
                "Jupiter",
                "Mars"
            ),
            QuestionEntity(
                12,
                "Science",
                "Water freezes at what temperature in Celsius?",
                "0",
                "10",
                "50",
                "100",
                "0"
            ),
            QuestionEntity(
                13,
                "Science",
                "What gas do humans need to breathe?",
                "Carbon Dioxide",
                "Nitrogen",
                "Oxygen",
                "Hydrogen",
                "Oxygen"
            ),
            QuestionEntity(
                14,
                "Science",
                "What is the center of our solar system?",
                "The Moon",
                "Mars",
                "The Sun",
                "Earth",
                "The Sun"
            ),
            QuestionEntity(
                15,
                "Science",
                "How many legs does an insect have?",
                "4",
                "6",
                "8",
                "10",
                "6"
            ),
            QuestionEntity(
                16,
                "Science",
                "What part of the plant absorbs water?",
                "Leaf",
                "Flower",
                "Root",
                "Stem",
                "Root"
            ),
            QuestionEntity(
                17,
                "Science",
                "What is H2O commonly known as?",
                "Salt",
                "Water",
                "Oxygen",
                "Hydrogen",
                "Water"
            ),
            QuestionEntity(
                18,
                "Science",
                "What force pulls objects toward Earth?",
                "Magnetism",
                "Light",
                "Gravity",
                "Heat",
                "Gravity"
            ),
            QuestionEntity(
                19,
                "Science",
                "Which organ pumps blood through the body?",
                "Lungs",
                "Brain",
                "Heart",
                "Liver",
                "Heart"
            ),
            QuestionEntity(
                20,
                "Science",
                "Which planet is the largest in our solar system?",
                "Earth",
                "Saturn",
                "Jupiter",
                "Neptune",
                "Jupiter"
            ),

            QuestionEntity(
                21,
                "History",
                "Who discovered America?",
                "Columbus",
                "Newton",
                "Einstein",
                "Galileo",
                "Columbus"
            ),
            QuestionEntity(
                22,
                "History",
                "In which year did World War II end?",
                "1943",
                "1945",
                "1950",
                "1960",
                "1945"
            ),
            QuestionEntity(
                23,
                "History",
                "Who was the first president of the United States?",
                "Abraham Lincoln",
                "George Washington",
                "John Adams",
                "Thomas Jefferson",
                "George Washington"
            ),
            QuestionEntity(
                24,
                "History",
                "The pyramids were built in which country?",
                "Greece",
                "Rome",
                "Egypt",
                "India",
                "Egypt"
            ),
            QuestionEntity(
                25,
                "History",
                "Which wall fell in 1989?",
                "Great Wall of China",
                "Berlin Wall",
                "Hadrian's Wall",
                "Wall of Troy",
                "Berlin Wall"
            ),
            QuestionEntity(
                26,
                "History",
                "Who was known as the Maid of Orleans?",
                "Cleopatra",
                "Joan of Arc",
                "Queen Victoria",
                "Marie Curie",
                "Joan of Arc"
            ),
            QuestionEntity(
                27,
                "History",
                "Which ship sank in 1912 after hitting an iceberg?",
                "Britannic",
                "Mayflower",
                "Titanic",
                "Endeavour",
                "Titanic"
            ),
            QuestionEntity(
                28,
                "History",
                "Which ancient civilization built the Colosseum?",
                "Greek",
                "Roman",
                "Egyptian",
                "Persian",
                "Roman"
            ),
            QuestionEntity(
                29,
                "History",
                "Who wrote the Declaration of Independence?",
                "George Washington",
                "Benjamin Franklin",
                "Thomas Jefferson",
                "James Madison",
                "Thomas Jefferson"
            ),
            QuestionEntity(
                30,
                "History",
                "In which century did Christopher Columbus reach the Americas?",
                "13th",
                "14th",
                "15th",
                "16th",
                "15th"
            )
        )
    }
}