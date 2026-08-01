package com.example.propela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.propela.ui.theme.PropelaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // 1. Esto le dice a Android que use TODA la pantalla (detrás de la barra de estado)
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            PropelaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Transparent // 2. Quitamos el fondo blanco base
                ) {
                    AppNavigation()
                }
            }
        }
    }
}