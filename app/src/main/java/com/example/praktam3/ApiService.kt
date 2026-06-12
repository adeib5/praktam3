package com.example.praktam3

import com.example.praktam3.model.Game
import retrofit2.http.GET

interface ApiService {
    @GET("tam.json")
    suspend fun getGames(): List<Game>
}
