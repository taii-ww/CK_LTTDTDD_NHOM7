package com.ute.cuuhotulanh.ui.fridge

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.databinding.FragmentFridgeBinding
import com.ute.cuuhotulanh.model.Ingredient
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit

class FridgeFragment : Fragment(R.layout.fragment_fridge) {

    private lateinit var binding: FragmentFridgeBinding
    private lateinit var adapter: IngredientAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentFridgeBinding.bind(view)

        adapter = IngredientAdapter(){ selectedIngredient ->
            navigateToIngredientDetail(selectedIngredient.id)
        }
        binding.rvIngredients.layoutManager = LinearLayoutManager(requireContext())
        binding.rvIngredients.adapter = adapter

        val viewModel = ViewModelProvider(requireActivity())[FridgeViewModel::class.java]

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allIngredients.collect { entities ->
                    val uiList = entities.map { it.toUiModel() }
                    adapter.updateData(uiList)
                }
            }
        }

        binding.btnAddIngredient.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddIngredientFragment())
                .addToBackStack(null)
                .commit()
        }
    }
    private fun navigateToIngredientDetail(id: Long){
        val fragment = AddIngredientFragment()

        val bundle = Bundle()
        bundle.putLong("ingredient_id", id)
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
    private fun IngredientEntity.toUiModel(): Ingredient {
        val (expiryText, useSoon) = formatExpiry(expiryDate)
        return Ingredient(
            id = id,
            name = NameVi,
            quantity = quantity.toInt(),
            unit = unit,
            expiry = expiryText,
            shouldUseSoon = useSoon,
            imageRes = getCategoryIcon(category)
        )
    }

    private fun getCategoryIcon(category: String): Int {
        return when (category) {
            "Rau củ" -> R.drawable.img_vegetable
            "Thịt" -> R.drawable.img_meat
            "Nước" -> R.drawable.img_milk
            "Trứng" -> R.drawable.img_egg
            "Trái cây" -> R.drawable.img_fruit
            "Cá" -> R.drawable.img_fish
            "Đồ khô" -> R.drawable.img_dried_goods
            else -> R.drawable.img_other
        }
    }

    private fun formatExpiry(expiryDate: String?): Pair<String, Boolean> {
        if (expiryDate.isNullOrBlank()) return "Chưa rõ HSD" to false
        return try {
            val sdf = SimpleDateFormat("d/M/yyyy", Locale.getDefault())
            val expDate = sdf.parse(expiryDate) ?: return expiryDate to false

            val today = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.time

            val diffDays = TimeUnit.MILLISECONDS.toDays(expDate.time - today.time)
            when {
                diffDays < 0 -> "Đã hết hạn" to true
                diffDays == 0L -> "Hết hạn hôm nay" to true
                diffDays <= 2L -> "Còn $diffDays ngày" to true
                else -> "Còn $diffDays ngày" to false
            }
        } catch (e: Exception) {
            expiryDate to false
        }
    }
}