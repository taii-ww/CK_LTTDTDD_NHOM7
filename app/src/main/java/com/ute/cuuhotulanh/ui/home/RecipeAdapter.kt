package com.ute.cuuhotulanh.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.ItemRecipeBinding
import com.ute.cuuhotulanh.model.Recipe

/**
 * Adapter hiển thị danh sách món gợi ý trên Trang chủ dùng ListAdapter + DiffUtil và ViewBinding.
 */
class RecipeAdapter(
    private val onItemClick: (Int) -> Unit
) : ListAdapter<Recipe, RecipeAdapter.RecipeViewHolder>(RecipeDiffCallback) {

    class RecipeViewHolder(
        private val binding: ItemRecipeBinding,
        private val onItemClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(recipe: Recipe) {
            Glide.with(binding.imageRecipe)
                .load(recipe.imageUrl)
                .placeholder(R.drawable.img_food)
                .error(R.drawable.img_food)
                .fallback(R.drawable.img_food)
                .into(binding.imageRecipe)

            binding.tvRecipeName.text = recipe.name
            binding.tvTime.text = if (recipe.time > 0) "${recipe.time} phút" else "Chưa rõ"
            binding.tvIngredientStatusEnough.text = "Có ${recipe.ingredientEnough} nguyên liệu"
            binding.tvIngredientStatusMiss.text = "Thiếu ${recipe.ingredientMiss}"
            binding.root.setOnClickListener {
                onItemClick(recipe.id)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val binding = ItemRecipeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RecipeViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private object RecipeDiffCallback : DiffUtil.ItemCallback<Recipe>() {
        override fun areItemsTheSame(oldItem: Recipe, newItem: Recipe): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Recipe, newItem: Recipe): Boolean =
            oldItem == newItem
    }
}
