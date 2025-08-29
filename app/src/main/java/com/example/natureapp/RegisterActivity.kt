package com.example.natureapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register) // use your XML filename

        // Get references to views
        val nameInput = findViewById<EditText>(R.id.nameInput)
        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val signUpBtn = findViewById<Button>(R.id.signUp)
        val loginInBtn = findViewById<TextView>(R.id.logininBtn)


     

        // Handle button click
        signUpBtn.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                // For now, just show data
                Toast.makeText(this, "Registered: $name\n$email", Toast.LENGTH_LONG).show()

                // 👉 Later you can save to Firebase or local DB
            }
        }
        loginInBtn.setOnClickListener {
            Toast.makeText(this, "Go to Login Screen", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}
