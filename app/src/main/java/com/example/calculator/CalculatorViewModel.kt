package com.example.calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalculatorViewModel : ViewModel() { // ViewModel survives screen rotation so calculation state isn't lost on Activity recreation

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun calculate(firstInput: String, secondInput: String, operator: String) { // Safely parse inputs to Double so blank or non-numeric text returns null instead of crashing
        val number1 = firstInput.trim().toDoubleOrNull()
        val number2 = secondInput.trim().toDoubleOrNull()

        if (number1 == null || number2 == null) {
            _uiState.update {
                it.copy(
                    resultText = "Please enter valid numbers",
                    isError = true
                )
            }
            return
        }

        if (operator == "/" && number2 == 0.0) {
            _uiState.update {
                it.copy(
                    resultText = "Cannot divide by zero",
                    isError = true
                )
            }
            return
        }

        val rawResult = when (operator) {
            "+" -> number1 + number2
            "-" -> number1 - number2
            "*" -> number1 * number2
            "/" -> number1 / number2
            else -> return
        }

        val formattedResult = if (rawResult % 1.0 == 0.0) {
            rawResult.toLong().toString()
        } else {
            rawResult.toString()
        }

        _uiState.update { // Emit updated state so observing UI refreshes automatically
            it.copy(
                resultText = formattedResult,
                isError = false
            )
        }
    }
}