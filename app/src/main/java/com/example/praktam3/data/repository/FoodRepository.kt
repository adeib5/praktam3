package com.example.praktam3.data.repository

import com.example.praktam3.data.api.ApiService
import com.example.praktam3.data.model.Food

class FoodRepository(private val apiService: ApiService) {
    suspend fun getFoods(): List<Food> {
        return try {
            apiService.getFoods()
        } catch (e: Exception) {
            emptyList()
        }
    }
}
