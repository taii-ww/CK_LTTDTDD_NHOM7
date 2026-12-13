package com.ute.cuuhotulanh.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import com.ute.cuuhotulanh.databinding.ItemRecipeResultBinding
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.util.gone
import com.ute.cuuhotulanh.util.show

class RecipeResultAdapter(
    private var recipes: List<Recipe> = emptyList(),
    private val showFavorite: Boolean = true,
    private var favoriteIds: Set<Int> = emptySet(),
    private val onFavoriteClick: (Recipe) -> Unit = {},
    private val onItemClick: (Int) -> Unit = {}
) : RecyclerView.Adapter<RecipeResultAdapter.ViewHolder>() {

    class ViewHolder(binding: ItemRecipeResultBinding) : RecyclerView.ViewHolder(binding.root) {
        val image = binding.imageRecipe
        val name = binding.tvRecipeName
        val time = binding.tvTime
        val enough = binding.tvIngredientStatusEnough
        val miss = binding.tvIngredientStatusMiss
        val cardFavorite = binding.cardFavorite
        val ivFavorite = binding.ivFavorite
    }

    fun submitRecipes(newRecipes: List<Recipe>) {
        recipes = newRecipes
        notifyDataSetChanged()
    }

    fun updateFavoriteIds(newFavoriteIds: Set<Int>) {
        if (favoriteIds == newFavoriteIds) return
        val previousIds = favoriteIds
        favoriteIds = newFavoriteIds
        recipes.forEachIndexed { index, recipe ->
            val wasFav = recipe.id in previousIds
            val isFav = recipe.id in newFavoriteIds
            if (wasFav != isFav) {
                notifyItemChanged(index)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemRecipeResultBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val recipe = recipes[position]
        Glide.with(holder.image)
            .load(recipe.imageUrl)
            .placeholder(R.drawable.img_food)
            .error(R.drawable.img_food)
            .fallback(R.drawable.img_food)
            .into(holder.image)
        holder.name.text = recipe.name
        val context = holder.itemView.context
        holder.time.text = context.getString(R.string.list_recipe_time, recipe.time)
        holder.enough.text = context.getString(R.string.list_recipe_enough, recipe.ingredientEnough)
        holder.miss.text = context.getString(R.string.list_recipe_missing, recipe.ingredientMiss)

        if (showFavorite) {
            holder.cardFavorite.show()
            val isFav = recipe.id in favoriteIds
            if (isFav) {
                holder.ivFavorite.setImageResource(R.drawable.ic_heart_red)
                holder.ivFavorite.clearColorFilter()
                holder.cardFavorite.contentDescription = context.getString(R.string.list_remove_favorite, recipe.name)
            } else {
                holder.ivFavorite.setImageResource(R.drawable.ic_heart_outline)
                holder.ivFavorite.setColorFilter(
                    ContextCompat.getColor(holder.itemView.context, R.color.gray_dark)
                )
                holder.cardFavorite.contentDescription = context.getString(R.string.list_add_favorite, recipe.name)
            }
            holder.cardFavorite.setOnClickListener { onFavoriteClick(recipe) }
        } else {
            holder.cardFavorite.gone()
            holder.cardFavorite.setOnClickListener(null)
        }

        holder.itemView.setOnClickListener { onItemClick(recipe.id) }
    }

    override fun getItemCount(): Int = recipes.size
}