package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val viewModel: CalculatorViewModel by viewModels()

    private lateinit var num1: EditText
    private lateinit var num2: EditText
    private lateinit var result: TextView

    private lateinit var btnAdd: Button
    private lateinit var btnSub: Button
    private lateinit var btnMul: Button
    private lateinit var btnDiv: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        num1 = findViewById(R.id.tvNum1)
        num2 = findViewById(R.id.tvNum2)
        result = findViewById(R.id.tvResult)

        btnAdd = findViewById(R.id.btnAdd)
        btnSub = findViewById(R.id.btnSub)
        btnMul = findViewById(R.id.btnMul)
        btnDiv = findViewById(R.id.btnDiv)

        btnAdd.setOnClickListener { triggerCalculation("+") }
        btnSub.setOnClickListener { triggerCalculation("-") }
        btnMul.setOnClickListener { triggerCalculation("*") }
        btnDiv.setOnClickListener { triggerCalculation("/") }

        observeUiState()
    }

    private fun triggerCalculation(operator: String) {
        viewModel.calculate(
            firstInput = num1.text.toString(),
            secondInput = num2.text.toString(),
            operator = operator
        )
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    result.text = state.resultText
                }
            }
        }
    }
}