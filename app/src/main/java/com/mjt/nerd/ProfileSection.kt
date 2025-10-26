package com.mjt.nerd

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import android.widget.Toast

class ProfileSection(context: Context) {

    val view: View = LayoutInflater.from(context).inflate(R.layout.activity_profile_section , null)

    private val emojiProfile: TextView = view.findViewById(R.id.emojiProfile)
    private val settingsProfile: TextView = view.findViewById(R.id.settingsProfile)

    init {
        // Emoji click example
        emojiProfile.setOnClickListener {
            Toast.makeText(context, "Hello from your robot!", Toast.LENGTH_SHORT).show()
        }

        // Settings click example
        settingsProfile.setOnClickListener {
            Toast.makeText(context, "Settings clicked", Toast.LENGTH_SHORT).show()
            // TODO: open settings or theme options
        }
    }
}
