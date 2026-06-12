package com.example.praktam3.repository

import com.example.praktam3.api.RetrofitClient
import com.example.praktam3.model.Game

class GameRepository {
    suspend fun getGames(): List<Game> {
        return RetrofitClient.instance.getGames()
    }
}
