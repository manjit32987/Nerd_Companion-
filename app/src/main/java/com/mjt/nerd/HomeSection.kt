package com.mjt.nerd

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView

class HomeSection(context: Context) {

    // Inflated view from home_page.xml
    val view: View = LayoutInflater.from(context).inflate(R.layout.activity_home_section, null)

    // Card views
    private val cardStopwatch: CardView = view.findViewById(R.id.cardStopwatch)
    private val cardCountdown: CardView = view.findViewById(R.id.cardCountdown)
    private val cardAlarm: CardView = view.findViewById(R.id.cardAlarm)

    init {
        cardStopwatch.setOnClickListener {
            // TODO: Replace with actual stopwatch logic
            Toast.makeText(context, "Stopwatch clicked", Toast.LENGTH_SHORT).show()
            // Example: send Bluetooth signal here
            // bluetoothHelper.send("STOPWATCH_START")
        }

        cardCountdown.setOnClickListener {
            // Show dialog to select countdown time
            showCountdownDialog(context)
        }

        cardAlarm.setOnClickListener {
            // TODO: Replace with actual alarm logic
            Toast.makeText(context, "Alarm clicked", Toast.LENGTH_SHORT).show()
            // Example: send Bluetooth signal here
            // bluetoothHelper.send("ALARM_SET")
        }
    }

    private fun showCountdownDialog(context: Context) {
        val times = arrayOf("5 min", "10 min", "20 min", "30 min")
        val builder = AlertDialog.Builder(context)
        builder.setTitle("Select Countdown Time")
        builder.setItems(times) { _, which ->
            val selected = times[which]
            Toast.makeText(context, "Countdown: $selected", Toast.LENGTH_SHORT).show()
            // TODO: send Bluetooth signal here with selected time
            // Example: bluetoothHelper.send("COUNTDOWN:$selected")
        }
        builder.setNegativeButton("Cancel", null)
        builder.show()
    }
}
