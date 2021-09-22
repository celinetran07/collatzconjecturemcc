package com.example.collatzconjecture

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val calculateConjectureButton = findViewById<Button>(R.id.button)
        val userInput = findViewById<EditText>(R.id.userInputNumberEdit)

        calculateConjectureButton.setOnClickListener {
            if (userInput.text.toString().isNotEmpty()) {
                val userInputInt=userInput.text.toString().toInt()
                calculateConjecture(userInputInt)
            }
        }
    }


    private fun calculateConjecture(userInput: Int): String {
        var stringUserInput = ""
        var userInputNumber = userInput
        if (userInputNumber > 0) {
            while (userInputNumber != 1) {
                println(userInputNumber)
                if (userInputNumber % 2 == 0) {
                    userInputNumber /= 2
                    stringUserInput+= ", $userInputNumber"
                } else {
                    userInputNumber = 3 * userInputNumber + 1
                    stringUserInput+= ", $userInputNumber"
                }
            }
            println(1)
        } else {
            //print error using toast
            println("Please use a positive integer bigger than 0!")
        }
        println(stringUserInput)
        return stringUserInput
    }
}