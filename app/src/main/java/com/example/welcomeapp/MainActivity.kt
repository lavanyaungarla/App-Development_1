package com.example.welcomeapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

/** A simple welcome screen for the Android development starter app. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val getStartedButton = findViewById<Button>(R.id.getStartedButton)
        getStartedButton.setOnClickListener {
            Toast.makeText(
                this,
                getString(R.string.get_started_toast),
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
