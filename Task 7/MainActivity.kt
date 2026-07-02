package com.example.task7_database

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)

        val etName    = findViewById<EditText>(R.id.etName)
        val etEmail   = findViewById<EditText>(R.id.etEmail)
        val btnSave   = findViewById<Button>(R.id.btnSave)
        val btnLoad   = findViewById<Button>(R.id.btnLoad)
        val btnClear  = findViewById<Button>(R.id.btnClear)
        val tvResults = findViewById<TextView>(R.id.tvResults)

        btnSave.setOnClickListener {
            val name  = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val id = db.insertUser(name, email)
            Toast.makeText(this, "Saved with ID: $id", Toast.LENGTH_SHORT).show()
            etName.text.clear()
            etEmail.text.clear()
        }

        btnLoad.setOnClickListener {
            val users = db.getAllUsers()
            tvResults.text = if (users.isEmpty()) "No records found."
                             else users.joinToString("\n")
        }

        btnClear.setOnClickListener {
            val count = db.deleteAllUsers()
            tvResults.text = ""
            Toast.makeText(this, "Deleted $count record(s)", Toast.LENGTH_SHORT).show()
        }
    }
}