package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.myapplication.model.*
import com.example.myapplication.ui.screens.*
import com.example.myapplication.ui.theme.MyApplicationTheme

enum class Screen {
    ONBOARDING,
    HOME,
    LEVEL_PLAY,
    GAME_OVER
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                var currentScreen by remember { mutableStateOf(Screen.ONBOARDING) }
                var selectedLevel by remember { mutableStateOf<CaseLevel?>(null) }
                var playerProfile by remember { mutableStateOf(PlayerProfile()) }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    when (currentScreen) {
                        Screen.ONBOARDING -> {
                            OnboardingScreen { name, avatar ->
                                playerProfile = playerProfile.copy(name = name, avatar = avatar)
                                currentScreen = Screen.HOME
                            }
                        }
                        Screen.HOME -> {
                            HomeScreen(
                                playerRank = playerProfile.rank,
                                playerXp = playerProfile.xp,
                                onRegionClick = { region ->
                                    if (region == Region.ACADEMY_GROUNDS) {
                                        // Auto-select current level for Academy
                                        selectedLevel = GameData.academyGroundsLevels.find { it.levelNumber == playerProfile.currentLevel }
                                        currentScreen = Screen.LEVEL_PLAY
                                    }
                                }
                            )
                        }
                        Screen.LEVEL_PLAY -> {
                            selectedLevel?.let { level ->
                                GameLevelScreen(
                                    level = level,
                                    playerCoins = playerProfile.coins,
                                    playerLives = playerProfile.lives,
                                    onComplete = { xp, coins ->
                                        playerProfile = playerProfile.copy(
                                            xp = playerProfile.xp + xp,
                                            coins = playerProfile.coins + coins,
                                            currentLevel = playerProfile.currentLevel + 1
                                        )
                                        currentScreen = Screen.HOME
                                    },
                                    onGameOver = {
                                        // Simulate ad reward
                                        playerProfile = playerProfile.copy(lives = 3)
                                        currentScreen = Screen.LEVEL_PLAY
                                    }
                                )
                            }
                        }
                        else -> {}
                    }
                }
            }
        }
    }
}
