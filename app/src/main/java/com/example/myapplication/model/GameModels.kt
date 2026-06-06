package com.example.myapplication.model

enum class Difficulty {
    EASY, MEDIUM, HARD
}

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val clue: String? = null
)

data class CaseLevel(
    val levelNumber: Int,
    val title: String,
    val difficulty: Difficulty,
    val questions: List<QuizQuestion>,
    val xpReward: Int,
    val coinReward: Int,
    val isLocked: Boolean = true
)

data class CaseCategory(
    val id: String,
    val name: String,
    val icon: String,
    val levels: List<CaseLevel>,
    val isUnlocked: Boolean = false
)

enum class Region(val regionName: String, val description: String) {
    ACADEMY_GROUNDS("Academy Grounds", "The training facility for new recruits."),
    CITY_DISTRICT("City District", "High-stakes urban mysteries."),
    MUSEUM_ZONE("Museum Zone", "Artefact heists and historical secrets.")
}

enum class DetectiveRank(val rankName: String, val xpRequired: Int) {
    ROOKIE("Rookie", 0),
    JUNIOR("Junior", 500),
    SENIOR("Senior", 1500)
}
