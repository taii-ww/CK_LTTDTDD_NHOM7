package com.ute.cuuhotulanh.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
@Entity(
    tableName = "fridge_ingredients",
    indices = [
        Index(
            value = ["ingredient_id", "unit", "expiry_date"],
            unique = true
        )
    ]
)
data class IngredientEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "ingredient_id")
    val ingredientId: String,
    @ColumnInfo(name = "name_vi")
    val NameVi: String,
    @ColumnInfo(name = "api_name")
    val apiName: String,
    val category: String,
    val quantity: Double,
    val unit: String,
    @ColumnInfo(name = "expiry_date")
    val expiryDate: String? = null,
    val note: String? = null,
    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis(),
    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis()
){}