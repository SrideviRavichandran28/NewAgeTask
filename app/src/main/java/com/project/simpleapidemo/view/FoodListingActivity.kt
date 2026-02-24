package com.project.simpleapidemo.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.project.simpleapidemo.R
import com.project.simpleapidemo.adapter.FoodAdapter
import com.project.simpleapidemo.databinding.ActivityFoodListingBinding
import com.project.simpleapidemo.viewmodel.FoodViewModel

class FoodListingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodListingBinding
    private val viewModel: FoodViewModel by viewModels()
    private lateinit var adapter: FoodAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFoodListingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val category = intent.getStringExtra("category") ?: "Seafood"
        binding.txtTitle.text = category

        adapter = FoodAdapter(emptyList()) { meal ->
            val intent = Intent(this, FoodDetailActivity::class.java)
            intent.putExtra("meal_id", meal.idMeal)
            startActivity(intent)
        }

        binding.rvFoodList.apply {
            layoutManager = GridLayoutManager(this@FoodListingActivity, 2)
            adapter = this@FoodListingActivity.adapter
        }

        showLoading()

        viewModel.fetchMeals(category)

        viewModel.meals.observe(this) { list ->
            hideLoading()
            adapter.updateList(list)
        }

        binding.btnBack.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.rvFoodList.visibility = View.GONE
    }

    private fun hideLoading() {
        binding.progressBar.visibility = View.GONE
        binding.rvFoodList.visibility = View.VISIBLE
    }
}