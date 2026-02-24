package com.project.simpleapidemo.adapter

import com.project.simpleapidemo.R
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.project.simpleapidemo.model.MealResponse

class FoodAdapter(
    private var foodList: List<MealResponse.Meal>,
    private val onItemClick: (MealResponse.Meal) -> Unit = {}
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    inner class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFood: ImageView = itemView.findViewById(R.id.imgFood)
        val tvFoodName: TextView = itemView.findViewById(R.id.tvFoodName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_food, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val item = foodList[position]

        holder.tvFoodName.text = item.strMeal

        Glide.with(holder.itemView.context)
            .load(item.strMealThumb)
            .placeholder(R.drawable.ic_food)
            .into(holder.imgFood)

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = foodList.size

    fun updateList(newList: List<MealResponse.Meal>) {
        foodList = newList
        notifyDataSetChanged()
    }
}