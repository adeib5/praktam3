package com.example.praktam3.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.praktam3.model.Game
import com.example.praktam3.ui.theme.*

@Composable
fun SuccessView(filteredGames: List<Game>, allGames: List<Game>, onNavigateToCommunity: (Game) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (allGames.isNotEmpty()) {
            item {
                Text("tranding", color = WhiteText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(allGames.take(5)) { game ->
                        Card(
                            modifier = Modifier.width(160.dp),
                            shape = RoundedCornerShape(12.dp),
                            onClick = { onNavigateToCommunity(game) },
                            colors = CardDefaults.cardColors(containerColor = GrayCard)
                        ) {
                            AsyncImage(
                                model = game.imageUrl ?: "",
                                contentDescription = game.nama ?: "",
                                modifier = Modifier.fillMaxWidth().height(100.dp),
                                contentScale = ContentScale.Crop,
                                placeholder = painterResource(id = android.R.drawable.ic_menu_gallery),
                                error = painterResource(id = android.R.drawable.stat_notify_error)
                            )
                        }
                    }
                }
            }
        }
        
        item {
            Text("daftar game", color = WhiteText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }

        if (filteredGames.isEmpty()) {
            item {
                Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                    Text("Game tidak ditemukan ", color = GrayText)
                }
            }
        } else {
            items(filteredGames) { game ->
                GameItem(game, onNavigateToCommunity)
            }
        }
    }
}

@Composable
fun GameItem(game: Game, onNavigateToCommunity: (Game) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = GrayCard),
        onClick = { onNavigateToCommunity(game) },
        border = androidx.compose.foundation.BorderStroke(1.dp, GrayBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            AsyncImage(
                model = game.imageUrl ?: "",
                contentDescription = game.nama ?: "",
                modifier = Modifier.fillMaxWidth().height(180.dp).clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(id = android.R.drawable.ic_menu_gallery),
                error = painterResource(id = android.R.drawable.stat_notify_error)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = game.nama ?: "Tidak Diketahui", color = WhiteText, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(text = game.genre ?: "Aksi", color = PurpleAccent, style = MaterialTheme.typography.labelMedium)
                }
                Text(text = game.tahun ?: "", color = GrayText, style = MaterialTheme.typography.bodySmall)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = game.deskripsi ?: "",
                style = MaterialTheme.typography.bodyMedium,
                color = WhiteText.copy(alpha = 0.7f),
                maxLines = 2,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { onNavigateToCommunity(game) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary, contentColor = OnPurple)
            ) {
                Text("Lihat Komunitas", fontWeight = FontWeight.Bold)
            }
        }
    }
}
