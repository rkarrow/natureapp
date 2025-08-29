package com.example.natureapp
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageView


class PaymentSuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_success)

        val backBtn: ImageView = findViewById(R.id.btnBack)
        backBtn.setOnClickListener {
            finish()  // closes this activity and returns to previous screen (HomeActivity)
        }

        // Optional: Button to go back to home

    }

}
