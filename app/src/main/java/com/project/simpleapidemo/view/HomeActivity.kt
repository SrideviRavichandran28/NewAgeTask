package com.project.simpleapidemo.view

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.project.simpleapidemo.R
import com.project.simpleapidemo.adapter.SliderAdapter
import com.project.simpleapidemo.databinding.ActivityHomeBinding
import com.project.simpleapidemo.viewmodel.FoodViewModel

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel: FoodViewModel by viewModels()

    private lateinit var handler: Handler
    private lateinit var runnable: Runnable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.cardSeaFoods.setOnClickListener {
            openListing("Seafood")
        }

        binding.cardFastFoods.setOnClickListener {
            openListing("Beef")   // Example category
        }

        binding.cardDrinks.setOnClickListener {
            openListing("Chicken")
        }

        binding.cardSnacks.setOnClickListener {
            openListing("Dessert")
        }


        val imageList = listOf(
            R.drawable.food_img_1,
            R.drawable.food_img_2,
            R.drawable.food_img_3
        )

        val adapter = SliderAdapter(imageList)
        binding.viewPager.adapter = adapter


        // Auto Scroll
        handler = Handler(Looper.getMainLooper())
        runnable = Runnable {
            val nextItem = (binding.viewPager.currentItem + 1) % imageList.size
            binding.viewPager.currentItem = nextItem
        }

        handler.postDelayed(object : Runnable {
            override fun run() {
                runnable.run()
                handler.postDelayed(this, 3000)
            }
        }, 3000)
    }

    private fun openListing(category: String) {
        val intent = Intent(this, FoodListingActivity::class.java)
        intent.putExtra("category", category)
        startActivity(intent)
    }
}