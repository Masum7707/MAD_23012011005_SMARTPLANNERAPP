package com.example.abc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class activity_itinerary : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_itinerary)

        val tvItinerary = findViewById<TextView>(R.id.tvItinerary)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)
        val btnExitItinerary = findViewById<Button>(R.id.btnExitItinerary)

        val itineraryText = """
            ✈️ 3-Day Goa Trip Plan
            
            🗓️ Day 1:
            - Arrive in Goa
            - Visit Baga Beach
            - Explore Calangute Market
            - Dinner at a seaside restaurant
            
            🗓️ Day 2:
            - Water sports at Anjuna Beach
            - Visit Aguada Fort
            - Enjoy sunset at Chapora Fort
            - Nightlife at Tito’s Club
            
            🗓️ Day 3:
            - Visit Old Goa Churches
            - Explore Spice Plantation
            - Shopping at Panjim
            - Return Journey 🚌
        """.trimIndent()

        tvItinerary.text = itineraryText

        btnBackHome.setOnClickListener {
            startActivity(Intent(this, activity_Home::class.java))
            finish()
        }

        btnExitItinerary.setOnClickListener {
            finishAffinity()
        }
    }
}
