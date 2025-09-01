package com.example.lab_week_01

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameInputField = findViewById<TextInputEditText>(R.id.name_input)
        val studentInputField = findViewById<TextInputEditText>(R.id.student_input)
        val nameSubmit = findViewById<Button>(R.id.name_submit)

        nameSubmit.setOnClickListener {
            val name = nameInputField?.text?.toString()?.trim() ?: ""
            val studentNo = studentInputField?.text?.toString()?.trim() ?: ""

            if (name.isEmpty()) {
                Toast.makeText(this, getString(R.string.name_empty), Toast.LENGTH_LONG).apply {
                    setGravity(Gravity.CENTER, 0, 0)
                    show()
                }
                return@setOnClickListener
            }

            if (studentNo.length != 11 || !studentNo.all { it.isDigit() }) {
                Toast.makeText(this, getString(R.string.student_error), Toast.LENGTH_LONG).apply {
                    setGravity(Gravity.CENTER, 0, 0)
                    show()
                }
                return@setOnClickListener
            }

            nameDisplay.text = "${getString(R.string.name_greet)} $name\n$studentNo"
        }
    }
}
