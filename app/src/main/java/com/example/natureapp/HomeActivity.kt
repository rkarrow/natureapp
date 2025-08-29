package com.example.natureapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeActivity : AppCompatActivity() {

    private lateinit var destinationRecycler: RecyclerView
    private lateinit var bottomNavi: BottomNavigationView
    private lateinit var btnBook: Button
    private lateinit var fabSearch: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // ---- Dummy Destinations ----
        val destinations = listOf(
            Destination("Nature Resort", R.drawable.destination1),
            Destination("Family Resort", R.drawable.destination2),
            Destination("Badulu Resort", R.drawable.destination3),
        )

        // RecyclerView setup
        destinationRecycler = findViewById(R.id.destinationRecycler)
        destinationRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        destinationRecycler.adapter = DestinationAdapter(destinations)

        // Book Now button setup
        btnBook = findViewById(R.id.btnBook)
        btnBook.setOnClickListener {
            val intent = Intent(this, DestinationDetailsActivity::class.java)
            startActivity(intent)
        }



        // Bottom Navigation setup
        bottomNavi = findViewById(R.id.bottomNavi)
        bottomNavi.selectedItemId = R.id.nav_home
        bottomNavi.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_calendar -> {
                    startActivity(Intent(this, ScheduleActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_messages -> {
                    startActivity(Intent(this, MessagesActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                else -> false
            }
        }

        // ---- Floating Action Button (Search) ----
        fabSearch = findViewById(R.id.searchFab2)
        fabSearch.setOnClickListener {
            val intent = Intent(this, ActivitySearch::class.java)
            startActivity(intent)
        }
    }
}
