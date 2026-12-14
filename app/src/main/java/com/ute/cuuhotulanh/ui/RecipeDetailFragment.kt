package com.ute.cuuhotulanh.ui

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.ute.cuuhotulanh.BuildConfig
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.FragmentRecipeDetailBinding
import com.ute.cuuhotulanh.databinding.ItemDetailIngredientBinding
import com.ute.cuuhotulanh.databinding.ItemDetailStepBinding
import com.ute.cuuhotulanh.model.RecipeDetail
import com.ute.cuuhotulanh.util.StateLayout
import com.ute.cuuhotulanh.util.UiState
import kotlinx.coroutines.launch

class RecipeDetailFragment : Fragment(R.layout.fragment_recipe_detail) {
    companion object {
        const val ARG_ID = "id"
        const val ARG_SEARCH_NAMES = "search_names"
    }

    private var _binding: FragmentRecipeDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var favoriteViewModel: FavoriteViewModel
    private var currentDetail: RecipeDetail? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentRecipeDetailBinding.bind(view)
        val viewModel = ViewModelProvider(this)[RecipeDetailViewModel::class.java]
        favoriteViewModel = ViewModelProvider(requireActivity())[FavoriteViewModel::class.java]
        val id = arguments?.getInt(ARG_ID, -1) ?: -1
        val searchNames = arguments?.getStringArrayList(ARG_SEARCH_NAMES).orEmpty()
        binding.btnBack.setOnClickListener { parentFragmentManager.popBackStack() }
        binding.btnRetranslate.setOnClickListener { viewModel.retranslate() }
        binding.cardFavorite.setOnClickListener {
            currentDetail?.let { detail ->
                favoriteViewModel.toggleFavorite(detail)
            }
        }
        val stateLayout = StateLayout(view, binding.scrollContent) {
            if (id >= 0) viewModel.load(id, searchNames, force = true)
        }
        if (id < 0) {
            binding.cardFavorite.visibility = View.GONE
            stateLayout.setErrorText(getString(R.string.detail_error), getString(R.string.detail_not_found))
            stateLayout.render(UiState.ERROR)
            return
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.state.collect { state ->
                        when (state) {
                            DetailState.Loading -> {
                                binding.cardFavorite.visibility = View.GONE
                                stateLayout.render(UiState.LOADING)
                            }
                            is DetailState.Error -> {
                                binding.cardFavorite.visibility = View.GONE
                                stateLayout.setErrorText(getString(R.string.detail_error), state.message)
                                stateLayout.render(UiState.ERROR)
                            }
                            is DetailState.Content -> {
                                bindDetail(state)
                                binding.cardFavorite.visibility = View.VISIBLE
                                stateLayout.render(UiState.CONTENT)
                            }
                        }
                    }
                }
                launch {
                    favoriteViewModel.favoriteIds.collect { ids ->
                        val targetId = currentDetail?.id ?: id
                        updateFavoriteIcon(targetId in ids)
                    }
                }
                launch {
                    favoriteViewModel.errorMessage.collect { message ->
                        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
        viewModel.load(id, searchNames)
    }

    private fun updateFavoriteIcon(isFavorite: Boolean) {
        if (_binding == null) return
        if (isFavorite) {
            binding.ivFavorite.setImageResource(R.drawable.ic_heart_red)
            binding.ivFavorite.clearColorFilter()
            binding.cardFavorite.contentDescription = getString(R.string.detail_remove_favorite)
        } else {
            binding.ivFavorite.setImageResource(R.drawable.ic_heart_outline)
            binding.ivFavorite.setColorFilter(
                ContextCompat.getColor(requireContext(), R.color.gray_dark)
            )
            binding.cardFavorite.contentDescription = getString(R.string.detail_add_favorite)
        }
    }

    private fun bindDetail(state: DetailState.Content) {
        val detail = state.detail
        val translation = state.translation
        currentDetail = detail
        val translated = state.displayedTranslation
        binding.btnRetranslate.visibility = if (BuildConfig.GEMINI_KEY.isNotBlank() &&
            (translation is TranslationState.Done || translation is TranslationState.Failed)) View.VISIBLE else View.GONE
        binding.tvTranslationStatus.visibility = if (translation is TranslationState.Translating || translation is TranslationState.Failed) View.VISIBLE else View.GONE
        when (translation) {
            TranslationState.Translating -> binding.tvTranslationStatus.setText(R.string.detail_translating)
            TranslationState.Failed -> binding.tvTranslationStatus.setText(R.string.detail_translation_failed)
            else -> Unit
        }
        updateFavoriteIcon(detail.id in favoriteViewModel.favoriteIds.value)
        binding.tvRecipeName.text = translated?.name ?: detail.name
        Glide.with(binding.ivRecipeImage).load(detail.imageUrl)
            .placeholder(R.drawable.img_food).error(R.drawable.img_food)
            .fallback(R.drawable.img_food).into(binding.ivRecipeImage)
        binding.tvInfoTime.text = if (detail.time == 0) getString(R.string.detail_unknown) else getString(R.string.detail_time, detail.time)
        binding.tvInfoServings.text = if (detail.servings == 0) "—" else getString(R.string.detail_servings, detail.servings)
        val description = translated?.description ?: detail.description
        binding.tvDescription.text = description
        binding.tvDescription.visibility = if (description.isEmpty()) View.GONE else View.VISIBLE
        val ingredientMap = translated?.ingredientMap.orEmpty()
        bindIngredients(binding.layoutHaveIngredients, detail.haveIngredients.map { ingredientMap[it] ?: it }, false,
            getString(R.string.detail_no_owned))
        bindIngredients(binding.layoutMissingIngredients, detail.missingIngredients.map { ingredientMap[it] ?: it }, true,
            getString(R.string.detail_all_owned))
        binding.layoutSteps.removeAllViews()
        val steps = (translated?.steps ?: detail.steps).ifEmpty { listOf(getString(R.string.detail_no_steps)) }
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
