package com.example.natureapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnSignIn: Button
    private lateinit var tvSignUp: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login) // 🔑 use your XML file name here

        // Bind views
        etEmail = findViewById(R.id.emailInput)
        etPassword = findViewById(R.id.passwordInput)
        btnSignIn = findViewById(R.id.logininBtn)
        tvSignUp = findViewById(R.id.signUpBtn)

        // Handle Sign In button click
        btnSignIn.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()


        }
        btnSignIn.setOnClickListener {
            // Navigate to Next2Activity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        // Handle Sign Up text click

    }
}
