package com.example.nutritrack_jimin_33557799.data.genAI

sealed interface UiState {

    object Initial: UiState

    object Loading: UiState

    data class Success(val outputText: String): UiState

    data class Error(val errorMessage: String): UiState
}