package com.example.natureapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MessagesActivity : AppCompatActivity() {

    private lateinit var messagesRecycler: RecyclerView
    private lateinit var adapter: MessageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messages)

        // 🔹 RecyclerView setup
        messagesRecycler = findViewById(R.id.messagesRecycler)
        messagesRecycler.layoutManager = LinearLayoutManager(this)

        val messages = listOf(
            Message("Hi! How are you?"),
            Message("I'm fine, thanks!"),
            Message("Are you coming to Paris?"),
            Message("Yes, next week!")
        )

        adapter = MessageAdapter(messages)
        messagesRecycler.adapter = adapter

        // 🔹 Bottom Navigation Setup
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavi)

        // Set selected item to messages
        bottomNav.selectedItemId = R.id.nav_messages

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
                    // Already in MessagesActivity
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
    }
}

// 🔹 Message data class
data class Message(val text: String)

// 🔹 RecyclerView Adapter
class MessageAdapter(private val items: List<Message>) : RecyclerView.Adapter<MessageAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        val tvMessage: android.widget.TextView = itemView.findViewById(R.id.tvMessage)
    }

    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): ViewHolder {
        val view = android.view.LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.tvMessage.text = items[position].text
    }

    override fun getItemCount() = items.size
}
