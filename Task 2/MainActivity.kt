package com.example.task2_button

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnClick = findViewById<Button>(R.id.btnClick)

        btnClick.setOnClickListener {
            Toast.makeText(this, "Button clicked! Welcome to Cognifyz!", Toast.LENGTH_SHORT).show()
        }
    }
}