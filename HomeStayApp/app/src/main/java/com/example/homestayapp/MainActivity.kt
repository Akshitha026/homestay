package com.example.homestayapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import com.example.homestayapp.navigation.AppNavigation

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFFFF6B35),
                    secondary = Color(0xFFFFB347),
                    background = Color(0xFF1A1A2E),
                    surface = Color(0xFF16213E)
                )
            ) {
                AppNavigation()
            }
        }
    }
}