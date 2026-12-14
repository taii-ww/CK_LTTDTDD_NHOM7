package com.ute.cuuhotulanh.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.FragmentRecipeListBinding
import com.ute.cuuhotulanh.util.StateLayout
import com.ute.cuuhotulanh.util.UiState
import kotlinx.coroutines.launch

class RecipeListFragment : Fragment(R.layout.fragment_recipe_list) {
    companion object {
        const val ARG_INGREDIENTS = "ingredients"
    }

    private var _binding: FragmentRecipeListBinding? = null
    private val binding get() = _binding!!
    private var stateLayout: StateLayout? = null
    private lateinit var viewModel: RecipeListViewModel
    private lateinit var favoriteViewModel: FavoriteViewModel
    private lateinit var adapter: RecipeResultAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentRecipeListBinding.bind(view)
        viewModel = ViewModelProvider(this)[RecipeListViewModel::class.java]
        favoriteViewModel = ViewModelProvider(requireActivity())[FavoriteViewModel::class.java]
        val ingredients = arguments?.getStringArrayList(ARG_INGREDIENTS).orEmpty()

        binding.btnBack.setOnClickListener { parentFragmentManager.popBackStack() }
        adapter = RecipeResultAdapter(
            favoriteIds = favoriteViewModel.favoriteIds.value,
            onFavoriteClick = { recipe ->
                favoriteViewModel.toggleFavorite(recipe)
            },
            onItemClick = { recipeId ->
                openRecipeDetail(recipeId)
            }
        )
        binding.rvRecipes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRecipes.adapter = adapter
        binding.tvIngredientsSummary.text = when {
            ingredients.isEmpty() -> getString(R.string.list_fridge_ingredients)
            ingredients.size <= 3 -> getString(R.string.list_with_ingredients, ingredients.joinToString(", "))
            else -> getString(R.string.list_with_ingredients_more, ingredients.take(3).joinToString(", "))
        }
        stateLayout = StateLayout(view, binding.rvRecipes) {
            viewModel.load(ingredients, force = true)
        }
        stateLayout?.setEmptyText(
            title = getString(R.string.list_empty_title),
            message = getString(R.string.list_empty_message)
        )
        binding.chipFewIngredients.addOnCheckedChangeListener { _, _ -> applyFilters() }
        binding.chipQuick.addOnCheckedChangeListener { _, _ -> applyFilters() }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.state.collect { state ->
                        when (state) {
                            RecipeListState.Loading -> stateLayout?.render(UiState.LOADING)
                            RecipeListState.Empty -> {
                                binding.tvResultCount.text = getString(R.string.list_zero)
                                stateLayout?.render(UiState.EMPTY)
                            }
                            is RecipeListState.Error -> {
                                stateLayout?.setErrorText(getString(R.string.list_error), state.message)
                                stateLayout?.render(UiState.ERROR)
                            }
                            is RecipeListState.Content -> applyFilters()
                        }
                    }
                }
                launch {
                    favoriteViewModel.favoriteIds.collect { ids ->
                        adapter.updateFavoriteIds(ids)
                    }
                }
                launch {
                    favoriteViewModel.errorMessage.collect { message ->
                        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
        viewModel.load(ingredients)
    }

    private fun applyFilters() {
        if (viewModel.state.value !is RecipeListState.Content) return
        var recipes = viewModel.recipes
        if (binding.chipQuick.isChecked) recipes = recipes.filter { it.time in 1..15 }
        if (binding.chipFewIngredients.isChecked) recipes = recipes.sortedBy { it.ingredientMiss }

        adapter.submitRecipes(recipes)
        binding.tvResultCount.text = getString(R.string.list_count, recipes.size)
        stateLayout?.render(if (recipes.isEmpty()) UiState.EMPTY else UiState.CONTENT)
    }

    private fun openRecipeDetail(id: Int) {
        val fragment = RecipeDetailFragment()
        fragment.arguments = Bundle().apply {
            putInt(RecipeDetailFragment.ARG_ID, id)
            putStringArrayList(RecipeDetailFragment.ARG_SEARCH_NAMES, ArrayList(viewModel.searchNamesEn))
        }
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        binding.rvRecipes.adapter = null
        stateLayout = null
        _binding = null
        super.onDestroyView()
    }
}
