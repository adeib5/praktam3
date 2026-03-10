package com.example.praktam3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import com.example.praktam3.model.Game
import com.example.praktam3.model.GameSource
import com.example.praktam3.ui.theme.Praktam3Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Praktam3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF05508C) // background silver
                ) {
                    GameScreen()
                }
            }
        }
    }
}

@Composable
fun GameScreen() {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {
            Text(
                text = "🎮 Daftar Game",
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(GameSource.dummyGame) { game ->
            GameItem(game)
        }

    }
}

@Composable
fun GameItem(game: Game) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFA9A7A7)
        )
    ) {

        Column(modifier = Modifier.padding(12.dp)) {

            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.nama,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = game.nama,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(text = game.deskripsi)

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Tahun: ${game.tahun}",
                style = MaterialTheme.typography.labelMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                )
            ) {
                Text("Join")
            }

        }
    }
}