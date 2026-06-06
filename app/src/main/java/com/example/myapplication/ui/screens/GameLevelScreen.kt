package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.model.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameLevelScreen(
    level: CaseLevel,
    playerCoins: Int,
    playerLives: Int,
    viewModel: LevelViewModel = viewModel(),
    onComplete: (Int, Int) -> Unit,
    onGameOver: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(level) {
        viewModel.startLevel(level, playerLives, playerCoins)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Level ${level.levelNumber}: ${level.difficulty}") },
                actions = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("❤️", fontSize = 20.sp)
                        Text(
                            text = if (uiState is LevelUiState.Playing) (uiState as LevelUiState.Playing).lives.toString() else "0",
                            modifier = Modifier.padding(start = 4.dp, end = 16.dp)
                        )
                        Text("💰", fontSize = 20.sp)
                        Text(
                            text = if (uiState is LevelUiState.Playing) (uiState as LevelUiState.Playing).coins.toString() else "0",
                            modifier = Modifier.padding(start = 4.dp, end = 16.dp)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            when (val state = uiState) {
                is LevelUiState.Playing -> {
                    val question = level.questions[state.currentQuestionIndex]
                    QuizView(
                        question = question,
                        onAnswer = { viewModel.submitAnswer(it) },
                        onSkip = { viewModel.skipQuestion() },
                        canSkip = state.coins >= 50
                    )
                }
                is LevelUiState.LevelComplete -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("LEVEL COMPLETE!", style = MaterialTheme.typography.displayMedium, color = Color(0xFF4CAF50))
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(onClick = { onComplete(state.xpEarned, state.coinsEarned) }) {
                            Text("CONTINUE")
                        }
                    }
                }
                is LevelUiState.GameOver -> {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("OUT OF LIVES!", style = MaterialTheme.typography.displayMedium, color = Color.Red)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Watch an ad to get 1 more life and continue?", textAlign = TextAlign.Center)
                        Spacer(modifier = Modifier.height(32.dp))
                        Button(onClick = onGameOver, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
                            Text("WATCH AD (REFILL)")
                        }
                    }
                }
                else -> { CircularProgressIndicator(modifier = Modifier.align(Alignment.Center)) }
            }
        }
    }
}

@Composable
fun QuizView(
    question: QuizQuestion,
    onAnswer: (Int) -> Unit,
    onSkip: () -> Unit,
    canSkip: Boolean
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = question.question,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        question.options.forEachIndexed { index, option ->
            Button(
                onClick = { onAnswer(index) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondaryContainer, contentColor = MaterialTheme.colorScheme.onSecondaryContainer)
            ) {
                Text(option, modifier = Modifier.padding(8.dp))
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        if (canSkip) {
            TextButton(onClick = onSkip) {
                Text("Skip Question (Costs 50 💰)")
            }
        }
    }
}
