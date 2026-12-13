package com.ute.cuuhotulanh.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.ute.cuuhotulanh.databinding.FragmentFavoritesBinding
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.data.mapper.toRecipe
import com.ute.cuuhotulanh.util.StateLayout
import com.ute.cuuhotulanh.util.UiState
import kotlinx.coroutines.launch

class FavoritesFragment : Fragment(R.layout.fragment_favorites) {

    private lateinit var favoriteViewModel: FavoriteViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        favoriteViewModel = ViewModelProvider(requireActivity())[FavoriteViewModel::class.java]
        val binding = FragmentFavoritesBinding.bind(view)
        val recyclerView = binding.rvFavorites
        binding.favoritesState.tvLoading.text = getString(R.string.favorite_loading)

        val adapter = RecipeResultAdapter(
            onFavoriteClick = { recipe ->
                favoriteViewModel.removeFavorite(recipe.id)
            },
            onItemClick = { recipeId ->
                openRecipeDetail(recipeId)
            }
        )
        recyclerView.adapter = adapter

        val stateLayout = StateLayout(view, recyclerView) {
            favoriteViewModel.retryFavorites()
        }
        stateLayout.setEmptyText(
            title = getString(R.string.favorite_empty_title),
            message = getString(R.string.favorite_empty_message)
        )

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    favoriteViewModel.favoritesUiState.collect { uiState ->
                        when (uiState) {
                            FavoritesUiState.Loading -> stateLayout.render(UiState.LOADING)
                            FavoritesUiState.Empty -> {
                                adapter.submitRecipes(emptyList())
                                adapter.updateFavoriteIds(emptySet())
                                stateLayout.render(UiState.EMPTY)
                            }
                            is FavoritesUiState.Error -> {
                                stateLayout.setErrorText(
                                    getString(R.string.favorite_error_title),
                                    uiState.message
                                )
                                stateLayout.render(UiState.ERROR)
                            }
                            is FavoritesUiState.Content -> {
                                val recipes = uiState.favorites.map { it.toRecipe() }
                                adapter.submitRecipes(recipes)
                                adapter.updateFavoriteIds(recipes.map { it.id }.toSet())
                                stateLayout.render(UiState.CONTENT)
                            }
                        }
                    }
                }
                launch {
                    favoriteViewModel.errorMessage.collect { message ->
                        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun openRecipeDetail(id: Int) {
        val fragment = RecipeDetailFragment()
        fragment.arguments = Bundle().apply { putInt("id", id) }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}