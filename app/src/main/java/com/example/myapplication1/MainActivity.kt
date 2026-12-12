package com.example.myapplication1
import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val numberInput = findViewById<EditText>(R.id.numberInput)
        val percentInput = findViewById<EditText>(R.id.percentInput)
        val calculateButton = findViewById<Button>(R.id.calculateButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        calculateButton.setOnClickListener {

            val number = numberInput.text.toString().toDoubleOrNull()
            val percent = percentInput.text.toString().toDoubleOrNull()

            if (number != null && percent != null) {

                val result = number * percent / 100

                resultText.text = "Результат: $result"

            } else {
                Toast.makeText(
                    this,
                    "Введіть правильні числа!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
