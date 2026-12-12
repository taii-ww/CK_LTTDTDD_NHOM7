package com.ute.cuuhotulanh.debug

import android.util.Log
import com.ute.cuuhotulanh.data.repository.RecipeRepository
import com.ute.cuuhotulanh.util.foldResult

/**
 * Test tay 1 lần gọi API, in kết quả ra Logcat (lọc theo tag "SpoonacularTest").
 * Dùng tạm trong MainActivity.onCreate rồi XÓA (DoD: không để khối DEBUG):
 *   lifecycleScope.launch { SpoonacularSmokeTest.run() }
 * Mỗi lần chạy tốn ~1.1 điểm quota.
 */
object SpoonacularSmokeTest {
    private const val TAG = "SpoonacularTest"

    suspend fun run(ingredients: List<String> = listOf("egg", "tomato")) {
        Log.d(TAG, "Gọi API với: $ingredients")
        RecipeRepository().searchRecipeDtos(ingredients).foldResult(
            onSuccess = { list ->
                Log.d(TAG, "OK - nhận ${list.size} món")
                list.take(3).forEach { r ->
                    Log.d(
                        TAG,
                        "• ${r.title} | id=${r.id} | ${r.readyInMinutes} phút | " +
                            "có=${r.usedIngredientCount} thiếu=${r.missedIngredientCount} | " +
                            "used=${r.usedIngredients?.map { it.name }} | " +
                            "missed=${r.missedIngredients?.map { it.name }} | " +
                            "bước=${r.analyzedInstructions?.firstOrNull()?.steps?.size} | img=${r.image}"
                    )
                }
            },
            onError = { err -> Log.e(TAG, "LỖI ${err::class.simpleName}: ${err.message}", err) }
        )
    }
}
