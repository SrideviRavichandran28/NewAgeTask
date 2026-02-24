package com.project.simpleapidemo.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.project.simpleapidemo.R
import com.project.simpleapidemo.adapter.FoodAdapter
import com.project.simpleapidemo.databinding.ActivityFoodDetailBinding
import com.project.simpleapidemo.databinding.ActivityFoodListingBinding
import com.project.simpleapidemo.viewmodel.FoodViewModel
import kotlin.getValue

class FoodDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodDetailBinding
    private val viewModel: FoodViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFoodDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mealId = intent.getStringExtra("meal_id")

        if (mealId != null) {
            viewModel.fetchMealDetail(mealId)
        }

        observeData()
    }

    private fun observeData() {

        viewModel.mealDetail.observe(this) { meal ->

            binding.tvMealName.text = meal.strMeal
            binding.tvInstructions.text = meal.strInstructions

            Glide.with(this)
                .load(meal.strMealThumb)
                .into(binding.ivMealImage)
        }
    }
}