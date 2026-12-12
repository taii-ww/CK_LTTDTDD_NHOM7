package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.model.Recipe

object FakeData {
    fun recipes(): List<Recipe> = listOf(
        Recipe(1, "Trứng xào cà chua", null, 13, 3, 1),
        Recipe(2, "Bún đậu mắm tôm", null, 25, 4, 2),
        Recipe(3, "Bánh mì chảo", null, 15, 2, 1),
        Recipe(4, "Cơm tấm sườn", null, 30, 5, 3)
    )
}