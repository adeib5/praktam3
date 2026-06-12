package com.example.praktam3.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.praktam3.model.Game
import com.example.praktam3.repository.GameRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GameViewModel(private val repository: GameRepository = GameRepository()) : ViewModel() {
    var games by mutableStateOf<List<Game>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var isError by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set

    var searchQuery by mutableStateOf("")

    val filteredGames: List<Game>
        get() = games.filter {
            it.nama?.contains(searchQuery, ignoreCase = true) == true
        }

    init {
        fetchGames()
    }

    fun fetchGames() {
        viewModelScope.launch {
            try {
                isLoading = true
                isError = false
                delay(1000)
                games = repository.getGames()
                isLoading = false
            } catch (e: Exception) {
                isLoading = false
                isError = true
                errorMessage = e.localizedMessage ?: "Gagal memuat data game"
            }
        }
    }
}
