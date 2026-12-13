package com.ute.cuuhotulanh.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [IngredientEntity::class, FavoriteRecipeEntity::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun ingredientDao(): IngredientDao
    abstract fun favoriteRecipeDao(): FavoriteRecipeDao

    companion object {
        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `favorite_recipes` (
                        `recipe_id` INTEGER NOT NULL,
                        `title` TEXT NOT NULL,
                        `image_url` TEXT,
                        `ready_in_minutes` INTEGER NOT NULL,
                        `ingredient_enough` INTEGER NOT NULL,
                        `ingredient_miss` INTEGER NOT NULL,
                        `saved_at` INTEGER NOT NULL,
                        PRIMARY KEY(`recipe_id`)
                    )
                    """.trimIndent()
                )
            }
        }

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cuu_ho_tu_lanh.db"
                )
                    .addMigrations(MIGRATION_2_3)
                    // Dữ liệu v1 là bản phát triển sớm nên chấp nhận xóa.
                    .fallbackToDestructiveMigrationFrom(true, 1)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}