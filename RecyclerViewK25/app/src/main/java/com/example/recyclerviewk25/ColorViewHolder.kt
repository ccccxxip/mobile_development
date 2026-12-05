package com.example.recyclerviewk25

import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ColorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val tv: TextView = itemView.findViewById(R.id.color)
    private var currentColor: Int = 0

    init {
        itemView.setOnClickListener {
            val hexColor = String.format("#%08X", currentColor)
            Toast.makeText(itemView.context, "Цвет: $hexColor", Toast.LENGTH_SHORT).show()
        }
    }

    fun bindTo(color: Int) {
        currentColor = color
        tv.setBackgroundColor(color)
        tv.text = itemView.context.getString(R.string.template, color)
    }
}
