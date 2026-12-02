package com.example.gifts

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var isOpen = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val imgShape = findViewById<ImageView>(R.id.imgShape)
        val btnOpen = findViewById<Button>(R.id.btnOpen)

        fun updateUI() {
            if (isOpen) {
                imgShape.setImageResource(R.drawable.ic_gift_open)
                btnOpen.setText(R.string.btn_close_gift)
            } else {
                imgShape.setImageResource(R.drawable.ic_gift_closed)
                btnOpen.setText(R.string.btn_open_gift)
            }
        }

        imgShape.setOnClickListener {
            isOpen = !isOpen
            updateUI()
        }

        btnOpen.setOnClickListener {
            isOpen = !isOpen
            updateUI()
        }
    }
}
