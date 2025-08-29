package com.example.natureapp
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast


class LocationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        val seeOnMapBtn: Button = findViewById(R.id.seeOnMapBtn)
        val Continue: Button = findViewById(R.id.Continue)
        seeOnMapBtn.setOnClickListener {
            Toast.makeText(this, "Opening map...", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to Google Maps Activity
        }
        val backBtn: ImageView = findViewById(R.id.backBtn)
        backBtn.setOnClickListener {
            finish()  // closes this activity and returns to previous screen (HomeActivity)
        }
        Continue.setOnClickListener {
            startActivity(Intent(this, BookingDetailsActivity::class.java))
        }
    }
}
