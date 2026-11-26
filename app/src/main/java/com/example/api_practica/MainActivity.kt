package com.example.api_practica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.api_practica.ui.navigation.AppNavigation
import com.example.api_practica.ui.theme.APIPracticaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APIPracticaTheme {
                AppNavigation()
            }
        }
    }
}
