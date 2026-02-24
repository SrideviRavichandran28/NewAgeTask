package com.project.simpleapidemo.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.simpleapidemo.model.MealDetailResponse
import com.project.simpleapidemo.model.MealResponse
import com.project.simpleapidemo.repository.FoodRepository
import kotlinx.coroutines.launch

class FoodViewModel : ViewModel() {

    private val repository = FoodRepository()

    private val _meals = MutableLiveData<List<MealResponse.Meal>>()
    val meals: LiveData<List<MealResponse.Meal>> = _meals

    private val _mealDetail = MutableLiveData<MealDetailResponse.MealDetail>()
    val mealDetail: LiveData<MealDetailResponse.MealDetail> = _mealDetail


    fun fetchMeals(category: String) {
        viewModelScope.launch {
            try {
                val response = repository.getMealsByCategory(category)
                _meals.postValue(response.meals)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun fetchMealDetail(id: String) {
        viewModelScope.launch {
            try {
                val response = repository.getMealDetails(id)
                if (!response.meals.isNullOrEmpty()) {
                    _mealDetail.postValue(response.meals[0])
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }



}