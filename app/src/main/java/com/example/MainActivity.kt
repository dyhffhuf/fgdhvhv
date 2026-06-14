package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ui.screens.AppNavigationContainer
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable high-fidelity edge-to-edge rendering matching physical screen boundaries
        enableEdgeToEdge()
        
        setContent {
            MyApplicationTheme {
                AppNavigationContainer()
            }
        }
    }
}
