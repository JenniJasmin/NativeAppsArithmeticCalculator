package com.example.calculator
//UI state representing what the calculator screen should display at any moment
data class CalculatorUiState(
    val resultText: String = "", // Text shown in the output TextView either a formatted answer or an error message
    val isError: Boolean = false // Indicates whether resultText currently holds an error message rather than a normal result
)