package com.example.natureapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.snackbar.Snackbar

class ProfileActivity : AppCompatActivity() {

    private lateinit var profileImage: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var btnEditProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // 🔹 Initialize Views
        profileImage = findViewById(R.id.profileImage)
        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)
        btnEditProfile = findViewById(R.id.btnEditProfile)

        // 🔹 Set User Data
        tvName.text = "Rashmika Kavindu"
        tvEmail.text = "rashmikak217@gmail.com"
        profileImage.setImageResource(R.drawable.ic_profile)

        btnEditProfile.setOnClickListener {
            startActivity(Intent(this, ProfileEditActivity::class.java))
        }
        val backBtn: ImageView = findViewById(R.id.backBtn)
        backBtn.setOnClickListener {
            finish()  // closes this activity and returns to previous screen (HomeActivity)
        }


        // 🔹 Bottom Navigation Setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavi)

        // Set selected item to Profile
        bottomNav.selectedItemId = R.id.nav_profile

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    overridePendingTransition(0, 0)
                    item.isChecked = true
                    true
                }
                R.id.nav_calendar -> {
                    startActivity(Intent(this, ScheduleActivity::class.java))
                    overridePendingTransition(0, 0)
                    item.isChecked = true
                    true
                }
                R.id.nav_messages -> {
                    startActivity(Intent(this, MessagesActivity::class.java))
                    overridePendingTransition(0, 0)
                    item.isChecked = true
                    true
                }
                R.id.nav_profile -> {
                    // Already in ProfileActivity
                    item.isChecked = true
                    true
                }
                else -> false
            }
        }
    }
}
