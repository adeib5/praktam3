package com.example.praktam3.data.api

import com.example.praktam3.data.model.Food
import retrofit2.http.GET

interface ApiService {
    @GET("menu_makanan.json")
    suspend fun getFoods(): List<Food>
}
