package com.example.unscramble.ui.theme

data class GameUiState(
    val currentScrambledWord: String = "",
    val currentWordCount: Int = 1, // Startet beim 1. Wort
    val score: Int = 0,            // Startet bei 0 Punkten
    val isGuessedWordWrong: Boolean = false,
    val isGameOver: Boolean = false
)