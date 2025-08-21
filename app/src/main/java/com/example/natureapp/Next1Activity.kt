package com.example.natureapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Next1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_next1)

        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {
            // Navigate to Next2Activity
            val intent = Intent(this, Next2Activity::class.java)
            startActivity(intent)
        }
    }
}
