package com.example.abc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class activity_details : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val btnExit = findViewById<Button>(R.id.btnExit)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)
        val tvPlace = findViewById<TextView>(R.id.tvPlace)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)

        val place = intent.getStringExtra("PLACE_NAME") ?: "Unknown Place"
        val desc = intent.getStringExtra("PLACE_DESC") ?: "No details available."
        tvPlace.text = place
        tvDescription.text = desc

        btnBackHome.setOnClickListener {
            val i = Intent(this, activity_Home::class.java)
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(i)
        }

        btnExit.setOnClickListener {
            finishAffinity() // Exit the app completely
        }
    }
}
