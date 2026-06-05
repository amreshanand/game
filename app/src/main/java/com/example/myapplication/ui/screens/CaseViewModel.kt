package com.example.myapplication.ui.screens

import androidx.lifecycle.ViewModel
import com.example.myapplication.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed class CaseUiState {
    data object Briefing : CaseUiState()
    data object Investigation : CaseUiState()
    data object Interrogation : CaseUiState()
    data object MiniPuzzle : CaseUiState()
    data object Deduction : CaseUiState()
    data class Results(val stars: Int, val xpEarned: Int) : CaseUiState()
}

class CaseViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<CaseUiState>(CaseUiState.Briefing)
    val uiState: StateFlow<CaseUiState> = _uiState.asStateFlow()

    private val _currentCase = MutableStateFlow<Case?>(null)
    val currentCase: StateFlow<Case?> = _currentCase.asStateFlow()

    fun selectCase(case: Case) {
        _currentCase.value = case
        _uiState.value = CaseUiState.Briefing
    }

    fun startInvestigation() {
        _uiState.value = CaseUiState.Investigation
    }

    fun startInterrogation() {
        _uiState.value = CaseUiState.Interrogation
    }

    fun startMiniPuzzle() {
        _uiState.value = CaseUiState.MiniPuzzle
    }

    fun startDeduction() {
        _uiState.value = CaseUiState.Deduction
    }

    fun solveCase(correct: Boolean) {
        if (correct) {
            _uiState.value = CaseUiState.Results(stars = 5, xpEarned = 200)
        } else {
            _uiState.value = CaseUiState.Results(stars = 1, xpEarned = 50)
        }
    }
}
