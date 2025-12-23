package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var currentNumber = ""
    private var previousNumber = ""
    private var operation = ""
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)

        // Digit buttons (0-9 and .)
        val digitButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
            R.id.btn8, R.id.btn9, R.id.btnDot
        )

        digitButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                appendNumber((it as Button).text.toString())
            }
        }

        // Operator buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { setOperation("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { setOperation("−") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { setOperation("×") }

        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
        findViewById<Button>(R.id.btnEqual).setOnClickListener { calculate() }
    }

    private fun appendNumber(number: String) {
        if (isNewOperation) {
            currentNumber = ""
            isNewOperation = false
        }
        if (number == "." && currentNumber.contains(".")) return
        currentNumber += number
        tvDisplay.text = currentNumber
    }

    private fun setOperation(op: String) {
        if (currentNumber.isNotEmpty()) {
            previousNumber = currentNumber
            currentNumber = ""
        }
        operation = op
        isNewOperation = true
    }

    private fun calculate() {
        if (previousNumber.isEmpty() || currentNumber.isEmpty() || operation.isEmpty()) return

        val prev = previousNumber.toDouble()
        val curr = currentNumber.toDouble()
        val result = when (operation) {
            "+" -> prev + curr
            "−" -> prev - curr
            "×" -> prev * curr
            else -> 0.0
        }

        currentNumber = result.toString().removeSuffix(".0") // Remove .0 if integer
        tvDisplay.text = currentNumber
        isNewOperation = true
        previousNumber = ""
        operation = ""
    }

    private fun clear() {
        currentNumber = ""
        previousNumber = ""
        operation = ""
        isNewOperation = true
        tvDisplay.text = "0"
    }
}