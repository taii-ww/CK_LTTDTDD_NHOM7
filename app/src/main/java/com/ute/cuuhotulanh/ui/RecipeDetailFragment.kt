package com.ute.cuuhotulanh.ui

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.FragmentRecipeDetailBinding
import com.ute.cuuhotulanh.databinding.ItemDetailIngredientBinding
import com.ute.cuuhotulanh.databinding.ItemDetailStepBinding
import com.ute.cuuhotulanh.model.RecipeDetail
import com.ute.cuuhotulanh.util.StateLayout
import com.ute.cuuhotulanh.util.UiState
import kotlinx.coroutines.launch

class RecipeDetailFragment : Fragment(R.layout.fragment_recipe_detail) {
    private var _binding: FragmentRecipeDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var stateLayout: StateLayout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentRecipeDetailBinding.bind(view)
        val viewModel = ViewModelProvider(this)[RecipeDetailViewModel::class.java]
        val id = arguments?.getInt("id", -1) ?: -1
        binding.btnBack.setOnClickListener { parentFragmentManager.popBackStack() }
        stateLayout = StateLayout(view, binding.scrollContent) {
            if (id >= 0) viewModel.load(id, force = true)
        }
        if (id < 0) {
            stateLayout.setErrorText("Không thể tải công thức", "Không tìm thấy món")
            stateLayout.render(UiState.ERROR)
            return
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    when (state) {
                        DetailState.Loading -> stateLayout.render(UiState.LOADING)
                        is DetailState.Error -> {
                            stateLayout.setErrorText("Không thể tải công thức", state.message)
                            stateLayout.render(UiState.ERROR)
                        }
                        is DetailState.Content -> {
                            bindDetail(state.detail)
                            stateLayout.render(UiState.CONTENT)
                        }
                    }
                }
            }
        }
        viewModel.load(id)
    }

    private fun bindDetail(detail: RecipeDetail) {
        binding.tvRecipeName.text = detail.name
        Glide.with(binding.ivRecipeImage).load(detail.imageUrl)
            .placeholder(R.drawable.img_food).error(R.drawable.img_food)
            .fallback(R.drawable.img_food).into(binding.ivRecipeImage)
        binding.tvInfoTime.text = if (detail.time == 0) "Chưa rõ" else "${detail.time} phút"
        binding.tvInfoServings.text = if (detail.servings == 0) "—" else "${detail.servings} người"
        binding.tvDescription.text = detail.description
        binding.tvDescription.visibility = if (detail.description.isEmpty()) View.GONE else View.VISIBLE
        bindIngredients(binding.layoutHaveIngredients, detail.haveIngredients, false,
            "Bạn chưa có nguyên liệu nào của món này")
        bindIngredients(binding.layoutMissingIngredients, detail.missingIngredients, true,
            "Bạn đã có đủ nguyên liệu")
        binding.layoutSteps.removeAllViews()
        val steps = detail.steps.ifEmpty { listOf("Chưa có hướng dẫn cho món này") }
        steps.forEachIndexed { index, text ->
            val item = ItemDetailStepBinding.inflate(layoutInflater, binding.layoutSteps, false)
            item.tvStepNumber.text = "${index + 1}"
            item.tvStepNumber.visibility = if (detail.steps.isEmpty()) View.GONE else View.VISIBLE
            item.tvStep.text = text
            binding.layoutSteps.addView(item.root)
        }
    }

    private fun bindIngredients(container: LinearLayout, ingredients: List<String>, missing: Boolean, emptyText: String) {
        container.removeAllViews()
        ingredients.ifEmpty { listOf(emptyText) }.forEach { text ->
            val item = ItemDetailIngredientBinding.inflate(layoutInflater, container, false)
            item.tvIngredient.text = text
            if (ingredients.isEmpty()) item.ivIngredient.visibility = View.GONE
            else if (missing) {
                item.ivIngredient.setBackgroundResource(R.drawable.bg_square_orange_light)
                item.ivIngredient.setImageResource(R.drawable.ic_add)
                item.ivIngredient.setColorFilter(ContextCompat.getColor(requireContext(), R.color.orange))
            }
            container.addView(item.root)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
