package com.project.simpleapidemo.repository

import com.project.simpleapidemo.api.RetrofitClient
import com.project.simpleapidemo.model.MealDetailResponse
import com.project.simpleapidemo.model.MealResponse

class FoodRepository {

    suspend fun getMealsByCategory(category: String): MealResponse {
        return RetrofitClient.api.getMealsByCategory(category)
    }

    suspend fun getMealDetails(id: String): MealDetailResponse {
        return RetrofitClient.api.getMealDetails(id)
    }
}