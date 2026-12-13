package com.ute.cuuhotulanh.ui.fridge

import android.app.Application
import com.ute.cuuhotulanh.R
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ute.cuuhotulanh.data.local.AppDatabase
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.data.repository.IngredientRepository
import com.google.gson.JsonParser
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider
import com.ute.cuuhotulanh.util.IngredientUnit
import com.ute.cuuhotulanh.util.ScanResult
import com.ute.cuuhotulanh.util.Validators
import java.util.Locale
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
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
    private val quickAddMutex = Mutex()

    fun addQuickIngredients(items: List<ScanResult>, onSuccess: (Int) -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                val count = withContext(Dispatchers.IO) {
                    quickAddMutex.withLock {
                        val context = getApplication<Application>()
                        val catalog = context.assets.open("ingredients.json").bufferedReader().use {
                            JsonParser.parseReader(it).asJsonArray
                        }
                        val existing = repository.allIngredients.first().map { it.apiName.trim().lowercase(Locale.ROOT) }.toMutableSet()
                        var added = 0
                        for (item in items) {
                            val name = item.nameVi.trim()
                            if (Validators.validateName(name) != null) continue
                            val apiName = item.nameEn.trim().lowercase(Locale.ROOT).ifBlank {
                                IngredientDictionaryProvider.toApiName(context, name).trim().lowercase(Locale.ROOT)
                            }
                            if (apiName.isBlank() || apiName in existing) continue
                            val category = catalog.firstNotNullOfOrNull { element ->
                                val entry = element.asJsonObject
                                if (entry.get("apiName")?.asString?.equals(apiName, ignoreCase = true) == true) entry.get("category")?.asString else null
                            } ?: "Rau củ"
                            val expiry = item.expiry?.let { Validators.parseStrictDate(it)?.format() }
                            val id = name.lowercase(Locale.ROOT).replace(Regex("\\s+"), "_")
                            val result = repository.addIngredient(IngredientEntity(
                                ingredientId = id, NameVi = name, apiName = apiName,
                                category = category, quantity = 1.0, unit = IngredientUnit.QUA.displayName,
                                expiryDate = expiry ?: "", note = ""
                            ))
                            if (result != -1L) {
                                existing.add(apiName)
                                added++
                            }
                        }
                        added
                    }
                }
                onSuccess(count)
            } catch (e: Exception) {
                onError(getApplication<Application>().getString(R.string.fridge_quick_save_error))
            }
        }
    }

    fun updateIngredient(ingredient: IngredientEntity, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val updatedRows = repository.updateIngredient(ingredient)
                if (updatedRows <= 0) {
                    withContext(Dispatchers.Main) {
                        onError(getApplication<Application>().getString(R.string.fridge_update_missing))
                    }
                    return@launch
                }
                withContext(Dispatchers.Main) {
                    onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onError(e.message ?: getApplication<Application>().getString(R.string.fridge_update_error))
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

    fun deleteIngredientById(id: Long, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val deletedRows = repository.deleteIngredientById(id)
                if (deletedRows == 1) {
                    withContext(Dispatchers.Main) {
                        onSuccess()
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        onError(getApplication<Application>().getString(R.string.fridge_delete_missing))
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onError(e.message ?: getApplication<Application>().getString(R.string.fridge_delete_error))
                }
            }
        }
    }
    fun addIngredient(ingredient: IngredientEntity, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = repository.addIngredient(ingredient)
                if (result <= 0L) {
                    withContext(Dispatchers.Main) {
                        onError(getApplication<Application>().getString(R.string.fridge_save_error))
                    }
                    return@launch
                }
                withContext(Dispatchers.Main) {
                    onSuccess()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    onError(e.message ?: getApplication<Application>().getString(R.string.fridge_save_error))
                }
            }
        }
    }
}