package com.ute.cuuhotulanh.ui.fridge

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.ItemIngredientBinding
import com.ute.cuuhotulanh.model.Ingredient

class IngredientAdapter(private var ingredients: List<Ingredient> = emptyList(), private val onItemClick: (Ingredient) -> Unit) : RecyclerView.Adapter<IngredientAdapter.IngredientViewHolder>() {
    fun updateData(newList: List<Ingredient>) {
        ingredients = newList
        notifyDataSetChanged()
    }
    class IngredientViewHolder(binding: ItemIngredientBinding) : RecyclerView.ViewHolder(binding.root) {
        val ivIcon: ImageView = binding.ivIngredientIcon
        val tvName: TextView = binding.tvIngredientName
        val tvMeta: TextView = binding.tvIngredientMeta
        val tvUseSoon: TextView = binding.tvUseSoon
        val ivArrow: ImageView = binding.ivArrow
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IngredientViewHolder {
        val binding = ItemIngredientBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return IngredientViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IngredientViewHolder, position: Int) {
        val ingredient = ingredients[position]

        holder.ivIcon.setImageResource(ingredient.imageRes)
        holder.tvName.text = ingredient.name
        holder.tvMeta.text = "${ingredient.formattedQuantity} ${ingredient.unit} · ${ingredient.expiry}"
        holder.itemView.setOnClickListener {
            onItemClick(ingredient)
        }
        if (ingredient.shouldUseSoon) {
            holder.tvUseSoon.visibility = View.VISIBLE
        } else {
            holder.tvUseSoon.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = ingredients.size
}