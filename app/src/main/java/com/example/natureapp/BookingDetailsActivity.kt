package com.example.natureapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BookingDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_details)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val tvCancel = findViewById<TextView>(R.id.tvCancel)
        val btnPayNow = findViewById<Button>(R.id.btnPayNow)

        btnBack.setOnClickListener { finish() }
        tvCancel.setOnClickListener { finish() }

        btnPayNow.setOnClickListener {
            startActivity(Intent(this, PaymentDetailsActivity::class.java))
        }
        val backBtn: ImageView = findViewById(R.id.btnBack)
        backBtn.setOnClickListener {
            finish()  // closes this activity and returns to previous screen (HomeActivity)
        }


    }
}
