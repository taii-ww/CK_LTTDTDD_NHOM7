package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.remote.RecipeError

/** Đổi Throwable bất kỳ thành RecipeError (nếu chưa phải thì coi là Other). */
fun Throwable.asRecipeError(): RecipeError =
    this as? RecipeError ?: RecipeError.Other(message, this)

/**
 * Hàm bậc cao dùng chung cho mọi nơi nhận Result từ Repository.
 * Ví dụ trong Fragment/ViewModel:
 *   repo.findRecipes(list).foldResult(
 *       onSuccess = { recipes -> if (recipes.isEmpty()) showEmpty() else showContent(recipes) },
 *       onError   = { err -> showError(err.message) }
 *   )
 */
inline fun <T, R> Result<T>.foldResult(
    onSuccess: (T) -> R,
    onError: (RecipeError) -> R
): R = fold(onSuccess = onSuccess, onFailure = { onError(it.asRecipeError()) })
