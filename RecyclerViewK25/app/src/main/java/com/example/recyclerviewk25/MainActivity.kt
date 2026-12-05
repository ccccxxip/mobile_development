package com.example.recyclerviewk25

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val colorsList = mutableListOf(
            getColor(R.color.palette_red),
            getColor(R.color.palette_pink),
            getColor(R.color.palette_purple),
            getColor(R.color.palette_deep_purple),
            getColor(R.color.palette_indigo),
            getColor(R.color.palette_blue),
            getColor(R.color.palette_cyan),
            getColor(R.color.palette_teal),
            getColor(R.color.palette_green),
            getColor(R.color.palette_yellow),
            getColor(R.color.palette_orange),
            getColor(R.color.palette_deep_orange)
        )

        val rv = findViewById<RecyclerView>(R.id.rview)
        val colorAdapter = ColorAdapter(LayoutInflater.from(this))

        rv.layoutManager = LinearLayoutManager(this)
        rv.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))
        rv.itemAnimator = DefaultItemAnimator()

        colorAdapter.submitList(colorsList)
        rv.adapter = colorAdapter
    }
}
