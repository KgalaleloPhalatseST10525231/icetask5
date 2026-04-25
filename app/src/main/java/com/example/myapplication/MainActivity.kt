package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnShow = findViewById<Button>(R.id.btnShow)
        val txtResults = findViewById<TextView>(R.id.txtResults)

        // Array of marks
        val marks = arrayOf(78, 45, 62, 90, 33, 55, 81, 40, 67, 29)

        btnShow.setOnClickListener {

            var result = ""
            var passCount = 0
            var failCount = 0

            var highest = marks[0]
            var lowest = marks[0]

            // LOOP through array
            for (mark in marks) {

                // IF statement for pass/fail
                if (mark >= 50) {
                    result += "Mark: $mark -> Pass\n"
                    passCount++
                } else {
                    result += "Mark: $mark -> Fail\n"
                    failCount++
                }

                // Highest
                if (mark > highest) {
                    highest = mark
                }

                // Lowest
                if (mark < lowest) {
                    lowest = mark
                }
            }

            // Function call
            val average = calculateAverage(marks)

            // Final Output
            result += "\nPass: $passCount"
            result += "\nFail: $failCount"
            result += "\nHighest: $highest"
            result += "\nLowest: $lowest"
            result += "\nAverage: %.2f".format(average)

            txtResults.text = result
        }
    }

    // FUNCTION to calculate average
    fun calculateAverage(marks: Array<Int>): Double {
        var sum = 0
        for (mark in marks) {
            sum += mark
        }
        return sum.toDouble() / marks.size
    }
}