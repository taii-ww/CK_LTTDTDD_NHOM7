package com.ute.cuuhotulanh.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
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

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imageRecipe)
        val name: TextView = itemView.findViewById(R.id.tvRecipeName)
        val time: TextView = itemView.findViewById(R.id.tvTime)
        val enough: TextView = itemView.findViewById(R.id.tvIngredientStatusEnough)
        val miss: TextView = itemView.findViewById(R.id.tvIngredientStatusMiss)
        val cardFavorite: View = itemView.findViewById(R.id.cardFavorite)
        val ivFavorite: ImageView = itemView.findViewById(R.id.ivFavorite)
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
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recipe_result, parent, false)
        return ViewHolder(view)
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
        holder.time.text = "${recipe.time} phút"
        holder.enough.text = "Có ${recipe.ingredientEnough} nguyên liệu"
        holder.miss.text = "Thiếu ${recipe.ingredientMiss}"

        if (showFavorite) {
            holder.cardFavorite.show()
            val isFav = recipe.id in favoriteIds
            if (isFav) {
                holder.ivFavorite.setImageResource(R.drawable.ic_heart_red)
                holder.ivFavorite.clearColorFilter()
                holder.cardFavorite.contentDescription = "Bỏ ${recipe.name} khỏi yêu thích"
            } else {
                holder.ivFavorite.setImageResource(R.drawable.ic_heart_outline)
                holder.ivFavorite.setColorFilter(
                    ContextCompat.getColor(holder.itemView.context, R.color.gray_dark)
                )
                holder.cardFavorite.contentDescription = "Thêm ${recipe.name} vào yêu thích"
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