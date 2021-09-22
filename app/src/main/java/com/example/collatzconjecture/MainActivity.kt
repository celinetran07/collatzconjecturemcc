package com.example.collatzconjecture

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var number: Int = 0

        if (number > 0) {
            while (number != 1) {
                println(number)
                if (number % 2 == 0) {
                    number /= 2
                } else {
                    number = 3 * number + 1
                }
            }
            println(1)
        }
        else{
            //print error using toast
            println("Please use a positive integer bigger than 0!")
        }
    }
}