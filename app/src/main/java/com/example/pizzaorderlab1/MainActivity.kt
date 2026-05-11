package com.example.pizzaorderlab1

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val extraCheese = findViewById<CheckBox>(R.id.checkBox2)
        val jalapeno = findViewById<CheckBox>(R.id.checkBox4)
        val tomato = findViewById<CheckBox>(R.id.checkBox5)
        val ham = findViewById<CheckBox>(R.id.checkBox6)

        val commentInput = findViewById<TextInputEditText>(R.id.commentInput)
        val addButton = findViewById<Button>(R.id.button)
        val resultText = findViewById<TextView>(R.id.resultText)

        addButton.setOnClickListener {
            val selectedIngredients = mutableListOf<String>()

            if (extraCheese.isChecked) {
                selectedIngredients.add("Extra Cheese")
            }

            if (jalapeno.isChecked) {
                selectedIngredients.add("Jalapeno")
            }

            if (tomato.isChecked) {
                selectedIngredients.add("Tomato")
            }

            if (ham.isChecked) {
                selectedIngredients.add("Ham")
            }

            val comment = commentInput.text.toString()

            val orderInfo = StringBuilder()
            orderInfo.append("Your pizza order:\n\n")

            if (selectedIngredients.isEmpty()) {
                orderInfo.append("Ingredients: no extra ingredients\n")
            } else {
                orderInfo.append("Ingredients: ${selectedIngredients.joinToString(", ")}\n")
            }

            if (comment.isBlank()) {
                orderInfo.append("Comment: no comment")
            } else {
                orderInfo.append("Comment: $comment")
            }

            resultText.text = orderInfo.toString()
        }
    }
}