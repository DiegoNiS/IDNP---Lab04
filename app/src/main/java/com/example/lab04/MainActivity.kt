package com.example.lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.*

@Composable
fun DarkColorScheme(): ColorScheme {
    return darkColorScheme(
        primary = Color(0xFFBB86FC),
        secondary = Color(0xFF03DAC5),
        background = Color(0xFF121212),  // Fondo oscuro
        surface = Color(0xFF121212),      // Superficie oscura
        onPrimary = Color.Black,           // Texto en color negro sobre el color primario
        onSecondary = Color.Black,         // Texto en color negro sobre el color secundario
        onBackground = Color.White,        // Texto blanco sobre el fondo oscuro
        onSurface = Color.White            // Texto blanco sobre la superficie oscura
    )
}

@Composable
fun LightColorScheme(): ColorScheme {
    return lightColorScheme(
        primary = Color(0xFF6200EE),
        secondary = Color(0xFF03DAC5),
        background = Color(0xFFFFFFFF),    // Fondo blanco
        surface = Color(0xFFFFFFFF),       // Superficie blanca
        onPrimary = Color.White,            // Texto blanco sobre el color primario
        onSecondary = Color.Black,          // Texto negro sobre el color secundario
        onBackground = Color.Black,         // Texto negro sobre el fondo blanco
        onSurface = Color.Black             // Texto negro sobre la superficie blanca
    )
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = if (isSystemInDarkTheme()) DarkColorScheme() else LightColorScheme()
            ) {
                MyScreen()
            }
        }
    }
}

@Composable
fun MyScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Bienvenido a Jetpack Compose",
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                fontSize = MaterialTheme.typography.headlineLarge.fontSize
            ),
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Button(onClick = { /* Acción del botón */ }) {
            Text(text = "Hacer algo")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColorScheme() else LightColorScheme()
    ) {
        MyScreen()
    }
}
