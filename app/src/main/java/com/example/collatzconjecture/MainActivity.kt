package com.example.collatzconjecture

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.TextView


class MainActivity : AppCompatActivity() {

    private var allNumbers : MutableList<Int> = mutableListOf<Int>(0)
    private var highestValue=0
    private var foundHighestNum="None"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val calculateConjectureButton = findViewById<Button>(R.id.button)
        val userInput = findViewById<EditText>(R.id.userInputNumberEdit)
        val displayNumbers = findViewById<TextView>(R.id.displayNumbersView)
        val highestNumDisplay = findViewById<TextView>(R.id.highestNumberCheckedView)
        val defaultValueText = resources.getString(R.string.highestNumberCheckedText)

        val pref = getPreferences(Context.MODE_PRIVATE) ?: return
        val defaultValue = resources.getString(R.string.highestNumberChecked)
        System.out.println("Default value is " + defaultValue)
        val highScore = pref.getString(getString(R.string.highestNumberChecked), defaultValue)
        System.out.println("Highscore value is " + highScore)
        highestNumDisplay.setText(defaultValueText+ " "+ highScore)

        calculateConjectureButton.setOnClickListener {
            if (userInput.text.toString().isNotEmpty()) {
                val userInputInt=userInput.text.toString().toInt()
                calculateConjecture(userInputInt)
                displayNumbers.text = calculateConjecture(userInputInt)
                foundHighestNum=findHighestNumber(userInputInt).toString()
                highestNumDisplay.text = defaultValueText + "$highScore"
            }

        }

    }

    override fun onStop() {
        super.onStop()
        val sharedPref = getPreferences(Context.MODE_PRIVATE) ?: return
        with (sharedPref.edit()) {
            putString(getString(R.string.highestNumberChecked), foundHighestNum)
            commit()
        }
    }
    private fun findHighestNumber(userInputNum : Int) : Int {
        for (i in allNumbers) {

            if(i<userInputNum){
                highestValue=userInputNum
                //println("i is smaller than user input : $i userInputNum is : $userInputNum")
            }
            else if(i>userInputNum){
                highestValue=i
                //println("i is bigger than user input : $i userInputNum is : $userInputNum")
                break
            }
        }
        allNumbers.add(userInputNum)
        println("Highest value is : $highestValue")
        return highestValue
    }

    private fun calculateConjecture(userInput: Int): String {

        var stringUserInput = ""
        var userInputNumber = userInput

        if (userInputNumber > 0) {
            while (userInputNumber != 1) {
                println(userInputNumber)
                if (userInputNumber % 2 == 0) {
                    userInputNumber /= 2
                    stringUserInput+=  "$userInputNumber "
                } else {
                    userInputNumber = 3 * userInputNumber + 1
                    stringUserInput+=  "$userInputNumber "
                }
                stringUserInput+=" "
            }
            //Check if the input number breaks the collatz conjecture, the list of numbers does not contain 1
            if(!stringUserInput.contains("1")){
                val violateConjectureMessageOne = resources.getString(R.string.violateConjecture1)
                val violateConjectureMessageTwo = resources.getString(R.string.violateConjecture2)
                Toast.makeText(applicationContext, violateConjectureMessageOne + "$userInputNumber"+ violateConjectureMessageTwo, Toast.LENGTH_LONG).show()
            }

        } else {
            //print error using toast
            Toast.makeText(applicationContext, "Please use a positive integer bigger than 0!", Toast.LENGTH_LONG).show()
        }
        println(stringUserInput)
        return stringUserInput
    }


}