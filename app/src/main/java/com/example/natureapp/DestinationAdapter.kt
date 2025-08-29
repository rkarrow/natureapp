package com.example.natureapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DestinationAdapter(
    private val destinations: List<Destination>
) : RecyclerView.Adapter<DestinationAdapter.DestinationViewHolder>() {

    inner class DestinationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivDestination: ImageView = itemView.findViewById(R.id.destinationImage)
        val tvName: TextView = itemView.findViewById(R.id.destinationTitle)
        val btnBook: Button = itemView.findViewById(R.id.btnBook)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_destination, parent, false)
        return DestinationViewHolder(view)
    }

    override fun onBindViewHolder(holder: DestinationViewHolder, position: Int) {
        val destination = destinations[position]
        holder.ivDestination.setImageResource(destination.imageResId)
        holder.tvName.text = destination.name

        // 🔹 Handle whole card click
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DestinationDetailsActivity::class.java)
            intent.putExtra("destinationName", destination.name)
            context.startActivity(intent)
        }

        // 🔹 Handle Book Now button click
        holder.btnBook.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DestinationDetailsActivity::class.java)
            intent.putExtra("destinationName", destination.name)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = destinations.size
}
