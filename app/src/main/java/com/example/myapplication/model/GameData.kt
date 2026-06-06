package com.example.myapplication.model

object GameData {
    val academyGroundsLevels = listOf(
        CaseLevel(
            levelNumber = 1,
            title = "The Missing Badge",
            difficulty = Difficulty.EASY,
            xpReward = 100,
            coinReward = 20,
            questions = listOf(
                QuizQuestion(
                    "Where was the badge last seen?",
                    listOf("Locker Room", "Library", "Cafeteria"),
                    0
                ),
                QuizQuestion(
                    "Who had the locker key?",
                    listOf("The Janitor", "The Coach", "The Cadet"),
                    1
                )
            )
        ),
        CaseLevel(
            levelNumber = 2,
            title = "Midnight Prankster",
            difficulty = Difficulty.MEDIUM,
            xpReward = 200,
            coinReward = 50,
            questions = listOf(
                QuizQuestion(
                    "What color was the paint splash?",
                    listOf("Red", "Blue", "Green", "Yellow"),
                    2
                ),
                QuizQuestion(
                    "At what time did the alarm ring?",
                    listOf("10 PM", "12 AM", "2 AM", "4 AM"),
                    1
                ),
                QuizQuestion(
                    "Which suspect has green paint on their shoes?",
                    listOf("Suspect A", "Suspect B", "Suspect C"),
                    0
                )
            )
        )
    )
}
