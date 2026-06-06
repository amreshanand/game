package com.example.myapplication.ui.screens

import androidx.lifecycle.ViewModel
import com.example.myapplication.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed class LevelUiState {
    data object Loading : LevelUiState()
    data class Playing(
        val currentQuestionIndex: Int,
        val lives: Int,
        val coins: Int,
        val showAdPrompt: Boolean = false
    ) : LevelUiState()
    data class LevelComplete(val xpEarned: Int, val coinsEarned: Int) : LevelUiState()
    data object GameOver : LevelUiState() // Redirect to Ad here
}

class LevelViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<LevelUiState>(LevelUiState.Loading)
    val uiState: StateFlow<LevelUiState> = _uiState.asStateFlow()

    private var currentLevel: CaseLevel? = null
    private var lives = 5
    private var coins = 100
    private var currentQuestionIndex = 0

    fun startLevel(level: CaseLevel, playerLives: Int, playerCoins: Int) {
        currentLevel = level
        lives = playerLives
        coins = playerCoins
        currentQuestionIndex = 0
        _uiState.value = LevelUiState.Playing(currentQuestionIndex, lives, coins)
    }

    fun submitAnswer(answerIndex: Int) {
        val level = currentLevel ?: return
        val isCorrect = level.questions[currentQuestionIndex].correctAnswerIndex == answerIndex

        if (isCorrect) {
            if (currentQuestionIndex < level.questions.size - 1) {
                currentQuestionIndex++
                _uiState.value = LevelUiState.Playing(currentQuestionIndex, lives, coins)
            } else {
                _uiState.value = LevelUiState.LevelComplete(level.xpReward, level.coinReward)
            }
        } else {
            lives--
            if (lives <= 0) {
                _uiState.value = LevelUiState.GameOver
            } else {
                _uiState.value = LevelUiState.Playing(currentQuestionIndex, lives, coins)
            }
        }
    }

    fun skipQuestion() {
        if (coins >= 50) {
            coins -= 50
            val level = currentLevel ?: return
            if (currentQuestionIndex < level.questions.size - 1) {
                currentQuestionIndex++
                _uiState.value = LevelUiState.Playing(currentQuestionIndex, lives, coins)
            } else {
                _uiState.value = LevelUiState.LevelComplete(level.xpReward, level.coinReward)
            }
        }
    }
}
