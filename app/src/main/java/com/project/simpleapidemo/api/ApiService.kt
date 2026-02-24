package com.project.simpleapidemo.api

import com.project.simpleapidemo.model.MealDetailResponse
import com.project.simpleapidemo.model.MealResponse
import com.project.simpleapidemo.model.NewsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String
    ): MealResponse

    @GET("lookup.php")
    suspend fun getMealDetails(
        @Query("i") id: String
    ): MealDetailResponse
}