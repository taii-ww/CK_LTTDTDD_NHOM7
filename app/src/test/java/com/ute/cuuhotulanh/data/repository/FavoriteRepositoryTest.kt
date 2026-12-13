package com.ute.cuuhotulanh.data.repository

import com.ute.cuuhotulanh.data.local.FavoriteRecipeDao
import com.ute.cuuhotulanh.data.local.FavoriteRecipeEntity
import com.ute.cuuhotulanh.data.mapper.toFavoriteEntity
import com.ute.cuuhotulanh.data.mapper.toRecipe
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.model.RecipeDetail
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FavoriteRepositoryTest {

    private class FakeFavoriteRecipeDao : FavoriteRecipeDao {
        private val items = linkedMapOf<Int, FavoriteRecipeEntity>()
        private val flow = MutableStateFlow<List<FavoriteRecipeEntity>>(emptyList())

        private fun publish() {
            flow.value = items.values.sortedByDescending { it.savedAt }
        }

        override fun getAllFavorites(): Flow<List<FavoriteRecipeEntity>> = flow

        override fun getAllFavoriteIds(): Flow<List<Int>> =
            flow.map { list -> list.map { it.recipeId } }

        override suspend fun isFavorite(recipeId: Int): Boolean = items.containsKey(recipeId)

        override fun observeIsFavorite(recipeId: Int): Flow<Boolean> =
            flow.map { list -> list.any { it.recipeId == recipeId } }

        override suspend fun getFavoriteById(recipeId: Int): FavoriteRecipeEntity? =
            items[recipeId]

        override suspend fun insertFavorite(recipe: FavoriteRecipeEntity): Long {
            if (items.containsKey(recipe.recipeId)) return -1L
            items[recipe.recipeId] = recipe
            publish()
            return recipe.recipeId.toLong()
        }

        override suspend fun deleteFavoriteById(recipeId: Int): Int {
            val removed = items.remove(recipeId)
            publish()
            return if (removed != null) 1 else 0
        }
    }

    private fun sampleRecipe(
        id: Int = 101,
        name: String = "Trứng chiên cà chua",
        time: Int = 15
    ) = Recipe(
        id = id,
        name = name,
        imageUrl = "https://img.example.com/$id.jpg",
        time = time,
        ingredientEnough = 2,
        ingredientMiss = 1
    )

    @Test
    fun saveFirstTime_andCheckIsFavoriteAndIds() = runBlocking {
        val dao = FakeFavoriteRecipeDao()
        val repo = FavoriteRepository(dao)
        val entity = sampleRecipe(101).toFavoriteEntity(savedAt = 1000L)

        val nowFavorite = repo.toggleFavorite(entity)

        assertTrue(nowFavorite)
        assertTrue(repo.isFavorite(101).first())
        assertEquals(setOf(101), repo.getFavoriteIds().first())
        assertEquals(1, repo.getAllFavorites().first().size)
    }

    @Test
    fun removeFavorite_andToggleOff_removesByRecipeId() = runBlocking {
        val dao = FakeFavoriteRecipeDao()
        val repo = FavoriteRepository(dao)

        assertTrue(repo.toggleFavorite(sampleRecipe(101).toFavoriteEntity()))
        assertTrue(repo.toggleFavorite(sampleRecipe(102).toFavoriteEntity()))
        assertEquals(setOf(101, 102), repo.getFavoriteIds().first())

        val toggleOffResult = repo.toggleFavorite(sampleRecipe(101).toFavoriteEntity())
        assertFalse(toggleOffResult)
        assertFalse(repo.isFavorite(101).first())
        assertEquals(setOf(102), repo.getFavoriteIds().first())

        val removedCount = repo.removeFavorite(102)
        assertEquals(1, removedCount)
        assertEquals(emptySet<Int>(), repo.getFavoriteIds().first())
        assertEquals(0, repo.removeFavorite(102))
    }

    @Test
    fun insertDuplicateRecipeId_doesNotCreateDuplicate() = runBlocking {
        val dao = FakeFavoriteRecipeDao()
        val repo = FavoriteRepository(dao)

        val firstInsert = dao.insertFavorite(sampleRecipe(200, "Tên 1").toFavoriteEntity(savedAt = 100L))
        val secondInsert = dao.insertFavorite(sampleRecipe(200, "Tên 2").toFavoriteEntity(savedAt = 200L))

        assertEquals(200L, firstInsert)
        assertEquals(-1L, secondInsert)
        assertEquals(1, repo.getAllFavorites().first().size)
        assertEquals("Tên 1", repo.getAllFavorites().first().single().title)
    }

    @Test
    fun mappers_mapFieldsCorrectlyAndSanitizeInvalidValues() {
        val recipe = Recipe(
            id = 55,
            name = "  Canh chua  ",
            imageUrl = "   ",
            time = -10,
            ingredientEnough = 3,
            ingredientMiss = 2
        )
        val fromRecipe = recipe.toFavoriteEntity(savedAt = 500L)
        assertEquals(55, fromRecipe.recipeId)
        assertEquals("Canh chua", fromRecipe.title)
        assertNull(fromRecipe.imageUrl)
        assertEquals(0, fromRecipe.readyInMinutes)
        assertEquals(3, fromRecipe.ingredientEnough)
        assertEquals(2, fromRecipe.ingredientMiss)

        val detail = RecipeDetail(
            id = 77,
            name = "Gà kho gừng",
            imageUrl = "https://img.example.com/77.jpg",
            time = 25,
            servings = 2,
            description = "Mô tả",
            haveIngredients = listOf("Chicken", "Ginger"),
            missingIngredients = listOf("Fish sauce"),
            steps = listOf("Bước 1", "Bước 2")
        )
        val fromDetail = detail.toFavoriteEntity(savedAt = 600L)
        assertEquals(77, fromDetail.recipeId)
        assertEquals(2, fromDetail.ingredientEnough)
        assertEquals(1, fromDetail.ingredientMiss)

        val mappedBack = fromDetail.toRecipe()
        assertEquals(77, mappedBack.id)
        assertEquals("Gà kho gừng", mappedBack.name)
        assertEquals(25, mappedBack.time)
        assertEquals(2, mappedBack.ingredientEnough)
        assertEquals(1, mappedBack.ingredientMiss)
        assertTrue(mappedBack.steps.isEmpty())
    }
}
