package com.ute.cuuhotulanh.ui.fridge

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ute.cuuhotulanh.data.local.AppDatabase
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.data.repository.IngredientRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FridgeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: IngredientRepository
    val allIngredients: Flow<List<IngredientEntity>>
    init {
        val dao = AppDatabase.getDatabase(application).ingredientDao()
        repository = IngredientRepository(dao)
        allIngredients = repository.allIngredients
    }
    fun updateIngredient(ingredient: IngredientEntity, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.updateIngredient(ingredient)
                withContext(Dispatchers.Main) {
                    onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onError(e.message ?: "Không thể lưu cập nhật nguyên liệu")
                }
            }
        }
    }
    suspend fun getIngredientById(id: Long): IngredientEntity? {
        return withContext(Dispatchers.IO) {
            try {
                repository.getIngredientById(id)
            } catch (e: Exception) {
                null
            }
        }
    }
    suspend fun DeleteIngredientById(id: Long): Int? {
        return withContext(Dispatchers.IO) {
            try {
                repository.deleteIngredientById(id)
            } catch (e: Exception) {
                null
            }
        }
    }
    fun addIngredient(ingredient: IngredientEntity, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.addIngredient(ingredient)
                withContext(Dispatchers.Main) {
                    onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onError(e.message ?: "Không thể lưu nguyên liệu")
                }
            }
        }
    }
}