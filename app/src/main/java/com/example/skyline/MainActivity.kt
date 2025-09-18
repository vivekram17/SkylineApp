package com.example.skyline

import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.skyline.databinding.ActivityMainBinding

class MainActivity : ComponentActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout using ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupFlightInfo()
        setupDepartureInfo()
        setupArrivalInfo()
    }

    private fun setupFlightInfo() {
        binding.flightNumberText.text = "Flight Number: AC123"
    }

    private fun setupDepartureInfo() {
        binding.departureAirportText.text = "Airport: YYZ"
        binding.departureTimeText.text = "Time: 09:00 AM"
    }

    private fun setupArrivalInfo() {
        binding.arrivalAirportText.text = "Airport: FRA"
        binding.arrivalTimeText.text = "Time: 11:30 PM (Next Day)"
    }
}


