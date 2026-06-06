package com.example.myapplication.model

data class PlayerProfile(
    val name: String = "Cadet",
    val avatar: String = "🕵️",
    val rank: DetectiveRank = DetectiveRank.ROOKIE,
    val xp: Int = 0,
    val coins: Int = 100,
    val lives: Int = 5,
    val maxLives: Int = 5,
    val currentLevel: Int = 1,
    val unlockedCategories: List<String> = listOf("academy_grounds")
)
