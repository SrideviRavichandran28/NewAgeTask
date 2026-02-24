package com.project.simpleapidemo.model


data class MealDetailResponse(
    val meals: List<MealDetail>
) {

    data class MealDetail(
        val idMeal: String,
        val strMeal: String,
        val strInstructions: String,
        val strMealThumb: String
    )
}