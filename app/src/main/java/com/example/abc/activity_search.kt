package com.example.abc

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class activity_search : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val etQuery = findViewById<EditText>(R.id.etQuery)
        val btnDoSearch = findViewById<Button>(R.id.btnDoSearch)
        val tvResults = findViewById<TextView>(R.id.tvResults)
        val resultsContainer = findViewById<LinearLayout>(R.id.resultsContainer)

        btnDoSearch.setOnClickListener {
            val query = etQuery.text.toString().trim().lowercase()
            resultsContainer.removeAllViews()

            if (query.isEmpty()) {
                Toast.makeText(this, "Please enter a search term", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val places = getPlaces(query)

            if (places.isEmpty()) {
                tvResults.text = "No places found for \"$query\""
            } else {
                tvResults.text = "Found ${places.size} places:"
                for (place in places) {
                    val btn = Button(this)
                    btn.text = place.name
                    btn.setOnClickListener {
                        val intent = Intent(this, activity_details::class.java)
                        intent.putExtra("PLACE_NAME", place.name)
                        intent.putExtra("PLACE_DESC", place.description)
                        startActivity(intent)
                    }
                    resultsContainer.addView(btn)
                }
            }
        }
    }

    // Place model
    data class Place(val name: String, val description: String)

    // Function to get places by category
    private fun getPlaces(query: String): List<Place> {
        return when {
            query.contains("beach") -> listOf(
                Place("Goa Beach", "Famous for nightlife and water sports."),
                Place("Marina Beach", "Second longest beach in the world, Chennai."),
                Place("Kovalam Beach", "Beautiful sunset view, Kerala."),
                Place("Juhu Beach", "Popular Mumbai beach with food stalls.")
            )
            query.contains("temple") -> listOf(
                Place("Somnath Temple", "One of the 12 Jyotirlingas, Gujarat."),
                Place("Meenakshi Temple", "Famous Dravidian architecture, Madurai."),
                Place("Golden Temple", "Sacred Sikh shrine, Amritsar."),
                Place("Tirupati Balaji", "Renowned hill temple in Andhra Pradesh.")
            )
            query.contains("museum") -> listOf(
                Place("Indian Museum", "Oldest museum in India, Kolkata."),
                Place("National Museum", "Rich art & history collection, Delhi."),
                Place("Salar Jung Museum", "One of the three National Museums, Hyderabad."),
                Place("Government Museum", "Located in Chennai, famous artifacts.")
            )
            query.contains("hill") || query.contains("mountain") -> listOf(
                Place("Manali", "Snowy mountains and adventure sports."),
                Place("Ooty", "Beautiful gardens and lakes in Tamil Nadu."),
                Place("Munnar", "Tea plantations and cool weather, Kerala."),
                Place("Darjeeling", "Famous for Toy Train and tea estates.")
            )
            else -> emptyList()
        }
    }
}
