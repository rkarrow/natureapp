package com.example.natureapp
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Getstartedactivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_getstarted)

        val btnGetStarted = findViewById<Button>(R.id.btnGetStarted)

        btnGetStarted.setOnClickListener {
            // Navigate to Next1Activity (first onboarding page)
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // optional: close GetStarted so user can’t go back
        }
    }
}
