package com.example.natureapp

import android.content.Intent
import android.os.Bundle
import android.widget.CalendarView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class ScheduleActivity : AppCompatActivity() {

    private lateinit var calendarView: CalendarView
    private lateinit var scheduleRecycler: RecyclerView
    private lateinit var scheduleAdapter: ScheduleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendar)

        calendarView = findViewById(R.id.calender)
        scheduleRecycler = findViewById(R.id.shedule)

        // 🔹 Setup Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavi)

        // Set selected item to Schedule by default
        bottomNav.selectedItemId = R.id.nav_calendar

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(0, 0)
                    item.isChecked = true
                    true
                }
                R.id.nav_calendar -> {
                    // Already here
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
                    startActivity(Intent(this, ProfileActivity::class.java))
                    overridePendingTransition(0, 0)
                    item.isChecked = true
                    true
                }
                else -> false
            }
        }

        // 🔹 Sample Data
        val scheduleList = listOf(
            Schedule("New York", "6:00 AM - 7:00 AM"),
            Schedule("Canada", "10:00 AM - 11:00 AM"),
            Schedule("Australia", "12:30 PM - 1:30 PM"),
            Schedule("America", "2:00 PM - 5:00 PM")
        )

        // 🔹 Setup RecyclerView
        scheduleAdapter = ScheduleAdapter(scheduleList)
        scheduleRecycler.layoutManager = LinearLayoutManager(this)
        scheduleRecycler.adapter = scheduleAdapter

        // 🔹 Optional: Calendar Date Change Listener
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            // Filter schedules by selected date if needed
        }
    }
}
