package com.example.welcomeapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

/**
 * The app's first screen. The Activity connects the XML layout to Kotlin behavior.
 */
class MainActivity : Activity() {
    private var tapCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate the screen described in res/layout/activity_main.xml.
        setContentView(R.layout.activity_main)

        val messageText = findViewById<TextView>(R.id.messageText)
        val progressButton = findViewById<Button>(R.id.progressButton)

        progressButton.setOnClickListener {
            tapCount += 1
            messageText.text = getString(R.string.progress_message, tapCount)
        }
    }
}
