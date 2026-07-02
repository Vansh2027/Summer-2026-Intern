package com.example.task6_form

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName  = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val name  = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            when {
                name.isEmpty()  -> etName.error  = "Name is required"
                email.isEmpty() -> etEmail.error = "Email is required"
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                    etEmail.error = "Enter a valid email"
                phone.isEmpty() -> etPhone.error = "Phone is required"
                else -> {
                    Toast.makeText(
                        this,
                        "Form submitted!\nName: $name\nEmail: $email",
                        Toast.LENGTH_LONG
                    ).show()
                    etName.text.clear()
                    etEmail.text.clear()
                    etPhone.text.clear()
                }
            }
        }
    }
}