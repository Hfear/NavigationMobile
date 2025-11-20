package com.example.birdwatching

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.birdwatching.ui.theme.BirdWatchingTheme

enum class BirdScreen {
    Home,
    Contact
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BirdWatchingTheme {
                BirdApp()
            }
        }
    }
}