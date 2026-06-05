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
    HOME,
    CASE,
    PUZZLE_LAB,
    PROFILE
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                var currentScreen by remember { mutableStateOf(Screen.HOME) }
                var currentCase by remember { mutableStateOf<Case?>(null) }
                val playerProfile by remember { mutableStateOf(PlayerProfile(
                    name = "Amresh",
                    rank = DetectiveRank.ROOKIE,
                    xp = 120,
                    selectedPet = Pet.BISCUIT
                )) }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    when (currentScreen) {
                        Screen.HOME -> {
                            HomeScreen(
                                playerRank = playerProfile.rank,
                                playerXp = playerProfile.xp,
                                onRegionClick = { region ->
                                    if ((region == Region.ACADEMY_GROUNDS) || (region == Region.CITY_DISTRICT)) {
                                        currentCase = Case(
                                            id = "museum_heist",
                                            title = "The Midnight Museum Heist",
                                            region = Region.CITY_DISTRICT,
                                            difficulty = 2,
                                            description = "The Amberstone Necklace vanishes during a 3-minute blackout at the Metropolitan Museum. The Academy Chief needs you to solve this immediately."
                                        )
                                        currentScreen = Screen.CASE
                                    }
                                },
                                onPuzzleLabClick = {
                                    currentScreen = Screen.PUZZLE_LAB
                                },
                                onProfileClick = {
                                    currentScreen = Screen.PROFILE
                                }
                            )
                        }
                        Screen.CASE -> {
                            CaseScreen(
                                case = currentCase!!,
                                onExit = {
                                    currentCase = null
                                    currentScreen = Screen.HOME
                                }
                            )
                        }
                        Screen.PUZZLE_LAB -> {
                            PuzzleLabScreen(
                                onBack = {
                                    currentScreen = Screen.HOME
                                }
                            )
                        }
                        Screen.PROFILE -> {
                            ProfileScreen(
                                profile = playerProfile,
                                onBack = {
                                    currentScreen = Screen.HOME
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
