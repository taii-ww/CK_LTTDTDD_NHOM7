package com.ute.cuuhotulanh.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.RecyclerView
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.data.mapper.toRecipe
import com.ute.cuuhotulanh.util.StateLayout
import com.ute.cuuhotulanh.util.UiState
import kotlinx.coroutines.launch

class FavoritesFragment : Fragment(R.layout.fragment_favorites) {

    private lateinit var stateLayout: StateLayout
    private lateinit var adapter: RecipeResultAdapter
    private lateinit var favoriteViewModel: FavoriteViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        favoriteViewModel = ViewModelProvider(requireActivity())[FavoriteViewModel::class.java]
        val recyclerView = view.findViewById<RecyclerView>(R.id.rvFavorites)
        view.findViewById<TextView>(R.id.tvLoading)?.text = "Đang tải danh sách yêu thích..."

        adapter = RecipeResultAdapter(
            onFavoriteClick = { recipe ->
                favoriteViewModel.removeFavorite(recipe.id)
            },
            onItemClick = { recipeId ->
                openRecipeDetail(recipeId)
            }
        )
        recyclerView.adapter = adapter

        stateLayout = StateLayout(view, recyclerView) {
            favoriteViewModel.retryFavorites()
        }
        stateLayout.setEmptyText(
            title = "Chưa có món yêu thích",
            message = "Bấm vào biểu tượng trái tim ở món ăn để lưu lại tại đây"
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
                                    "Không thể tải danh sách yêu thích",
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