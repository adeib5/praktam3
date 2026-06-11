package com.example.praktam3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.praktam3.api.RetrofitClient
import com.example.praktam3.model.Game
import com.example.praktam3.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(onNavigateToCommunity: (Game) -> Unit) {
    var games by remember { mutableStateOf<List<Game>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var isError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var retryTrigger by remember { mutableIntStateOf(0) }

    var searchQuery by remember { mutableStateOf("") }
    val filteredGames = games.filter { 
        it.nama?.contains(searchQuery, ignoreCase = true) == true 
    }

    LaunchedEffect(retryTrigger) {
        try {
            isLoading = true
            isError = false
            delay(1000)
            games = RetrofitClient.instance.getGames()
            isLoading = false
        } catch (e: Exception) {
            isLoading = false
            isError = true
            errorMessage = e.localizedMessage ?: "Gagal memuat data game"
        }
    }

    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(GraySurface)) {
                TopAppBar(
                    title = { Text(" Gamers Hub", fontWeight = FontWeight.Bold) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = GraySurface,
                        titleContentColor = PurplePrimary
                    )
                )

                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    placeholder = { Text("Cari game favoritmu...", color = GrayText) },
                    leadingIcon = { Icon(Icons.Default.Search, tint = PurpleAccent, contentDescription = null) },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = GrayCard,
                        unfocusedContainerColor = GrayCard,
                        disabledContainerColor = GrayCard,
                        focusedIndicatorColor = PurpleAccent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = WhiteText,
                        unfocusedTextColor = WhiteText
                    ),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        },
        containerColor = GrayBackground
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = PurpleAccent)
            } else if (isError) {
                GameErrorView(message = errorMessage, onRetry = { retryTrigger++ })
            } else {
                SuccessView(filteredGames, games, onNavigateToCommunity)
            }
        }
    }
}

@Composable
fun GameErrorView(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("📡", style = MaterialTheme.typography.displayLarge)
        Text("Gagal Memuat Data", color = WhiteText, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = message, textAlign = TextAlign.Center, color = GrayText, style = MaterialTheme.typography.bodySmall)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry, colors = ButtonDefaults.buttonColors(containerColor = PurpleAccent, contentColor = OnPurple)) {
            Text("Coba Lagi")
        }
    }
}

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
