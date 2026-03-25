package za.co.emeris.st10470564.icetask3

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

private const val TAG = "Player Data"

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Link the code to the XML layout elements
        val ageInput = findViewById<EditText>(R.id.ageInput)
        val calculateButton = findViewById<Button>(R.id.calculateButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        // 2. Log some initial data as you had before
        val name = "smalls"
        Log.v(TAG, "Player Name: $name")

        // 3. Set up the button to perform calculations when clicked
        calculateButton.setOnClickListener {
            val ageString = ageInput.text.toString()

            if (ageString.isNotEmpty()) {
                val age = ageString.toInt()

                // Calculations
                val yearsTo100 = 100 - age
                val ageInMonths = age * 12
                val ageInDays = age * 365
                val remainder = age % 5

                // Output formatting
                val output = """
                    Years until 100: $yearsTo100
                    Age in months: $ageInMonths
                    Age in days: $ageInDays
                    Remainder when divided by 5: $remainder
                """.trimIndent()

                resultText.text = output
            } else {
                // This is the 'else' that was causing the error before
                resultText.text = "Please enter your age"
            }
        }
    }
}
