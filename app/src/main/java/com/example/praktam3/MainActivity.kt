package com.example.praktam3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.praktam3.ui.theme.Praktam3Theme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Praktam3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF6F8FA)
                ) {
                    GameScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen() {
    val snackbarHostState = remember { SnackbarHostState() }
    var games by remember { mutableStateOf<List<Game>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var isError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var retryTrigger by remember { mutableIntStateOf(0) }

    LaunchedEffect(retryTrigger) {
        try {
            isLoading = true
            isError = false
            delay(1000)
            games = RetrofitClient.instance.getGames()
            isLoading = false
            isError = false
        } catch (e: Exception) {
            isLoading = false
            isError = true
            errorMessage = e.localizedMessage ?: "Unknown Error"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🎮 Gamers Community", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = Color.Black)
            } else if (isError) {
                ErrorView(message = errorMessage, onRetry = { retryTrigger++ })
            } else {
                SuccessView(games, snackbarHostState)
            }
        }
    }
}

@Composable
fun ErrorView(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "📡", style = MaterialTheme.typography.displayLarge)
        Text("Gagal Memuat Data", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = message, textAlign = TextAlign.Center, color = Color.Red, style = MaterialTheme.typography.bodySmall)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry, colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) {
            Text("Coba Lagi")
        }
    }
}

@Composable
fun SuccessView(games: List<Game>, snackbarHostState: SnackbarHostState) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("🔥 Trending Games", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(games) { game ->
                    Card(modifier = Modifier.width(160.dp), shape = RoundedCornerShape(12.dp)) {
                        AsyncImage(
                            model = game.imageUrl,
                            contentDescription = game.nama,
                            modifier = Modifier.fillMaxWidth().height(100.dp),
                            contentScale = ContentScale.Crop,
                            placeholder = painterResource(id = android.R.drawable.ic_menu_gallery),
                            error = painterResource(id = android.R.drawable.stat_notify_error)
                        )
                    }
                }
            }
        }
        items(games) { game ->
            GameItem(game, snackbarHostState)
        }
    }
}

@Composable
fun GameItem(game: Game, snackbarHostState: SnackbarHostState) {
    var isActionLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            AsyncImage(
                model = game.imageUrl,
                contentDescription = game.nama,
                modifier = Modifier.fillMaxWidth().height(180.dp).clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(id = android.R.drawable.ic_menu_gallery),
                error = painterResource(id = android.R.drawable.stat_notify_error)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = game.nama, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(text = game.deskripsi, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray, maxLines = 2)
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    scope.launch {
                        isActionLoading = true
                        delay(2000)
                        isActionLoading = false
                        snackbarHostState.showSnackbar("Berhasil bergabung ke komunitas ${game.nama}!")
                    }
                },
                enabled = !isActionLoading,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                if (isActionLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
                } else {
                    Text("Join Community")
                }
            }
        }
    }
}
