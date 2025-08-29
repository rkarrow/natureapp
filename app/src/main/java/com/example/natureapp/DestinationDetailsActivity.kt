package com.example.natureapp


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.natureapp.databinding.ActivityLocationBinding

class DestinationDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.booking_details) // <-- your XML file name

        // Find views
        val destinationImage: ImageView = findViewById(R.id.destinationImage)
        val destinationTitle: TextView = findViewById(R.id.destinationTitle)
        val location: TextView = findViewById(R.id.location)
        val rating: TextView = findViewById(R.id.rating)
        val price: TextView = findViewById(R.id.price)
        val about: TextView = findViewById(R.id.about)
        val bookNowBtn: Button = findViewById(R.id.bookNowBtn)

        // Optionally set values dynamically (for example from intent extras)
        val titleFromIntent = intent.getStringExtra("title")
        val locationFromIntent = intent.getStringExtra("location")
        val priceFromIntent = intent.getStringExtra("price")
        val aboutFromIntent = intent.getStringExtra("about")
        val ratingFromIntent = intent.getStringExtra("rating")

        // Apply data if passed
        titleFromIntent?.let { destinationTitle.text = it }
        locationFromIntent?.let { location.text = "📍 $it" }
        priceFromIntent?.let { price.text = it }
        aboutFromIntent?.let { about.text = it }
        ratingFromIntent?.let { rating.text = it }

        // Default image (you can change based on intent extras)
        destinationImage.setImageResource(R.drawable.ellabridge)

        // Book Now button click
        bookNowBtn.setOnClickListener {
            Toast.makeText(this, "Booking started for ${destinationTitle.text}", Toast.LENGTH_SHORT).show()

            // Example: navigate to booking activity
            val intent = Intent(this, DestinationDetailsActivity::class.java)
            intent.putExtra("destination", destinationTitle.text.toString())
            intent.putExtra("price", price.text.toString())
            startActivity(intent)
        }
        // After setContentView(...)
        val backBtn: ImageView = findViewById(R.id.backBtn)
        backBtn.setOnClickListener {
            finish()  // closes this activity and returns to previous screen (HomeActivity)
        }
        bookNowBtn.setOnClickListener {
            Toast.makeText(this, "Booking started for ${destinationTitle.text}", Toast.LENGTH_SHORT).show()

            // Navigate to LocationActivity
            val intent = Intent(this, LocationActivity::class.java)
            intent.putExtra("destination", destinationTitle.text.toString())
            intent.putExtra("price", price.text.toString())
            startActivity(intent)
        }



    }
}
