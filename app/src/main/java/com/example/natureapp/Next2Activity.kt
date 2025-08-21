package com.example.natureapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class Next2Activity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_next2)

        val btnNext = findViewById<Button>(R.id.btnNext2)

        btnNext.setOnClickListener {
            Toast.makeText(this, "Next button clicked!", Toast.LENGTH_SHORT).show()
        }
        btnNext.setOnClickListener {
            // Navigate to Next2Activity
            val intent = Intent(this, Getstartedactivity::class.java)
            startActivity(intent)
        }
    }
}

