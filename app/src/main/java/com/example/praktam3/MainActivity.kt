package com.example.praktam3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.praktam3.ui.theme.Praktam3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Praktam3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF010409)
                ) {
                    AppNavigation()
                }
            }
        }
    }
}
