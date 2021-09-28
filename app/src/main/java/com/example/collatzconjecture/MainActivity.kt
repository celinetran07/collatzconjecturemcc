package com.example.collatzconjecture

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.TextView

/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 * This app takes the positive integer input by the user and applies the Collatz conjecture on this number.
 * It compares all the numbers input by the user and displays the highest value on top of the page.
 * If the number cannot respect the collatz conjecture, the program prints a message. Also, if the number
 * input by the user is not positive or  zero, it will print an error message Toast.
 */
class MainActivity : AppCompatActivity() {

//  Initialize global variable storing highest value
    private var highestValue=0



    /**
     * onCreate is Overriden. It takes a Bundle as input and starts the program by displaying the GUI.
     * In this method, we use a button listener to keep track of users clicking on the button.
     * This function starts and finds view elements. It also uses sharedPreferences to save the largest number
     * input so far by the user.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        //create instance
        super.onCreate(savedInstanceState)
        //set view
        setContentView(R.layout.activity_main)
        //Get elements from the UI and assign them to variables
        val calculateConjectureButton = findViewById<Button>(R.id.button)
        val userInput = findViewById<EditText>(R.id.userInputNumberEdit)
        val displayNumbers = findViewById<TextView>(R.id.displayNumbersView)
        val highestNumDisplay = findViewById<TextView>(R.id.highestNumberCheckedView)
        //search for the string in the string.xml file.
        val defaultValueText = resources.getString(R.string.highestNumberCheckedText)
        //initialize variable for the saving the highest value input by the user
        val pref = getPreferences(Context.MODE_PRIVATE) ?: return
        //set the default value string for the highest number
        val defaultValue = resources.getString(R.string.highestNumberChecked)
        val highScore = pref.getString(getString(R.string.highestNumberChecked), defaultValue)
        highestNumDisplay.text = "$defaultValueText $highScore"
        //Set a listener when the button to calculate is clicked
        calculateConjectureButton.setOnClickListener {
            //Checks if the user input is not empty before calculating and displaying the conjecture result
            if (userInput.text.toString().isNotEmpty()) {
                //Takes the user input from the GUI
                val userInputInt=userInput.text.toString().toInt()
                println(calculateConjecture(userInputInt))
                //Calculate the Collatz conjecture with the provided user input
                displayNumbers.text = calculateConjecture(userInputInt)
                //Find the highest number input by calling the function
                findHighestNumber(userInputInt)
                //Display in the GUI the highest number input by the user
                highestNumDisplay.text=defaultValueText +"$highestValue"
            }
        }
    }
    /**
    *This function checks if the user input is higher than the current highest number.
    * Changes the stored highest value to the user's input
    * @param userInput is the user input
    */
    private fun findHighestNumber(userInput: Int){
        if(highestValue<userInput){
            highestValue=userInput;
        }
        else{
            highestValue=highestValue;
        }
    }

    /**
     * onStop is overriden it  stores the user shared preference of highest input.
     * */
    override fun onStop() {
        super.onStop()
        //Get the shared preference
        val sharedPref = getPreferences(Context.MODE_PRIVATE) ?: return
        //Edit the shared preference
        with (sharedPref.edit()) {
            //Assign the Shared Preference
            putString(getString(R.string.highestNumberChecked), "$highestValue")
            commit()
        }
    }

    /**
    * calculateConjecture is a method that takes the user input and calculates the collatz conjecture
    * @param userInput The user input
    * @return a string containing the
     * */
    private fun calculateConjecture(userInput: Int): String {
        //Get the error string from the strings file
        val errorMessage = resources.getString(R.string.errorMessage)
        //Initialize an empty string for user input
        var stringUserInput = ""
        //Assign user input to user input number variable
        var userInputNumber = userInput

        if (userInputNumber > 0) {
            //Make a special case for number 1
            if(userInputNumber==1) {
                stringUserInput = " " + userInputNumber
            }//Loop while we do not reach 1
            while (userInputNumber != 1) {
                //If the number is divisible by two , divide it by two
                if (userInputNumber % 2 == 0) {
                    userInputNumber /= 2
                    //Add to the number to number list string
                    stringUserInput+=  "$userInputNumber "
                } else {
                    //Else if the number is not divisible by 2, multiply it by 3 and add 1
                    userInputNumber = 3 * userInputNumber + 1
                    //Add to the number to number list string
                    stringUserInput+=  "$userInputNumber "
                }
                //contains the space to put between each number
                stringUserInput+=" "
            }



            //Check if the input number breaks the collatz conjecture, the list of numbers does not contain 1
            if(!(stringUserInput.contains("1"))){

                //Get the first part of the error message from strings
                val violateConjectureMessageOne = resources.getString(R.string.violateConjecture1)
                //Get the second part of the error message from strings
                val violateConjectureMessageTwo = resources.getString(R.string.violateConjecture2)
                //Display a Toast message saying that the number violates collatz conjecture
                Toast.makeText(applicationContext, violateConjectureMessageOne + "$userInputNumber "+ violateConjectureMessageTwo, Toast.LENGTH_LONG).show()
            }

        } else {
            //Display error using toast if number is not positive or not an integer
            Toast.makeText(applicationContext,errorMessage, Toast.LENGTH_LONG).show()
        }
       //return list of numbers generated with collatz conjecture
        return stringUserInput
    }


}