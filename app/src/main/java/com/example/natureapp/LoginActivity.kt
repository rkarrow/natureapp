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

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
            } else {
                // Here you can validate login (hardcoded example)
                if (email == "rashmikak217@gmail.com" && password == "12345678") {
                    Toast.makeText(this, "Login Successful 🎉", Toast.LENGTH_SHORT).show()

                    // Example: Navigate to another activity
                    val intent = Intent(this, Next1Activity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Invalid email or password ❌", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Handle Sign Up text click
        tvSignUp.setOnClickListener {
            Toast.makeText(this, "Redirecting to Sign Up...", Toast.LENGTH_SHORT).show()


            val intent = Intent(this,RegisterActivity::class.java)
             startActivity(intent)
        }
    }
}
