package com.example.abc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class activity_Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Get buttons by ID
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val btnItinerary = findViewById<Button>(R.id.btnItinerary)
        val btnProfile = findViewById<Button>(R.id.btnProfile)

        // ✅ 1️⃣ Search Places Activity
        btnSearch.setOnClickListener {
            val intent = Intent(this, activity_search::class.java)
            startActivity(intent)
        }

        // ✅ 2️⃣ View Itinerary Activity
        btnItinerary.setOnClickListener {
            val intent = Intent(this, activity_itinerary::class.java)
            startActivity(intent)
        }

        // ✅ 3️⃣ Open Details Page (Profile or Last Page)
        btnProfile.setOnClickListener {
            val intent = Intent(this, activity_details::class.java)
            startActivity(intent)
        }
    }
}
