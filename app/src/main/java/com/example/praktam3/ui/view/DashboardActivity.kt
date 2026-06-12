package com.example.praktam3.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.praktam3.model.Game
import com.example.praktam3.ui.theme.*
import com.example.praktam3.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardActivity(
    onNavigateToCommunity: (Game) -> Unit,
    viewModel: GameViewModel = viewModel()
) {
    val games = viewModel.games
    val isLoading = viewModel.isLoading
    val isError = viewModel.isError
    val errorMessage = viewModel.errorMessage
    val searchQuery = viewModel.searchQuery
    val filteredGames = viewModel.filteredGames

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
                    onValueChange = { viewModel.searchQuery = it },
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
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("📡", style = MaterialTheme.typography.displayLarge)
                    Text("Gagal Memuat Data", color = WhiteText, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = errorMessage, textAlign = TextAlign.Center, color = GrayText, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.fetchGames() }, colors = ButtonDefaults.buttonColors(containerColor = PurpleAccent, contentColor = OnPurple)) {
                        Text("Coba Lagi")
                    }
                }
            } else {
                SuccessView(filteredGames, games, onNavigateToCommunity)
            }
        }
    }
}
