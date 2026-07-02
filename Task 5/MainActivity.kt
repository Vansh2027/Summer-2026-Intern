package com.example.task5_fetchdata

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Simulated dynamic data source
        val dataList = fetchData()

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = DataAdapter(dataList)
    }

    private fun fetchData(): List<DataItem> {
        return listOf(
            DataItem("Android", "Mobile OS by Google"),
            DataItem("Kotlin", "Official Android language"),
            DataItem("Jetpack Compose", "Modern UI toolkit"),
            DataItem("Room", "SQLite abstraction library"),
            DataItem("Retrofit", "HTTP client for Android"),
            DataItem("Hilt", "Dependency injection library"),
            DataItem("Coroutines", "Asynchronous programming"),
            DataItem("LiveData", "Lifecycle-aware observable"),
            DataItem("ViewModel", "UI-related data holder"),
            DataItem("Navigation", "Fragment/activity navigation")
        )
    }
}