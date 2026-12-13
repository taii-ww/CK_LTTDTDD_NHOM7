# Project Source Code

## File Structure

- `app\src\main\AndroidManifest.xml`
- `app\src\main\java\com\ute\cuuhotulanh\MainActivity.kt`
- `app\src\main\java\com\ute\cuuhotulanh\data\local\AppDatabase.kt`
- `app\src\main\java\com\ute\cuuhotulanh\data\local\IngredientDao.kt`
- `app\src\main\java\com\ute\cuuhotulanh\data\local\IngredientEntity.kt`
- `app\src\main\java\com\ute\cuuhotulanh\data\repository\IngredientRepository.kt`
- `app\src\main\java\com\ute\cuuhotulanh\model\Ingredient.kt`
- `app\src\main\java\com\ute\cuuhotulanh\model\Recipe.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\FavoritesFragment.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\RecipeDetailFragment.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\RecipeListFragment.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\RecipeResultAdapter.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\AddIngredientFragment.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\FridgeFragment.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\FridgeViewModel.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\IngredientAdapter.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\IngredientTranslator.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\home\HomeFragment.kt`
- `app\src\main\java\com\ute\cuuhotulanh\ui\home\RecipeAdapter.kt`
- `app\src\main\java\com\ute\cuuhotulanh\util\Extensions.kt`
- `app\src\main\java\com\ute\cuuhotulanh\util\FakeData.kt`
- `app\src\main\java\com\ute\cuuhotulanh\util\StateLayout.kt`
- `app\src\main\res\color\chip_bg_color.xml`
- `app\src\main\res\color\chip_filter_bg.xml`
- `app\src\main\res\color\chip_filter_stroke.xml`
- `app\src\main\res\color\chip_filter_text.xml`
- `app\src\main\res\color\chip_text_color.xml`
- `app\src\main\res\color\nav_item_color.xml`
- `app\src\main\res\drawable\bg_circle_green_light.xml`
- `app\src\main\res\drawable\bg_circle_white.xml`
- `app\src\main\res\drawable\bg_detail_sheet.xml`
- `app\src\main\res\drawable\bg_favorites_gradient.xml`
- `app\src\main\res\drawable\bg_ingredient_image.xml`
- `app\src\main\res\drawable\bg_orange_tag.xml`
- `app\src\main\res\drawable\bg_square_green_dark.xml`
- `app\src\main\res\drawable\bg_square_green_light.xml`
- `app\src\main\res\drawable\bg_square_orange_light.xml`
- `app\src\main\res\drawable\divider_line.xml`
- `app\src\main\res\drawable\ic_arrow_right.xml`
- `app\src\main\res\drawable\ic_calendar.xml`
- `app\src\main\res\drawable\ic_favorite.xml`
- `app\src\main\res\drawable\ic_fridge.xml`
- `app\src\main\res\drawable\ic_heart_outline.xml`
- `app\src\main\res\drawable\ic_heart_red.xml`
- `app\src\main\res\drawable\ic_home.xml`
- `app\src\main\res\drawable\ic_launcher_background.xml`
- `app\src\main\res\drawable\ic_launcher_foreground.xml`
- `app\src\main\res\drawable\ic_person.xml`
- `app\src\main\res\drawable\ic_plant.xml`
- `app\src\main\res\drawable\ic_pot.xml`
- `app\src\main\res\drawable\ic_refresh.xml`
- `app\src\main\res\drawable\ic_schedule.xml`
- `app\src\main\res\drawable\ic_search.xml`
- `app\src\main\res\drawable\ic_star.xml`
- `app\src\main\res\drawable\ic_state_empty.xml`
- `app\src\main\res\drawable\ic_state_error.xml`
- `app\src\main\res\layout\activity_main.xml`
- `app\src\main\res\layout\fragment_add_ingredient.xml`
- `app\src\main\res\layout\fragment_favorites.xml`
- `app\src\main\res\layout\fragment_fridge.xml`
- `app\src\main\res\layout\fragment_home.xml`
- `app\src\main\res\layout\fragment_placeholder.xml`
- `app\src\main\res\layout\fragment_recipe_detail.xml`
- `app\src\main\res\layout\fragment_recipe_list.xml`
- `app\src\main\res\layout\item_ingredient.xml`
- `app\src\main\res\layout\item_recipe.xml`
- `app\src\main\res\layout\item_recipe_result.xml`
- `app\src\main\res\layout\layout_state.xml`
- `app\src\main\res\menu\bottom_nav_menu.xml`
- `app\src\main\res\mipmap-anydpi-v26\ic_launcher.xml`
- `app\src\main\res\mipmap-anydpi-v26\ic_launcher_round.xml`
- `app\src\main\res\values\chip_styles.xml`
- `app\src\main\res\values\colors.xml`
- `app\src\main\res\values\strings.xml`
- `app\src\main\res\values\themes.xml`
- `app\src\main\res\values-night\themes.xml`
- `app\src\main\res\xml\backup_rules.xml`
- `app\src\main\res\xml\data_extraction_rules.xml`
- `app\build.gradle.kts`
- `build.gradle.kts`
- `gradle\libs.versions.toml`

---

## `app\src\main\AndroidManifest.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">
    <uses-permission android:name="android.permission.INTERNET" />
    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.CuuHoTuLanh">
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:windowSoftInputMode="adjustResize">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
``
## `app\src\main\java\com\ute\cuuhotulanh\MainActivity.kt`

``kotlin
package com.ute.cuuhotulanh

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.ute.cuuhotulanh.databinding.ActivityMainBinding
import com.ute.cuuhotulanh.ui.FavoritesFragment
import com.ute.cuuhotulanh.ui.fridge.FridgeFragment
import com.ute.cuuhotulanh.ui.home.HomeFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        if (savedInstanceState == null) showFragment(HomeFragment())

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> showFragment(HomeFragment())
                R.id.nav_fridge -> showFragment(FridgeFragment())
                R.id.nav_favorite -> showFragment(FavoritesFragment())
                else -> return@setOnItemSelectedListener false
            }
            true
        }
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\data\local\AppDatabase.kt`

``kotlin
package com.ute.cuuhotulanh.data.local

import android.content.Context

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ute.cuuhotulanh.data.local.IngredientDao
import com.ute.cuuhotulanh.data.local.IngredientEntity

@Database(
    entities = [IngredientEntity::class],
    version = 2,
    exportSchema = false
)

abstract class AppDatabase : RoomDatabase() {
    abstract fun ingredientDao(): IngredientDao
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance =
                    Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "cuu_ho_tu_lanh.db"
                    )
                        .fallbackToDestructiveMigration(true)
                        .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\data\local\IngredientDao.kt`

``kotlin
package com.ute.cuuhotulanh.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface IngredientDao {
    @Query("SELECT * FROM fridge_ingredients" +
            " ORDER BY name_vi COLLATE NOCASE ASC")
    fun getAllIngredients(): Flow<List<IngredientEntity>>
    @Query("SELECT * FROM fridge_ingredients" +
            " WHERE id = :id" +
            " LIMIT 1")
    suspend fun getIngredientById(id: Long): IngredientEntity?
    @Query("SELECT * FROM fridge_ingredients" +
        " WHERE ingredient_id = :ingredientId" +
        " AND unit = :unit" + " AND expiry_date = :expiryDate" +
        " LIMIT 1")
    suspend fun getByIngredientUnitAndExpiry(ingredientId: String, unit: String, expiryDate: String): IngredientEntity?
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIngredient(ingredient: IngredientEntity): Long
    @Update
    suspend fun updateIngredient(ingredient: IngredientEntity): Int
    @Delete
    suspend fun deleteIngredient(ingredient: IngredientEntity): Int
    @Query("DELETE FROM fridge_ingredients" +
        " WHERE id = :id ")
    suspend fun deleteIngredientById(id: Long): Int
    @Transaction
    suspend fun addOrIncreaseIngredient(ingredient: IngredientEntity): Long {
        val existingIngredient =
            getByIngredientUnitAndExpiry(
                ingredient.ingredientId,
                ingredient.unit,
                ingredient.expiryDate ?: ""
            )
        return if (existingIngredient == null) {
            insertIngredient(ingredient)
        } else {
            val updatedIngredient =
                existingIngredient.copy(
                    quantity = existingIngredient.quantity + ingredient.quantity,
                    note = ingredient.note ?: existingIngredient.note,
                    updatedAt = System.currentTimeMillis()
                )
            updateIngredient(updatedIngredient)
            existingIngredient.id.toLong()
        }
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\data\local\IngredientEntity.kt`

``kotlin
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
``
## `app\src\main\java\com\ute\cuuhotulanh\data\repository\IngredientRepository.kt`

``kotlin
package com.ute.cuuhotulanh.data.repository
import com.ute.cuuhotulanh.data.local.IngredientDao
import com.ute.cuuhotulanh.data.local.IngredientEntity

import kotlinx.coroutines.flow.Flow

class IngredientRepository(private val ingredientDao: IngredientDao) {
    val allIngredients: Flow<List<IngredientEntity>> = ingredientDao.getAllIngredients()
    suspend fun addIngredient(ingredient: IngredientEntity): Long {
        require(ingredient.quantity > 0) {
            "Số lượng phải lớn hơn 0"
        }
        return ingredientDao.addOrIncreaseIngredient(ingredient)
    }
    suspend fun updateIngredient(ingredient: IngredientEntity): Int {
        require(ingredient.quantity > 0) {
            "Số lượng phải lớn hơn 0"
        }
        return ingredientDao.updateIngredient(
            ingredient.copy(updatedAt = System.currentTimeMillis())
        )
    }
    suspend fun deleteIngredientById(id: Long): Int {
        return ingredientDao.deleteIngredientById(id)
    }
    suspend fun getIngredientById(id: Long): IngredientEntity? {
        return ingredientDao.getIngredientById(id)
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\model\Ingredient.kt`

``kotlin
package com.ute.cuuhotulanh.model

data class Ingredient(
    val id: Long = 0,
    val name: String,
    val quantity: Int,
    val unit: String,
    val expiry: String,
    val shouldUseSoon: Boolean = false,
    val imageRes: Int
)
``
## `app\src\main\java\com\ute\cuuhotulanh\model\Recipe.kt`

``kotlin
package com.ute.cuuhotulanh.model

import com.ute.cuuhotulanh.R

data class Recipe(
    val id: Int,
    val name: String,
    val image:Int ,
    val time: Int,
    val ingredientEnough: String,
    val ingredientMiss: String
)
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\FavoritesFragment.kt`

``kotlin
package com.ute.cuuhotulanh.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.util.FakeData
import com.ute.cuuhotulanh.util.StateLayout
import com.ute.cuuhotulanh.util.UiState

class FavoritesFragment : Fragment(R.layout.fragment_favorites) {

    private lateinit var stateLayout: StateLayout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.rvFavorites)

        // Tạm lấy 3 món từ FakeData cho giống thiết kế, sau này thay bằng danh sách yêu thích thật.
        // showFavorite = true: hiện tim đỏ trên mỗi thẻ.
        recyclerView.adapter = RecipeResultAdapter(
            recipes = FakeData.recipes().take(3),
            showFavorite = true
        ) { recipeId ->
            openRecipeDetail(recipeId)
        }

        stateLayout = StateLayout(view, recyclerView) {
            // TODO: tải lại danh sách yêu thích
            stateLayout.render(UiState.LOADING)
        }
        stateLayout.setEmptyText(
            title = "Chưa có món yêu thích",
            message = "Bấm vào biểu tượng trái tim ở món ăn để lưu lại tại đây"
        )

        // Hiện danh sách bình thường. Để xem từng trạng thái, đổi CONTENT thành
        // LOADING / EMPTY / ERROR (hoặc nhấn giữ tiêu đề để chuyển lần lượt).
        stateLayout.render(UiState.CONTENT)

        // --- DEBUG: xóa khối này khi đã nối dữ liệu thật ---
        var debugIndex = UiState.CONTENT.ordinal
        view.findViewById<View>(R.id.tvTitle).setOnLongClickListener {
            debugIndex = (debugIndex + 1) % UiState.values().size
            stateLayout.render(UiState.values()[debugIndex])
            true
        }
        // --- HẾT DEBUG ---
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
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\RecipeDetailFragment.kt`

``kotlin
package com.ute.cuuhotulanh.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.ute.cuuhotulanh.R
class RecipeDetailFragment : Fragment(R.layout.fragment_recipe_detail) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<View>(R.id.btnBack).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

}
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\RecipeListFragment.kt`

``kotlin
package com.ute.cuuhotulanh.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.util.FakeData
import com.ute.cuuhotulanh.util.StateLayout
import com.ute.cuuhotulanh.util.UiState

class RecipeListFragment : Fragment(R.layout.fragment_recipe_list) {

    private lateinit var stateLayout: StateLayout
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvResultCount: TextView
    private lateinit var btnFewIngredients: MaterialButton
    private lateinit var btnQuick: MaterialButton

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.btnBack).setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        recyclerView = view.findViewById(R.id.rvRecipes)
        tvResultCount = view.findViewById(R.id.tvResultCount)
        btnFewIngredients = view.findViewById(R.id.chipFewIngredients)
        btnQuick = view.findViewById(R.id.chipQuick)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Dòng "Với trứng, cà chua, thịt cá,..." theo nguyên liệu nhận từ Home
        val ingredients = arguments?.getStringArrayList("ingredients").orEmpty()
        view.findViewById<TextView>(R.id.tvIngredientsSummary).text = when {
            ingredients.isEmpty() -> "Với nguyên liệu trong tủ lạnh của bạn"
            ingredients.size <= 3 -> "Với " + ingredients.joinToString(", ")
            else -> "Với " + ingredients.take(3).joinToString(", ") + ",..."
        }

        stateLayout = StateLayout(view, recyclerView) {
            // TODO: gọi lại API khi bấm "Thử lại" (tạm giả lập tải lại)
            stateLayout.render(UiState.LOADING)
            view.postDelayed({ applyFilters() }, 800)
        }
        stateLayout.setEmptyText(
            title = "Chưa tìm thấy món phù hợp",
            message = "Thử thêm nguyên liệu hoặc bỏ bớt bộ lọc nhé"
        )

        // Bấm nút lọc để bật/tắt, danh sách cập nhật ngay
        btnFewIngredients.addOnCheckedChangeListener { _, _ -> applyFilters() }
        btnQuick.addOnCheckedChangeListener { _, _ -> applyFilters() }

        applyFilters()

        // --- DEBUG: nhấn giữ tiêu đề để xem lần lượt các trạng thái. Xóa khi đã nối API thật ---
        var debugIndex = UiState.CONTENT.ordinal
        view.findViewById<View>(R.id.tvTitle).setOnLongClickListener {
            debugIndex = (debugIndex + 1) % UiState.values().size
            stateLayout.render(UiState.values()[debugIndex])
            true
        }
        // --- HẾT DEBUG ---
    }

    /**
     * Lọc theo dữ liệu giả:
     * - "Nấu nhanh": chỉ giữ món có thời gian <= 15 phút
     * - "Ít nguyên liệu nhất": sắp xếp món thiếu ít nguyên liệu lên trước
     */
    private fun applyFilters() {
        var recipes = FakeData.recipes()

        if (btnQuick.isChecked) {
            recipes = recipes.filter { it.time <= 15 }
        }
        if (btnFewIngredients.isChecked) {
            recipes = recipes.sortedBy { missingCount(it.ingredientMiss) }
        }

        // showFavorite = true: thiết kế có tim đỏ trên mỗi thẻ ở màn này
        recyclerView.adapter = RecipeResultAdapter(
            recipes = recipes,
            showFavorite = true
        ) { recipeId ->
            openRecipeDetail(recipeId)
        }

        tvResultCount.text = "Tìm thấy ${recipes.size} món phù hợp"
        stateLayout.render(if (recipes.isEmpty()) UiState.EMPTY else UiState.CONTENT)
    }

    /** "Thiếu 2" -> 2 */
    private fun missingCount(text: String): Int =
        text.filter { it.isDigit() }.toIntOrNull() ?: 0

    private fun openRecipeDetail(id: Int) {
        val fragment = RecipeDetailFragment()
        fragment.arguments = Bundle().apply { putInt("id", id) }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\RecipeResultAdapter.kt`

``kotlin
package com.ute.cuuhotulanh.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.util.gone
import com.ute.cuuhotulanh.util.show

class RecipeResultAdapter(
    private val recipes: List<Recipe>,
    private val showFavorite: Boolean = false,
    private val onItemClick: (Int) -> Unit = {}
) : RecyclerView.Adapter<RecipeResultAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imageRecipe)
        val name: TextView = itemView.findViewById(R.id.tvRecipeName)
        val time: TextView = itemView.findViewById(R.id.tvTime)
        val enough: TextView = itemView.findViewById(R.id.tvIngredientStatusEnough)
        val miss: TextView = itemView.findViewById(R.id.tvIngredientStatusMiss)
        val cardFavorite: View = itemView.findViewById(R.id.cardFavorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recipe_result, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val recipe = recipes[position]
        holder.image.setImageResource(recipe.image)
        holder.name.text = recipe.name
        holder.time.text = "${recipe.time} phút"
        holder.enough.text = recipe.ingredientEnough
        holder.miss.text = recipe.ingredientMiss

        // Mặc định ẩn tim. Màn Yêu thích sẽ truyền showFavorite = true
        if (showFavorite) holder.cardFavorite.show() else holder.cardFavorite.gone()

        holder.itemView.setOnClickListener { onItemClick(recipe.id) }
    }

    override fun getItemCount(): Int = recipes.size
}
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\AddIngredientFragment.kt`

``kotlin
package com.ute.cuuhotulanh.ui.fridge

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.databinding.FragmentAddIngredientBinding
import com.ute.cuuhotulanh.util.IngredientTranslator
import kotlinx.coroutines.launch
import java.util.Calendar

class AddIngredientFragment : Fragment(R.layout.fragment_add_ingredient) {

    private var selectedCategory: String = "Rau củ"
    private lateinit var binding: FragmentAddIngredientBinding
    private var editingIngredientId: Long = -1L
    private var existingIngredient: IngredientEntity? = null
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentAddIngredientBinding.bind(view)
        val viewModel = ViewModelProvider(requireActivity())[FridgeViewModel::class.java]
        editingIngredientId = arguments?.getLong("ingredient_id", -1L) ?: -1L
        binding.btnBack.setOnClickListener { parentFragmentManager.popBackStack() }

        val units = listOf("Quả", "Gram", "Kg", "Lít", "Hộp", "Bó")

        val adapter =
            ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, units)

        binding.autoUnit.setAdapter(adapter)
        binding.autoUnit.setText("Quả", false)

        val calendar = Calendar.getInstance()
        binding.etExpiryDate.setOnClickListener {
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(
                requireContext(),
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formatted = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    binding.etExpiryDate.setText(formatted)
                },
                year, month, day
            ).show()
        }

        val categoryButtons = listOf(
            R.id.btnCategoryVegetable to "Rau củ",
            R.id.btnCategoryMeat to "Thịt",
            R.id.btnCategoryWater to "Nước",
            R.id.btnCategoryEgg to "Trứng",
            R.id.btnCategoryFruit to "Trái cây",
            R.id.btnCategoryFish to "Cá",
            R.id.btnCategoryDry to "Đồ khô",
            R.id.btnCategoryOther to "Khác"
        )

        categoryButtons.forEach { (buttonId, categoryName) ->
            val button = view.findViewById<MaterialButton>(buttonId)
            button.setOnClickListener {
                selectedCategory = categoryName
                updateCategorySelection(view, categoryButtons)
            }
        }
        updateCategorySelection(view, categoryButtons)
        if (editingIngredientId != -1L) {
            binding.btnSaveIngredient.text = "Cập nhật nguyên liệu"
            binding.btnDeleteIngredient.visibility = View.VISIBLE
            viewLifecycleOwner.lifecycleScope.launch {
                val item = viewModel.getIngredientById(editingIngredientId)
                if (item != null) {
                    existingIngredient = item
                    binding.etIngredientName.setText(item.NameVi)
                    binding.etQuantity.setText(item.quantity.toString())
                    binding.autoUnit.setText(item.unit, false)
                    binding.etExpiryDate.setText(item.expiryDate)
                    binding.etNote.setText(item.note)
                    selectedCategory = item.category
                    updateCategorySelection(view, categoryButtons)
                }
            }
        }
        binding.btnDeleteIngredient.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                viewModel.DeleteIngredientById(editingIngredientId)
                parentFragmentManager.popBackStack()
            }
        }
        binding.btnSaveIngredient.setOnClickListener {
            val name = binding.etIngredientName.text?.toString()?.trim().orEmpty()
            val quantity = binding.etQuantity.text?.toString()?.trim().orEmpty()
            val unit = binding.autoUnit.text?.toString()?.trim().orEmpty()
            val expiry = binding.etExpiryDate.text?.toString()?.trim().orEmpty()
            val note = binding.etNote.text?.toString()?.trim().orEmpty()


            if (name.isBlank() || quantity.isBlank() || unit.isBlank() || expiry.isBlank()) {
                Toast.makeText(
                    requireContext(),
                    "Vui lòng nhập đầy đủ thông tin",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val quantityValue = quantity.toDoubleOrNull()
            if (quantityValue == null || quantityValue <= 0) {
                Toast.makeText(requireContext(), "Số lượng phải lớn hơn 0", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            val normalizedId = name.trim().lowercase().replace(Regex("\\s+"), "_")
            binding.btnSaveIngredient.isEnabled = false
            viewLifecycleOwner.lifecycleScope.launch {
                if (editingIngredientId == -1L) {
                    val entity = IngredientEntity(
                        ingredientId = normalizedId,
                        NameVi = name,
                        apiName = IngredientTranslator.toApiName(requireContext(), name),
                        category = selectedCategory,
                        quantity = quantityValue,
                        unit = unit,
                        note = note,
                        expiryDate = expiry
                    )

                    viewModel.addIngredient(
                        ingredient = entity,
                        onSuccess = {
                            if (!isAdded) return@addIngredient
                            binding.btnSaveIngredient.isEnabled = true
                            Toast.makeText(
                                requireContext(),
                                "Đã thêm nguyên liệu: $name ($selectedCategory)",
                                Toast.LENGTH_SHORT
                            ).show()
                            parentFragmentManager.popBackStack()
                        },
                        onError = { message ->
                            if (!isAdded) return@addIngredient
                            binding.btnSaveIngredient.isEnabled = true
                            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                        }
                    )
                }else {
                    val updatedEntity = existingIngredient!!.copy(
                        ingredientId = normalizedId,
                        NameVi = name,
                        apiName = IngredientTranslator.toApiName(requireContext(), name),
                        category = selectedCategory,
                        quantity = quantityValue,
                        unit = unit,
                        note = note,
                        expiryDate = expiry
                    )
                    viewModel.updateIngredient(
                        ingredient = updatedEntity,
                        onSuccess = {
                            Toast.makeText(requireContext(), "Đã cập nhật: $name", Toast.LENGTH_SHORT).show()
                            parentFragmentManager.popBackStack()
                            binding.btnDeleteIngredient.visibility = View.GONE
                        },
                        onError = { Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show() }
                    )
                }

            }
        }
    }

    private fun updateCategorySelection(view: View, categoryButtons: List<Pair<Int, String>>) {
        categoryButtons.forEach { (buttonId, categoryName) ->
            val button = view.findViewById<MaterialButton>(buttonId)
            val isSelected = categoryName == selectedCategory

            button.isSelected = isSelected
            if (isSelected) {
                val copiedIcon = button.icon?.constantState?.newDrawable()?.mutate()
                binding.ivIngredientPreview.setImageDrawable(copiedIcon)
                binding.ivIngredientPreview.imageTintList = null
            }
            button.setBackgroundTintList(
                ContextCompat.getColorStateList(
                    requireContext(),
                    if (isSelected) R.color.green_light else R.color.white
                )
            )
            button.setTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    if (isSelected) R.color.green_dark else R.color.gray_dark
                )
            )
            button.strokeColor = ContextCompat.getColorStateList(requireContext(), R.color.gray_light)
        }
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\FridgeFragment.kt`

``kotlin
package com.ute.cuuhotulanh.ui.fridge

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.databinding.FragmentFridgeBinding
import com.ute.cuuhotulanh.model.Ingredient
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit

class FridgeFragment : Fragment(R.layout.fragment_fridge) {

    private lateinit var binding: FragmentFridgeBinding
    private lateinit var adapter: IngredientAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentFridgeBinding.bind(view)

        adapter = IngredientAdapter(){ selectedIngredient ->
            navigateToIngredientDetail(selectedIngredient.id)
        }
        binding.rvIngredients.layoutManager = LinearLayoutManager(requireContext())
        binding.rvIngredients.adapter = adapter

        val viewModel = ViewModelProvider(requireActivity())[FridgeViewModel::class.java]

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allIngredients.collect { entities ->
                    val uiList = entities.map { it.toUiModel() }
                    adapter.updateData(uiList)
                }
            }
        }

        binding.btnAddIngredient.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddIngredientFragment())
                .addToBackStack(null)
                .commit()
        }
    }
    private fun navigateToIngredientDetail(id: Long){
        val fragment = AddIngredientFragment()

        val bundle = Bundle()
        bundle.putLong("ingredient_id", id)
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
    private fun IngredientEntity.toUiModel(): Ingredient {
        val (expiryText, useSoon) = formatExpiry(expiryDate)
        return Ingredient(
            id = id,
            name = NameVi,
            quantity = quantity.toInt(),
            unit = unit,
            expiry = expiryText,
            shouldUseSoon = useSoon,
            imageRes = getCategoryIcon(category)
        )
    }

    private fun getCategoryIcon(category: String): Int {
        return when (category) {
            "Rau củ" -> R.drawable.img_vegetable
            "Thịt" -> R.drawable.img_meat
            "Nước" -> R.drawable.img_milk
            "Trứng" -> R.drawable.img_egg
            "Trái cây" -> R.drawable.img_fruit
            "Cá" -> R.drawable.img_fish
            "Đồ khô" -> R.drawable.img_dried_goods
            else -> R.drawable.img_other
        }
    }

    private fun formatExpiry(expiryDate: String?): Pair<String, Boolean> {
        if (expiryDate.isNullOrBlank()) return "Chưa rõ HSD" to false
        return try {
            val sdf = SimpleDateFormat("d/M/yyyy", Locale.getDefault())
            val expDate = sdf.parse(expiryDate) ?: return expiryDate to false

            val today = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.time

            val diffDays = TimeUnit.MILLISECONDS.toDays(expDate.time - today.time)
            when {
                diffDays < 0 -> "Đã hết hạn" to true
                diffDays == 0L -> "Hết hạn hôm nay" to true
                diffDays <= 2L -> "Còn $diffDays ngày" to true
                else -> "Còn $diffDays ngày" to false
            }
        } catch (e: Exception) {
            expiryDate to false
        }
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\FridgeViewModel.kt`

``kotlin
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
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\IngredientAdapter.kt`

``kotlin
package com.ute.cuuhotulanh.ui.fridge

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.ItemIngredientBinding
import com.ute.cuuhotulanh.model.Ingredient

class IngredientAdapter(private var ingredients: List<Ingredient> = emptyList(), private val onItemClick: (Ingredient) -> Unit) : RecyclerView.Adapter<IngredientAdapter.IngredientViewHolder>() {
    fun updateData(newList: List<Ingredient>) {
        ingredients = newList
        notifyDataSetChanged()
    }
    class IngredientViewHolder(binding: ItemIngredientBinding) : RecyclerView.ViewHolder(binding.root) {
        val ivIcon: ImageView = binding.ivIngredientIcon
        val tvName: TextView = binding.tvIngredientName
        val tvMeta: TextView = binding.tvIngredientMeta
        val tvUseSoon: TextView = binding.tvUseSoon
        val ivArrow: ImageView = binding.ivArrow
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IngredientViewHolder {
        val binding = ItemIngredientBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return IngredientViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IngredientViewHolder, position: Int) {
        val ingredient = ingredients[position]

        holder.ivIcon.setImageResource(ingredient.imageRes)
        holder.tvName.text = ingredient.name
        holder.tvMeta.text = "${ingredient.quantity} ${ingredient.unit} · ${ingredient.expiry}"
        holder.itemView.setOnClickListener {
            onItemClick(ingredient)
        }
        if (ingredient.shouldUseSoon) {
            holder.tvUseSoon.visibility = View.VISIBLE
        } else {
            holder.tvUseSoon.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = ingredients.size
}
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\fridge\IngredientTranslator.kt`

``kotlin
package com.ute.cuuhotulanh.util

import android.content.Context
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions
import org.json.JSONArray
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull
import org.json.JSONObject

object IngredientTranslator {
    private var dictionary: MutableMap<String, String>? = null
    private var translator: Translator? = null
    private fun normalize(text: String): String {
        return text.trim().lowercase().replace(Regex("\\s+"), " ")
    }

    private fun loadDictionary(context: Context): MutableMap<String, String> {
        dictionary?.let { return it }
        val map = mutableMapOf<String, String>()
        try {
            val jsonText = context.assets.open("ingredients.json")
                .bufferedReader()
                .use { it.readText() }
                .trim()

            if (jsonText.startsWith("[")) {
                val jsonArray = JSONArray(jsonText)
                for (i in 0 until jsonArray.length()) {
                    val item = jsonArray.getJSONObject(i)
                    val vi = item.optString("nameVi").trim()
                    val en = item.optString("apiName").trim()
                    if (vi.isNotEmpty() && en.isNotEmpty()) {
                        map[normalize(vi)] = en
                    }
                }
            }
        }catch (e: Exception) {
                e.printStackTrace()
            }
            dictionary = map
            return map
    }

    private fun getTranslator(): Translator {
        return translator ?: Translation.getClient(TranslatorOptions.Builder()
                .setSourceLanguage(TranslateLanguage.VIETNAMESE)
                .setTargetLanguage(TranslateLanguage.ENGLISH)
                .build()
        ).also { translator = it }
    }
    suspend fun toApiName(context: Context, vietnameseName: String): String {
        val normalized = normalize(vietnameseName)
        val map = loadDictionary(context.applicationContext)

        val fromJson = map[normalize(vietnameseName)]
        if (!fromJson.isNullOrEmpty()) {
            return fromJson
        }
        return try {
            val translated = withTimeoutOrNull(10000L) {
                val mlTranslator = getTranslator()
                val conditions = DownloadConditions.Builder().build()
                mlTranslator.downloadModelIfNeeded(conditions).await()
                mlTranslator.translate(vietnameseName).await()
            }
            if (!translated.isNullOrBlank()) {
                val result = normalize(translated)
                map[normalized] = result
                result
            } else {
                normalized
            }
        } catch (e: Exception) {
            normalized
        }
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\home\HomeFragment.kt`

``kotlin
package com.ute.cuuhotulanh.ui.home

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.FragmentHomeBinding
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.ui.RecipeDetailFragment
import com.ute.cuuhotulanh.ui.RecipeListFragment

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var binding: FragmentHomeBinding
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FragmentHomeBinding.bind(view)
        super.onViewCreated(view, savedInstanceState)
        val listRecipe: List<Recipe> = listOf(
            Recipe(
                1,
                "Trứng xào cà chua",
                R.drawable.img_food,
                13,
                "Có 3 nguyên liệu",
                "Có 3 nguyên liệu"
            ),
            Recipe(
                2,
                "Bún đậu mắm tôm",
                R.drawable.img_food,
                13,
                "Có 3 nguyên liệu",
                "Có 3 nguyên liệu"
            ),
            Recipe(
                3,
                "Bánh mì chảo",
                R.drawable.img_food,
                13,
                "Có 3 nguyên liệu",
                "Có 3 nguyên liệu"
            ),
            Recipe(
                4,
                "Bánh mì chảo",
                R.drawable.img_food,
                13,
                "Có 3 nguyên liệu",
                "Có 3 nguyên liệu"
            ),
        )
        val adapter = RecipeAdapter(listRecipe) { selectedId ->
            navigateToRecipeDetail(selectedId)
        }
        binding.rvSuggestions.adapter = adapter

        setupIngredientInput(view)
        binding.btnSearch.setOnClickListener {
            navigateToRecipeList(getIngredients(view))
        }
    }

    private fun setupIngredientInput(view: View) {
        val inputLayout = binding.textInputLayoutIngredients
        val editText = binding.editTextIngredients
        val chipGroup = binding.chipGroupIngredients

        fun addChip() {
            val name = editText.text?.toString()?.trim().orEmpty()
            if (name.isEmpty()) return

            val exists = (0 until chipGroup.childCount).any {
                (chipGroup.getChildAt(it) as Chip).text.toString().equals(name, ignoreCase = true)
            }
            if (!exists) {
                val chip = Chip(requireContext()).apply {
                    text = name
                    isCloseIconVisible = true
                    setOnCloseIconClickListener { chipGroup.removeView(this) }
                }
                chipGroup.addView(chip)
            }
            editText.text?.clear()
        }

        inputLayout.setEndIconOnClickListener { addChip() }
        editText.imeOptions = EditorInfo.IME_ACTION_DONE
        editText.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                addChip()
                true
            } else {
                false
            }
        }
    }

    private fun getIngredients(view: View): List<String> {
        val chipGroup = binding.chipGroupIngredients
        return (0 until chipGroup.childCount).map {
            (chipGroup.getChildAt(it) as Chip).text.toString()
        }
    }

    private fun navigateToRecipeDetail(id: Int) {
        val fragment = RecipeDetailFragment()

        val bundle = Bundle()
        bundle.putInt("id", id)
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun navigateToRecipeList(ingredients: List<String>) {
        val fragment = RecipeListFragment()

        val bundle = Bundle()
        bundle.putStringArrayList("ingredients", ArrayList(ingredients))
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\ui\home\RecipeAdapter.kt`

``kotlin
package com.ute.cuuhotulanh.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.model.Recipe

class RecipeAdapter (private val recipes: List<Recipe>,private val onItemClick: (Int) -> Unit) : RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    class RecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView = itemView.findViewById<ImageView>(R.id.imageRecipe)
        val tvRecipeName = itemView.findViewById<TextView>(R.id.tvRecipeName)
        val tvTime = itemView.findViewById<TextView>(R.id.tvTime)
        val tvIngredientEnough = itemView.findViewById<TextView>(R.id.tvIngredientStatusEnough)
        val tvIngredientMiss = itemView.findViewById<TextView>(R.id.tvIngredientStatusMiss)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val view = LayoutInflater.from(parent.context).
        inflate(R.layout.item_recipe, parent, false)
        return RecipeViewHolder(view)
    }
    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        val recipe = recipes[position]
        holder.imageView?.setImageResource(recipe.image)
        holder.tvRecipeName.text = recipe.name
        holder.tvTime.text = "${recipe.time} phút"
        holder.tvIngredientEnough.text = recipe.ingredientEnough
        holder.tvIngredientMiss.text = recipe.ingredientMiss
        holder.itemView.setOnClickListener {
            onItemClick(recipe.id)
        }
    }
    override fun getItemCount(): Int {
        return recipes.size
    }
}
``
## `app\src\main\java\com\ute\cuuhotulanh\util\Extensions.kt`

``kotlin
// util/Extensions.kt
package com.ute.cuuhotulanh.util

import android.content.Context
import android.view.View
import android.widget.Toast

fun View.show() { visibility = View.VISIBLE }
fun View.gone() { visibility = View.GONE }
fun Context.toast(message: String) =
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
``
## `app\src\main\java\com\ute\cuuhotulanh\util\FakeData.kt`

``kotlin
package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.model.Recipe

object FakeData {
    fun recipes(): List<Recipe> = listOf(
        Recipe(1, "Trứng xào cà chua", R.drawable.img_food, 13, "Có 3 nguyên liệu", "Thiếu 1"),
        Recipe(2, "Bún đậu mắm tôm", R.drawable.img_food, 25, "Có 4 nguyên liệu", "Thiếu 2"),
        Recipe(3, "Bánh mì chảo", R.drawable.img_food, 15, "Có 2 nguyên liệu", "Thiếu 1"),
        Recipe(4, "Cơm tấm sườn", R.drawable.img_food, 30, "Có 5 nguyên liệu", "Thiếu 3")
    )
}
``
## `app\src\main\java\com\ute\cuuhotulanh\util\StateLayout.kt`

``kotlin
package com.ute.cuuhotulanh.util

import android.view.View
import android.widget.TextView
import com.google.android.material.button.MaterialButton
import com.ute.cuuhotulanh.R

/** Các trạng thái hiển thị của một màn danh sách. */
enum class UiState { CONTENT, LOADING, EMPTY, ERROR }

/**
 * Điều khiển layout_state.xml (đã include vào màn hình).
 *
 * @param root    view gốc của màn hình (view truyền vào onViewCreated)
 * @param content view hiển thị khi có dữ liệu (thường là RecyclerView)
 * @param onRetry được gọi khi bấm nút "Thử lại" ở trạng thái lỗi
 *
 * Dùng show() / gone() trong Extensions.kt để bật tắt từng khối.
 */
class StateLayout(
    root: View,
    private val content: View,
    onRetry: () -> Unit = {}
) {
    private val stateRoot: View = root.findViewById(R.id.stateRoot)
    private val loading: View = root.findViewById(R.id.layoutLoading)
    private val empty: View = root.findViewById(R.id.layoutEmpty)
    private val error: View = root.findViewById(R.id.layoutError)

    private val tvEmptyTitle: TextView = root.findViewById(R.id.tvEmptyTitle)
    private val tvEmptyMessage: TextView = root.findViewById(R.id.tvEmptyMessage)
    private val tvErrorTitle: TextView = root.findViewById(R.id.tvErrorTitle)
    private val tvErrorMessage: TextView = root.findViewById(R.id.tvErrorMessage)

    init {
        root.findViewById<MaterialButton>(R.id.btnRetry).setOnClickListener { onRetry() }
    }

    /** Đổi nội dung chữ của trạng thái rỗng (vd: màn Yêu thích). */
    fun setEmptyText(title: String, message: String) {
        tvEmptyTitle.text = title
        tvEmptyMessage.text = message
    }

    /** Đổi nội dung chữ của trạng thái lỗi nếu cần. */
    fun setErrorText(title: String, message: String) {
        tvErrorTitle.text = title
        tvErrorMessage.text = message
    }

    /** Chỉ một khối được hiện tại một thời điểm. */
    fun render(state: UiState) {
        if (state == UiState.CONTENT) content.show() else content.gone()
        if (state == UiState.LOADING) loading.show() else loading.gone()
        if (state == UiState.EMPTY) empty.show() else empty.gone()
        if (state == UiState.ERROR) error.show() else error.gone()

        // Không để lớp phủ chặn thao tác chạm vào danh sách khi đang hiện nội dung
        if (state == UiState.CONTENT) stateRoot.gone() else stateRoot.show()
    }
}
``
## `app\src\main\res\color\chip_bg_color.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:color="@color/fridge_green" android:state_checked="true" />
    <item android:color="@color/white" />
</selector>
``
## `app\src\main\res\color\chip_filter_bg.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:color="@color/green_dark" android:state_checked="true" />
    <item android:color="@android:color/transparent" />
</selector>
``
## `app\src\main\res\color\chip_filter_stroke.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:color="@color/green_dark" android:state_checked="true" />
    <item android:color="@color/text_primary" />
</selector>
``
## `app\src\main\res\color\chip_filter_text.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:color="@color/white" android:state_checked="true" />
    <item android:color="@color/gray_dark" />
</selector>
``
## `app\src\main\res\color\chip_text_color.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:color="@color/white" android:state_checked="true" />
    <item android:color="@color/fridge_green" />
</selector>
``
## `app\src\main\res\color\nav_item_color.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:state_checked="true" android:color="@color/green_dark"/>
    <item android:color="@color/nav_inactive"/>
</selector>
``
## `app\src\main\res\drawable\bg_circle_green_light.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="oval">
    <solid android:color="@color/green_light" />
</shape>
``
## `app\src\main\res\drawable\bg_circle_white.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="oval">
    <solid android:color="#FFFFFF" />
</shape>
``
## `app\src\main\res\drawable\bg_detail_sheet.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Nền phần nội dung màn Công thức: bo góc trên, đè lên cuối ảnh -->
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <solid android:color="@color/cream_bg" />
    <corners
        android:topLeftRadius="28dp"
        android:topRightRadius="28dp" />
</shape>
``
## `app\src\main\res\drawable\bg_favorites_gradient.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Nền màn Món yêu thích: xanh rất nhạt ở trên chuyển sang kem ở dưới -->
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <gradient
        android:angle="270"
        android:endColor="#FBF9F2"
        android:startColor="#EEF6EF"
        android:type="linear" />
</shape>
``
## `app\src\main\res\drawable\bg_ingredient_image.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="#F7E5E1" />
    <corners android:radius="18dp" />
</shape>
``
## `app\src\main\res\drawable\bg_orange_tag.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="#FFF3E8" />
    <corners android:radius="999dp" />
</shape>
``
## `app\src\main\res\drawable\bg_square_green_dark.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Ô số thứ tự các bước chế biến -->
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="@color/green_dark" />
    <corners android:radius="9dp" />
</shape>
``
## `app\src\main\res\drawable\bg_square_green_light.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Ô vuông bo góc xanh nhạt: dấu tick nguyên liệu đang có -->
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="@color/green_light" />
    <corners android:radius="7dp" />
</shape>
``
## `app\src\main\res\drawable\bg_square_orange_light.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Ô vuông bo góc cam nhạt: dấu + nguyên liệu còn thiếu -->
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="#FFEBDD" />
    <corners android:radius="7dp" />
</shape>
``
## `app\src\main\res\drawable\divider_line.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Đường kẻ mảnh dùng làm android:divider cho LinearLayout -->
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <size android:height="1dp" />
    <solid android:color="@color/divider_light" />
</shape>
``
## `app\src\main\res\drawable\ic_arrow_right.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">

    <path
        android:strokeColor="#1F2937"
        android:strokeWidth="2"
        android:strokeLineCap="round"
        android:strokeLineJoin="round"
        android:pathData="M9,6 L15,12 L9,18" />
</vector>
``
## `app\src\main\res\drawable\ic_calendar.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#00000000"
        android:strokeColor="#1F2937"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:strokeLineJoin="round"
        android:pathData="M7,3.5h10a2.5,2.5 0,0 1,2.5 2.5v12.5a2.5,2.5 0,0 1,-2.5 2.5H7A2.5,2.5 0,0 1,4.5 18.5V6A2.5,2.5 0,0 1,7 3.5Z"/>
    <path
        android:fillColor="#00000000"
        android:strokeColor="#1F2937"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:strokeLineJoin="round"
        android:pathData="M8,2.5v3M16,2.5v3M4.5,9.5h15"/>
</vector>
``
## `app\src\main\res\drawable\ic_favorite.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#000000"
        android:pathData="M16.5,3c-1.74,0 -3.41,0.81 -4.5,2.09C10.91,3.81 9.24,3 7.5,3 4.42,3 2,5.42 2,8.5c0,3.78 3.4,6.86 8.55,11.54L12,21.35l1.45,-1.32C18.6,15.36 22,12.28 22,8.5 22,5.42 19.58,3 16.5,3zM12.1,18.55l-0.1,0.1 -0.1,-0.1C7.14,14.24 4,11.39 4,8.5 4,6.5 5.5,5 7.5,5c1.54,0 3.04,0.99 3.57,2.36h1.87C13.46,5.99 14.96,5 16.5,5c2,0 3.5,1.5 3.5,3.5 0,2.89 -3.14,5.74 -7.9,10.05z"/>
</vector>
``
## `app\src\main\res\drawable\ic_fridge.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#000000"
        android:pathData="M18,2.01L6,2c-1.1,0 -2,0.89 -2,2v16c0,1.1 0.9,2 2,2h12c1.1,0 2,-0.9 2,-2L20,4c0,-1.11 -0.9,-1.99 -2,-1.99zM18,20L6,20v-9h12v9zM18,9L6,9L6,4h12v5zM8,5h2v3L8,8zM8,12h2v5L8,17z"/>
</vector>
``
## `app\src\main\res\drawable\ic_heart_outline.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Trái tim viền rỗng: tint + alpha trong layout để làm hình mờ ở banner -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#FF000000"
        android:pathData="M16.5,3c-1.74,0 -3.41,0.81 -4.5,2.09C10.91,3.81 9.24,3 7.5,3 4.42,3 2,5.42 2,8.5c0,3.78 3.4,6.86 8.55,11.54L12,21.35l1.45,-1.32C18.6,15.36 22,12.28 22,8.5 22,5.42 19.58,3 16.5,3zM12.1,18.55l-0.1,0.1 -0.1,-0.1C7.14,14.24 4,11.39 4,8.5 4,6.5 5.5,5 7.5,5c1.54,0 3.04,0.99 3.57,2.36h1.87C13.46,5.99 14.96,5 16.5,5c2,0 3.5,1.5 3.5,3.5 0,2.89 -3.14,5.74 -7.9,10.05z" />
</vector>
``
## `app\src\main\res\drawable\ic_heart_red.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#E8523F"
        android:pathData="M12,21.35l-1.45,-1.32C5.4,15.36 2,12.28 2,8.5 2,5.42 4.42,3 7.5,3c1.74,0 3.41,0.81 4.5,2.09C13.09,3.81 14.76,3 16.5,3 19.58,3 22,5.42 22,8.5c0,3.78 -3.4,6.86 -8.55,11.54L12,21.35z" />
</vector>
``
## `app\src\main\res\drawable\ic_home.xml`

``xml
<!--
  ~ Copyright (C) 2026 The Android Open Source Project
  ~
  ~ Licensed under the Apache License, Version 2.0 (the "License");
  ~ you may not use this file except in compliance with the License.
  ~ You may obtain a copy of the License at
  ~
  ~      http://www.apache.org/licenses/LICENSE-2.0
  ~
  ~ Unless required by applicable law or agreed to in writing, software
  ~ distributed under the License is distributed on an "AS IS" BASIS,
  ~ WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  ~ See the License for the specific language governing permissions and
  ~ limitations under the License.
  -->
<vector xmlns:android="http://schemas.android.com/apk/res/android" android:height="24dp" android:tint="#000000" android:viewportHeight="960" android:viewportWidth="960" android:width="24dp">
      
    <path android:fillColor="@android:color/white" android:pathData="M700,760L740,760L740,660L840,660L840,620L740,620L740,520L700,520L700,620L600,620L600,660L700,660L700,760ZM720,840Q637,840 578.5,781.5Q520,723 520,640Q520,557 578.5,498.5Q637,440 720,440Q803,440 861.5,498.5Q920,557 920,640Q920,723 861.5,781.5Q803,840 720,840ZM160,760L160,280L480,40L800,280L800,372Q781,366 761,363Q741,360 720,360L720,320L480,140L240,320L240,680L443,680Q446,701 452,721Q458,741 467,760L160,760ZM480,410L480,410L480,410L480,410L480,410Q480,410 480,410Q480,410 480,410Q480,410 480,410Q480,410 480,410Z"/>
    
</vector>
``
## `app\src\main\res\drawable\ic_launcher_background.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path
        android:fillColor="#3DDC84"
        android:pathData="M0,0h108v108h-108z" />
    <path
        android:fillColor="#00000000"
        android:pathData="M9,0L9,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,0L19,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M29,0L29,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M39,0L39,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M49,0L49,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M59,0L59,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M69,0L69,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M79,0L79,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M89,0L89,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M99,0L99,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,9L108,9"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,19L108,19"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,29L108,29"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,39L108,39"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,49L108,49"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,59L108,59"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,69L108,69"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,79L108,79"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,89L108,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,99L108,99"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,29L89,29"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,39L89,39"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,49L89,49"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,59L89,59"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,69L89,69"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,79L89,79"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M29,19L29,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M39,19L39,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M49,19L49,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M59,19L59,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M69,19L69,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M79,19L79,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
</vector>
``
## `app\src\main\res\drawable\ic_launcher_foreground.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:aapt="http://schemas.android.com/aapt"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path android:pathData="M31,63.928c0,0 6.4,-11 12.1,-13.1c7.2,-2.6 26,-1.4 26,-1.4l38.1,38.1L107,108.928l-32,-1L31,63.928z">
        <aapt:attr name="android:fillColor">
            <gradient
                android:endX="85.84757"
                android:endY="92.4963"
                android:startX="42.9492"
                android:startY="49.59793"
                android:type="linear">
                <item
                    android:color="#44000000"
                    android:offset="0.0" />
                <item
                    android:color="#00000000"
                    android:offset="1.0" />
            </gradient>
        </aapt:attr>
    </path>
    <path
        android:fillColor="#FFFFFF"
        android:fillType="nonZero"
        android:pathData="M65.3,45.828l3.8,-6.6c0.2,-0.4 0.1,-0.9 -0.3,-1.1c-0.4,-0.2 -0.9,-0.1 -1.1,0.3l-3.9,6.7c-6.3,-2.8 -13.4,-2.8 -19.7,0l-3.9,-6.7c-0.2,-0.4 -0.7,-0.5 -1.1,-0.3C38.8,38.328 38.7,38.828 38.9,39.228l3.8,6.6C36.2,49.428 31.7,56.028 31,63.928h46C76.3,56.028 71.8,49.428 65.3,45.828zM43.4,57.328c-0.8,0 -1.5,-0.5 -1.8,-1.2c-0.3,-0.7 -0.1,-1.5 0.4,-2.1c0.5,-0.5 1.4,-0.7 2.1,-0.4c0.7,0.3 1.2,1 1.2,1.8C45.3,56.528 44.5,57.328 43.4,57.328L43.4,57.328zM64.6,57.328c-0.8,0 -1.5,-0.5 -1.8,-1.2s-0.1,-1.5 0.4,-2.1c0.5,-0.5 1.4,-0.7 2.1,-0.4c0.7,0.3 1.2,1 1.2,1.8C66.5,56.528 65.6,57.328 64.6,57.328L64.6,57.328z"
        android:strokeWidth="1"
        android:strokeColor="#00000000" />
</vector>
``
## `app\src\main\res\drawable\ic_person.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Hình người (khẩu phần), nét viền -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.8"
        android:pathData="M12,4.5a3.5,3.5 0,1 0,0 7a3.5,3.5 0,1 0,0 -7" />
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:pathData="M5,20c0,-3.3 3.1,-5.5 7,-5.5s7,2.2 7,5.5" />
</vector>
``
## `app\src\main\res\drawable\ic_plant.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Cây nhỏ trong chậu: icon ở banner màn Món yêu thích (icon nhiều màu, không tint) -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="28dp"
    android:height="28dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <!-- Lá trái -->
    <path
        android:fillColor="#2F8F46"
        android:pathData="M12,14.5C12,10.5 9.5,7.8 4.5,7.8c0,4.2 2.6,6.7 7.5,6.7z" />
    <!-- Lá phải -->
    <path
        android:fillColor="#4CAF62"
        android:pathData="M12.4,12.5c0,-3.8 2.1,-6.5 7.1,-6.5 0,3.9 -2.2,6.5 -7.1,6.5z" />
    <!-- Thân -->
    <path
        android:fillColor="#2F8F46"
        android:pathData="M11.3,14h1.4v2.2h-1.4z" />
    <!-- Chậu -->
    <path
        android:fillColor="#E4572E"
        android:pathData="M6.5,16h11l-1.3,5.2c-0.1,0.5 -0.5,0.8 -1,0.8H8.8c-0.5,0 -0.9,-0.3 -1,-0.8z" />
    <path
        android:fillColor="#C94623"
        android:pathData="M6,15.2h12c0.4,0 0.7,0.3 0.7,0.7v0.1c0,0.4 -0.3,0.7 -0.7,0.7H6c-0.4,0 -0.7,-0.3 -0.7,-0.7v-0.1c0,-0.4 0.3,-0.7 0.7,-0.7z" />
</vector>
``
## `app\src\main\res\drawable\ic_pot.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="48dp"
    android:height="48dp"
    android:viewportWidth="48"
    android:viewportHeight="48">
    <path
        android:pathData="M8,26 H34 V32 A8,8 0 0 1 26,40 H16 A8,8 0 0 1 8,32 Z"
        android:strokeColor="@color/fridge_green"
        android:strokeWidth="3"
        android:strokeLineJoin="round" />
    <path
        android:pathData="M34,29 L44,29"
        android:strokeColor="@color/fridge_green"
        android:strokeWidth="3"
        android:strokeLineCap="round" />
    <path
        android:pathData="M14,20 C12,17 16,15 14,12 M22,20 C20,17 24,15 22,12 M30,20 C28,17 32,15 30,12"
        android:strokeColor="@color/fridge_green"
        android:strokeWidth="2.5"
        android:strokeLineCap="round" />
</vector>
``
## `app\src\main\res\drawable\ic_refresh.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#FF000000"
        android:pathData="M17.65,6.35C16.2,4.9 14.21,4 12,4c-4.42,0 -7.99,3.58 -7.99,8s3.57,8 7.99,8c3.73,0 6.84,-2.55 7.73,-6h-2.08c-0.82,2.33 -3.04,4 -5.65,4 -3.31,0 -6,-2.69 -6,-6s2.69,-6 6,-6c1.66,0 3.14,0.69 4.22,1.78L13,11h7V4l-2.35,2.35z" />
</vector>
``
## `app\src\main\res\drawable\ic_schedule.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#000000"
        android:pathData="M11.99,2C6.47,2 2,6.48 2,12s4.47,10 9.99,10C17.52,22 22,17.52 22,12S17.52,2 11.99,2zM12,20c-4.42,0 -8,-3.58 -8,-8s3.58,-8 8,-8 8,3.58 8,8 -3.58,8 -8,8zM12.5,7H11v6l5.25,3.15 0.75,-1.23 -4.5,-2.67z"/>
</vector>
``
## `app\src\main\res\drawable\ic_search.xml`

``xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#000000"
        android:pathData="M15.5,14h-0.79l-0.28,-0.27C15.41,12.59 16,11.11 16,9.5 16,5.91 13.09,3 9.5,3S3,5.91 3,9.5 5.91,16 9.5,16c1.61,0 3.09,-0.59 4.23,-1.57l0.27,0.28v0.79l5,4.99L20.49,19l-4.99,-5zM9.5,14C7.01,14 5,11.99 5,9.5S7.01,5 9.5,5 14,7.01 14,9.5 11.99,14 9.5,14z"/>
</vector>
``
## `app\src\main\res\drawable\ic_star.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Ngôi sao viền (độ khó) -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeLineJoin="round"
        android:strokeWidth="1.7"
        android:pathData="M12,3.5l2.6,5.6 6,0.7 -4.5,4.1 1.2,6 -5.3,-3 -5.3,3 1.2,-6 -4.5,-4.1 6,-0.7z" />
</vector>
``
## `app\src\main\res\drawable\ic_state_empty.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Tô bát có hơi nóng: dùng cho trạng thái "không có kết quả" -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#FF000000"
        android:pathData="M3,12h18c0,4.97 -4.03,9 -9,9s-9,-4.03 -9,-9z" />
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.6"
        android:strokeLineCap="round"
        android:pathData="M8,8.5c0,-1.2 1.2,-1.6 1.2,-2.8S8,3.9 8,3" />
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.6"
        android:strokeLineCap="round"
        android:pathData="M12,8.5c0,-1.2 1.2,-1.6 1.2,-2.8S12,3.9 12,3" />
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.6"
        android:strokeLineCap="round"
        android:pathData="M16,8.5c0,-1.2 1.2,-1.6 1.2,-2.8S16,3.9 16,3" />
</vector>
``
## `app\src\main\res\drawable\ic_state_error.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Wi-Fi bị gạch chéo: dùng cho trạng thái "lỗi mạng" -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:pathData="M2,9c5.5,-5 14.5,-5 20,0" />
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:pathData="M5,12.5c3.9,-3.5 10.1,-3.5 14,0" />
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:pathData="M8.5,16c2,-1.7 5,-1.7 7,0" />
    <path
        android:fillColor="#FF000000"
        android:pathData="M12,18.3m-1.3,0a1.3,1.3 0,1 1,2.6 0a1.3,1.3 0,1 1,-2.6 0" />
    <path
        android:fillColor="#00000000"
        android:strokeColor="#FF000000"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:pathData="M4,3.5L20,20.5" />
</vector>
``
## `app\src\main\res\layout\activity_main.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/cream_bg">

    <androidx.fragment.app.FragmentContainerView
        android:id="@+id/fragment_container"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toTopOf="@id/bottom_nav"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        android:name="com.ute.cuuhotulanh.ui.home.HomeFragment" />

    <com.google.android.material.bottomnavigation.BottomNavigationView
        android:id="@+id/bottom_nav"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:background="@android:color/white"
        app:menu="@menu/bottom_nav_menu"
        app:labelVisibilityMode="labeled"
        app:itemIconTint="@color/nav_item_color"
        app:itemTextColor="@color/nav_item_color"
        app:itemActiveIndicatorStyle="@style/App.ActiveIndicator"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"/>
</androidx.constraintlayout.widget.ConstraintLayout>
``
## `app\src\main\res\layout\fragment_add_ingredient.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/cream_bg">

    <androidx.core.widget.NestedScrollView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:fillViewport="true">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:paddingHorizontal="20dp"
            android:paddingTop="12dp"
            android:paddingBottom="28dp">

            <androidx.constraintlayout.widget.ConstraintLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginBottom="18dp">

                <ImageButton
                    android:id="@+id/btnBack"
                    android:layout_width="36dp"
                    android:layout_height="36dp"
                    android:background="@drawable/bg_circle_white"
                    android:src="@drawable/ic_back"
                    android:contentDescription="@string/back"
                    app:tint="@color/dark"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintTop_toTopOf="parent"
                    app:layout_constraintBottom_toBottomOf="parent" />

                <TextView
                    android:id="@+id/tvTitle"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="Thêm nguyên liệu"
                    android:textColor="@color/gray_dark"
                    android:textSize="20sp"
                    android:textStyle="bold"
                    app:layout_constraintTop_toTopOf="parent"
                    app:layout_constraintBottom_toBottomOf="parent"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintEnd_toEndOf="parent" />
            </androidx.constraintlayout.widget.ConstraintLayout>

            <FrameLayout
                android:layout_width="120dp"
                android:layout_height="120dp"
                android:layout_gravity="center_horizontal"
                android:background="@drawable/bg_ingredient_image"
                android:padding="16dp">

                <ImageView
                    android:id="@+id/ivIngredientPreview"
                    android:layout_width="match_parent"
                    android:layout_height="match_parent"
                    android:scaleType="centerInside"
                    android:src="@drawable/ic_add"
                    android:contentDescription="@string/ingredient_icon"
                    app:tint="@color/green_dark" />
            </FrameLayout>

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="20dp"
                android:text="Tên nguyên liệu"
                android:textColor="@color/gray_dark"
                android:textSize="16sp"
                android:textStyle="bold" />

            <com.google.android.material.textfield.TextInputLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="20dp"
                app:boxBackgroundMode="outline"
                app:boxCornerRadiusBottomEnd="12dp"
                app:boxCornerRadiusBottomStart="12dp"
                app:boxCornerRadiusTopEnd="12dp"
                app:boxCornerRadiusTopStart="12dp"
                app:boxStrokeColor="@color/gray_light"
                android:background="@color/white"
                app:hintEnabled="false">

                <com.google.android.material.textfield.TextInputEditText
                    android:id="@+id/etIngredientName"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:hint="Tên nguyên liệu"
                    android:textSize="15sp"
                    android:inputType="text" />
            </com.google.android.material.textfield.TextInputLayout>

            <GridLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="12dp"
                android:columnCount="2"
                android:useDefaultMargins="true">

                <LinearLayout
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_columnWeight="1"
                    android:orientation="vertical">

                    <TextView
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:layout_marginTop="8dp"
                        android:text="Số lượng"
                        android:textColor="@color/gray_dark"
                        android:textSize="16sp"
                        android:textStyle="bold" />

                    <com.google.android.material.textfield.TextInputLayout
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:layout_weight="1"
                        android:layout_marginEnd="8dp"
                        android:layout_marginTop="20dp"
                        app:boxBackgroundMode="outline"
                        app:boxCornerRadiusBottomEnd="12dp"
                        app:boxCornerRadiusBottomStart="12dp"
                        app:boxCornerRadiusTopEnd="12dp"
                        app:boxCornerRadiusTopStart="12dp"
                        app:boxStrokeColor="@color/gray_light"
                        android:background="@color/white"
                        app:hintEnabled="false">

                        <com.google.android.material.textfield.TextInputEditText
                            android:id="@+id/etQuantity"
                            android:layout_width="match_parent"
                            android:layout_height="wrap_content"
                            android:hint="Số lượng"
                            android:inputType="number"
                            android:textSize="15sp" />
                    </com.google.android.material.textfield.TextInputLayout>

                </LinearLayout>

                <LinearLayout
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_columnWeight="1"
                    android:orientation="vertical">

                    <TextView
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:layout_marginTop="8dp"
                        android:text="Đơn vị"
                        android:textColor="@color/gray_dark"
                        android:textSize="16sp"
                        android:textStyle="bold" />

                    <com.google.android.material.textfield.TextInputLayout
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:layout_weight="1"
                        android:layout_marginStart="8dp"
                        android:background="@color/white"
                        style="@style/Widget.MaterialComponents.TextInputLayout.OutlinedBox.ExposedDropdownMenu"
                        app:boxCornerRadiusBottomEnd="12dp"
                        app:boxCornerRadiusBottomStart="12dp"
                        app:boxCornerRadiusTopEnd="12dp"
                        app:boxCornerRadiusTopStart="12dp"
                        android:layout_marginTop="20dp"
                        app:boxStrokeColor="@color/gray_light"
                        app:hintEnabled="false">

                        <AutoCompleteTextView
                            android:id="@+id/autoUnit"
                            android:layout_width="match_parent"
                            android:layout_height="wrap_content"
                            android:hint="Đơn vị"
                            android:inputType="none"
                            android:textSize="15sp" />
                    </com.google.android.material.textfield.TextInputLayout>

                </LinearLayout>

            </GridLayout>

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="20dp"
                android:text="Ngày hết hạn"
                android:textColor="@color/gray_dark"
                android:textSize="16sp"
                android:textStyle="bold" />

            <com.google.android.material.textfield.TextInputLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="20dp"
                android:background="@color/white"
                app:boxBackgroundMode="outline"
                app:boxCornerRadiusBottomEnd="12dp"
                app:boxCornerRadiusBottomStart="12dp"
                app:boxCornerRadiusTopEnd="12dp"
                app:boxCornerRadiusTopStart="12dp"
                app:boxStrokeColor="@color/gray_light"
                app:endIconMode="custom"
                app:endIconDrawable="@drawable/ic_calendar"
                app:endIconTint="@color/gray_dark"
                app:hintEnabled="false">

                <com.google.android.material.textfield.TextInputEditText
                    android:id="@+id/etExpiryDate"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:hint="Ngày hết hạn"
                    android:focusable="false"
                    android:clickable="true"
                    android:textSize="15sp" />
            </com.google.android.material.textfield.TextInputLayout>

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="20dp"
                android:text="Danh mục"
                android:textColor="@color/gray_dark"
                android:textSize="16sp"
                android:textStyle="bold" />

            <GridLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="12dp"
                android:columnCount="4"
                android:rowCount="2"
                android:useDefaultMargins="true">

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnCategoryVegetable"
                    style="@style/Widget.MaterialComponents.Button.OutlinedButton"
                    android:layout_width="0dp"
                    android:layout_height="56dp"
                    android:paddingStart="8dp"
                    android:paddingEnd="8dp"
                    android:layout_columnWeight="1"
                    android:textAllCaps="false"
                    android:text="Rau củ"
                    android:textSize="13sp"
                    android:gravity="center"
                    android:textColor="@color/gray_dark"
                    app:icon="@drawable/img_vegetable"
                    app:iconTint="@null"
                    app:strokeColor="@color/gray_light"
                    app:cornerRadius="12dp" />

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnCategoryMeat"
                    style="@style/Widget.MaterialComponents.Button.OutlinedButton"
                    android:layout_width="0dp"
                    android:layout_height="56dp"
                    android:paddingStart="8dp"
                    android:paddingEnd="8dp"
                    android:layout_columnWeight="1"
                    android:text="Thịt"
                    android:textSize="13sp"
                    android:gravity="center"
                    android:textAllCaps="false"
                    android:textColor="@color/gray_dark"
                    app:icon="@drawable/img_meat"
                    app:iconTint="@null"
                    app:strokeColor="@color/gray_light"
                    app:cornerRadius="12dp" />

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnCategoryWater"
                    style="@style/Widget.MaterialComponents.Button.OutlinedButton"
                    android:layout_width="0dp"
                    android:layout_height="56dp"
                    android:paddingStart="8dp"
                    android:paddingEnd="8dp"
                    android:layout_columnWeight="1"
                    android:text="Nước"
                    android:textSize="13sp"
                    android:gravity="center"
                    android:textColor="@color/gray_dark"
                    android:textAllCaps="false"
                    app:icon="@drawable/img_milk"
                    app:iconTint="@null"
                    app:strokeColor="@color/gray_light"
                    app:cornerRadius="12dp" />

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnCategoryEgg"
                    style="@style/Widget.MaterialComponents.Button.OutlinedButton"
                    android:layout_width="0dp"
                    android:layout_height="56dp"
                    android:paddingStart="8dp"
                    android:paddingEnd="8dp"
                    android:layout_columnWeight="1"
                    android:text="Trứng"
                    android:textSize="13sp"
                    android:gravity="center"
                    android:textAllCaps="false"
                    android:textColor="@color/gray_dark"
                    app:icon="@drawable/img_egg"
                    app:iconTint="@null"
                    app:strokeColor="@color/gray_light"
                    app:cornerRadius="12dp" />

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnCategoryFruit"
                    style="@style/Widget.MaterialComponents.Button.OutlinedButton"
                    android:layout_width="0dp"
                    android:layout_height="56dp"
                    android:paddingStart="6dp"
                    android:paddingEnd="6dp"
                    android:layout_columnWeight="1"
                    android:text="Trái cây"
                    android:textSize="13sp"
                    android:gravity="center"
                    android:textColor="@color/gray_dark"
                    android:textAllCaps="false"
                    app:icon="@drawable/img_fruit"
                    app:iconTint="@null"
                    app:strokeColor="@color/gray_light"
                    app:cornerRadius="12dp" />

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnCategoryFish"
                    style="@style/Widget.MaterialComponents.Button.OutlinedButton"
                    android:layout_width="0dp"
                    android:layout_height="56dp"
                    android:paddingStart="8dp"
                    android:paddingEnd="8dp"
                    android:layout_columnWeight="1"
                    android:text="Cá"
                    android:textSize="13sp"
                    android:gravity="center"
                    android:textColor="@color/gray_dark"
                    android:textAllCaps="false"
                    app:icon="@drawable/img_fish"
                    app:iconTint="@null"
                    app:strokeColor="@color/gray_light"
                    app:cornerRadius="12dp" />

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnCategoryDry"
                    style="@style/Widget.MaterialComponents.Button.OutlinedButton"
                    android:layout_width="0dp"
                    android:layout_height="56dp"
                    android:paddingStart="8dp"
                    android:paddingEnd="8dp"
                    android:layout_columnWeight="1"
                    android:text="Đồ khô"
                    android:textSize="13sp"
                    android:gravity="center"
                    android:textColor="@color/gray_dark"
                    android:textAllCaps="false"
                    app:icon="@drawable/img_dried_goods"
                    app:iconTint="@null"
                    app:strokeColor="@color/gray_light"
                    app:cornerRadius="12dp" />

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnCategoryOther"
                    style="@style/Widget.MaterialComponents.Button.OutlinedButton"
                    android:layout_width="0dp"
                    android:layout_height="56dp"
                    android:paddingStart="8dp"
                    android:paddingEnd="8dp"
                    android:layout_columnWeight="1"
                    android:text="Khác"
                    android:textSize="13sp"
                    android:gravity="center"
                    android:textColor="@color/gray_dark"
                    android:textAllCaps="false"
                    app:icon="@drawable/img_other"
                    app:iconTint="@null"
                    app:strokeColor="@color/gray_light"
                    app:cornerRadius="12dp" />
            </GridLayout>

            <com.google.android.material.textfield.TextInputLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="20dp"
                android:background="@color/white"
                app:boxBackgroundMode="outline"
                app:boxCornerRadiusBottomEnd="12dp"
                app:boxCornerRadiusBottomStart="12dp"
                app:boxCornerRadiusTopEnd="12dp"
                app:boxCornerRadiusTopStart="12dp"
                app:boxStrokeColor="@color/gray_light"
                app:hintEnabled="false">

                <com.google.android.material.textfield.TextInputEditText
                    android:id="@+id/etNote"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:gravity="top|start"
                    android:hint="Ghi chú"
                    android:inputType="textMultiLine"
                    android:textSize="16sp" />
            </com.google.android.material.textfield.TextInputLayout>


            <androidx.constraintlayout.widget.ConstraintLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="20dp"
                android:paddingTop="10dp"
                android:orientation="horizontal">

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnSaveIngredient"
                    android:layout_width="0dp"
                    android:layout_height="52dp"
                    android:text="Lưu nguyên liệu"
                    android:layout_weight="1"
                    android:textAllCaps="false"
                    android:textColor="@color/white"
                    android:textStyle="bold"
                    android:textSize="15sp"
                    android:backgroundTint="@color/green_dark"
                    app:cornerRadius="16dp"
                    app:layout_constraintTop_toTopOf="parent"
                    app:layout_constraintEnd_toStartOf="@id/btnDeleteIngredient"
                    app:layout_constraintStart_toStartOf="parent"/>

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btnDeleteIngredient"
                    android:layout_width="0dp"
                    android:layout_height="52dp"
                    android:text="Xóa nguyên liệu"
                    android:layout_weight="1"
                    android:textAllCaps="false"
                    android:textColor="@color/white"
                    android:visibility="gone"
                    android:textStyle="bold"
                    android:textSize="15sp"
                    android:backgroundTint="@color/red"
                    app:cornerRadius="16dp"
                    app:layout_constraintTop_toTopOf="@id/btnSaveIngredient"
                    app:layout_constraintStart_toEndOf="@id/btnSaveIngredient"
                    app:layout_constraintEnd_toEndOf="parent" />

            </androidx.constraintlayout.widget.ConstraintLayout>
        </LinearLayout>

    </androidx.core.widget.NestedScrollView>

</FrameLayout>
``
## `app\src\main\res\layout\fragment_favorites.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@drawable/bg_favorites_gradient"
    android:orientation="vertical"
    android:paddingHorizontal="20dp"
    android:paddingTop="16dp">

    <!-- Header -->
    <TextView
        android:id="@+id/tvFavoritesLabel"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:letterSpacing="0.04"
        android:text="BỘ SƯU TẬP CỦA BẠN"
        android:textColor="@color/green_dark"
        android:textSize="12sp"
        android:textStyle="bold" />

    <TextView
        android:id="@+id/tvTitle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="2dp"
        android:text="Món yêu thích"
        android:textColor="@color/gray_dark"
        android:textSize="28sp" />

    <!-- Banner xanh nhạt -->
    <com.google.android.material.card.MaterialCardView
        android:id="@+id/cardBanner"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        app:cardBackgroundColor="@color/banner_green"
        app:cardCornerRadius="16dp"
        app:cardElevation="0dp">

        <androidx.constraintlayout.widget.ConstraintLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:paddingHorizontal="16dp"
            android:paddingVertical="16dp">

            <!-- Trái tim lớn mờ bên phải -->
            <ImageView
                android:id="@+id/ivBannerHeart"
                android:layout_width="84dp"
                android:layout_height="84dp"
                android:alpha="0.35"
                android:contentDescription="@null"
                android:src="@drawable/ic_heart_outline"
                app:layout_constraintBottom_toBottomOf="parent"
                app:layout_constraintEnd_toEndOf="parent"
                app:layout_constraintTop_toTopOf="parent"
                app:tint="@color/green_dark" />

            <ImageView
                android:id="@+id/ivBannerPlant"
                android:layout_width="28dp"
                android:layout_height="28dp"
                android:contentDescription="@null"
                android:src="@drawable/ic_plant"
                app:layout_constraintStart_toStartOf="parent"
                app:layout_constraintTop_toTopOf="parent" />

            <TextView
                android:id="@+id/tvBannerTitle"
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_marginTop="10dp"
                android:layout_marginEnd="12dp"
                android:fontFamily="sans-serif-medium"
                android:text="Lưu lại hương vị chính"
                android:textColor="@color/dark"
                android:textSize="16sp"
                app:layout_constraintEnd_toStartOf="@id/ivBannerHeart"
                app:layout_constraintStart_toStartOf="parent"
                app:layout_constraintTop_toBottomOf="@id/ivBannerPlant" />

            <TextView
                android:id="@+id/tvBannerDesc"
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_marginTop="4dp"
                android:layout_marginEnd="12dp"
                android:text="Những món ngon luôn sẵn sàng khi bạn cần cảm hứng."
                android:textColor="@color/text_secondary"
                android:textSize="12sp"
                app:layout_constraintEnd_toStartOf="@id/ivBannerHeart"
                app:layout_constraintStart_toStartOf="parent"
                app:layout_constraintTop_toBottomOf="@id/tvBannerTitle" />
        </androidx.constraintlayout.widget.ConstraintLayout>
    </com.google.android.material.card.MaterialCardView>

    <!-- Danh sách món + các trạng thái loading / rỗng / lỗi (layout_state) -->
    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_marginTop="24dp"
        android:layout_weight="1">

        <androidx.recyclerview.widget.RecyclerView
            android:id="@+id/rvFavorites"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:clipToPadding="false"
            android:paddingBottom="16dp"
            app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager" />

        <include
            layout="@layout/layout_state"
            android:layout_width="match_parent"
            android:layout_height="match_parent" />
    </FrameLayout>
</LinearLayout>
``
## `app\src\main\res\layout\fragment_fridge.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">


    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical"
        android:paddingTop="24dp"
        android:paddingEnd="24dp"
        android:paddingStart="24dp">
        <androidx.constraintlayout.widget.ConstraintLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content">

            <TextView
                android:id="@+id/tvFridgeLabel"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Nguyên liệu"
                android:textColor="@color/text_secondary"
                android:textSize="12sp"
                app:layout_constraintStart_toStartOf="parent"
                app:layout_constraintTop_toTopOf="parent" />

            <TextView
                android:id="@+id/tvFridgeTitle"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="4dp"
                android:text="Tủ lạnh của tôi"
                android:textColor="@color/gray_dark"
                android:textSize="24sp"
                android:textStyle="bold"
                app:layout_constraintStart_toStartOf="parent"
                app:layout_constraintTop_toBottomOf="@id/tvFridgeLabel" />

            <ImageView
                android:layout_width="48dp"
                android:layout_height="48dp"
                android:src="@drawable/ic_pot"
                app:layout_constraintBottom_toBottomOf="@id/tvFridgeTitle"
                app:layout_constraintEnd_toEndOf="parent"
                app:layout_constraintTop_toTopOf="@id/tvFridgeLabel" />
        </androidx.constraintlayout.widget.ConstraintLayout>

        <com.google.android.material.card.MaterialCardView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            app:cardBackgroundColor="@color/fridge_green"
            app:cardCornerRadius="20dp"
            app:cardElevation="0dp">

            <androidx.constraintlayout.widget.ConstraintLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:padding="16dp">

                <com.google.android.material.card.MaterialCardView
                    android:id="@+id/cardFridgeIcon"
                    android:layout_width="48dp"
                    android:layout_height="48dp"
                    app:cardBackgroundColor="#26FFFFFF"
                    app:cardCornerRadius="12dp"
                    app:cardElevation="0dp"
                    app:layout_constraintBottom_toBottomOf="parent"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintTop_toTopOf="parent">

                    <ImageView
                        android:layout_width="24dp"
                        android:layout_height="24dp"
                        android:layout_gravity="center"
                        android:src="@drawable/ic_fridge" />
                </com.google.android.material.card.MaterialCardView>

                <TextView
                    android:id="@+id/tvTotalIngredients"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginStart="12dp"
                    android:text="12 nguyên liệu"
                    android:textColor="@color/white"
                    android:textSize="16sp"
                    android:textStyle="bold"
                    app:layout_constraintBottom_toTopOf="@id/tvUseSoon"
                    app:layout_constraintStart_toEndOf="@id/cardFridgeIcon"
                    app:layout_constraintTop_toTopOf="parent"
                    app:layout_constraintVertical_chainStyle="packed" />

                <TextView
                    android:id="@+id/tvUseSoon"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginStart="12dp"
                    android:layout_marginTop="2dp"
                    android:alpha="0.8"
                    android:text="3 món nên dùng sớm"
                    android:textColor="@color/white"
                    android:textSize="12sp"
                    app:layout_constraintBottom_toBottomOf="parent"
                    app:layout_constraintStart_toEndOf="@id/cardFridgeIcon"
                    app:layout_constraintTop_toBottomOf="@id/tvTotalIngredients" />

                <com.google.android.material.card.MaterialCardView
                    android:layout_width="40dp"
                    android:layout_height="40dp"
                    app:cardBackgroundColor="@android:color/transparent"
                    app:cardCornerRadius="20dp"
                    app:cardElevation="0dp"
                    app:layout_constraintBottom_toBottomOf="parent"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintTop_toTopOf="parent"
                    app:strokeColor="#66FFFFFF"
                    app:strokeWidth="3dp" />
            </androidx.constraintlayout.widget.ConstraintLayout>
        </com.google.android.material.card.MaterialCardView>

        <HorizontalScrollView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:scrollbars="none">

            <com.google.android.material.chip.ChipGroup
                android:id="@+id/chipGroupCategory"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                app:selectionRequired="true"
                app:singleLine="true"
                app:singleSelection="true">

                <com.google.android.material.chip.Chip
                    android:id="@+id/chipAll"
                    style="@style/App.Chip.Category"
                    android:layout_width="70dp"
                    android:layout_height="wrap_content"
                    android:textAlignment="center"
                    android:checked="true"
                    android:text="Tất cả" />

                <com.google.android.material.chip.Chip
                    android:id="@+id/chipVegetable"
                    style="@style/App.Chip.Category"
                    android:layout_width="70dp"
                    android:layout_height="wrap_content"
                    android:textAlignment="center"
                    android:text="Rau củ" />

                <com.google.android.material.chip.Chip
                    android:id="@+id/chipFish"
                    style="@style/App.Chip.Category"
                    android:layout_width="70dp"
                    android:layout_height="wrap_content"
                    android:textAlignment="center"
                    android:text="Cá" />

                <com.google.android.material.chip.Chip
                    android:id="@+id/chipEgg"
                    style="@style/App.Chip.Category"
                    android:layout_width="70dp"
                    android:layout_height="wrap_content"
                    android:textAlignment="center"
                    android:text="Trứng" />

                <com.google.android.material.chip.Chip
                    android:id="@+id/chipMeat"
                    style="@style/App.Chip.Category"
                    android:layout_width="70dp"
                    android:layout_height="wrap_content"
                    android:textAlignment="center"
                    android:text="Thịt" />

                <com.google.android.material.chip.Chip
                    android:id="@+id/chipFruit"
                    style="@style/App.Chip.Category"
                    android:layout_width="70dp"
                    android:layout_height="wrap_content"
                    android:textAlignment="center"
                    android:text="Trái cây" />
            </com.google.android.material.chip.ChipGroup>
        </HorizontalScrollView>

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:text="Thêm gần đây"
            android:textColor="@color/gray_dark"
            android:textSize="18sp"
            android:textStyle="bold" />

        <androidx.recyclerview.widget.RecyclerView
            android:id="@+id/rvIngredients"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="12dp"
            android:nestedScrollingEnabled="false"
            app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager" />
    </LinearLayout>

    <com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
        android:id="@+id/btnAddIngredient"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="bottom|end"
        android:layout_margin="16dp"
        android:text="Thêm nguyên liệu"
        android:textColor="@color/white"
        app:backgroundTint="@color/fridge_green"
        app:icon="@drawable/ic_add"
        app:iconTint="@color/white" />
</FrameLayout>
``
## `app\src\main\res\layout\fragment_home.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.core.widget.NestedScrollView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    xmlns:app="http://schemas.android.com/apk/res-auto">
    <LinearLayout
        android:orientation="vertical"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:layout_margin="24dp">

        <TextView
            android:id="@+id/textGreet"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="24sp"
            android:textStyle="bold"
            android:textColor="@color/green_dark"
            android:text="Chào buổi sáng"
            android:layout_marginBottom="16dp"/>

        <androidx.cardview.widget.CardView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            app:cardElevation="0dp"
            app:cardCornerRadius="28dp"
            app:cardBackgroundColor="@color/white">

            <androidx.constraintlayout.widget.ConstraintLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:paddingHorizontal="19dp"
                android:paddingTop="35dp"
                android:paddingBottom="19dp">

                <TextView
                    android:id="@+id/Homnayangi"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="Hôm nay ăn gì"
                    android:textColor="@color/gray_dark"
                    android:textSize="20sp"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintTop_toTopOf="parent" />

                <TextView
                    android:id="@+id/textView3"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="4dp"
                    android:text="Cho chúng tôi biết tủ lạnh hôm nay có gì"
                    android:textSize="13sp"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintTop_toBottomOf="@id/Homnayangi" />

                <ImageView
                    android:id="@+id/imageView"
                    android:layout_width="48dp"
                    android:layout_height="48dp"
                    app:srcCompat="@drawable/ic_fooddome"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintTop_toTopOf="parent"
                    app:layout_constraintBottom_toBottomOf="@id/textView3"/>

                <com.google.android.material.textfield.TextInputLayout
                    android:id="@+id/textInputLayoutIngredients"
                    style="@style/Widget.MaterialComponents.TextInputLayout.OutlinedBox"
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="16dp"
                    app:hintEnabled="false"
                    app:boxCornerRadiusTopStart="16dp"
                    app:boxCornerRadiusTopEnd="16dp"
                    app:boxCornerRadiusBottomStart="16dp"
                    app:boxCornerRadiusBottomEnd="16dp"
                    app:boxStrokeColor="@color/gray_light"
                    app:startIconDrawable="@drawable/ic_search"
                    app:startIconTint="@color/green_dark"
                    app:endIconMode="custom"
                    app:endIconDrawable="@drawable/ic_add"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintTop_toBottomOf="@id/textView3">

                    <com.google.android.material.textfield.TextInputEditText
                        android:id="@+id/editTextIngredients"
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:hint="Tìm nguyên liệu..."
                        android:inputType="text" />


                </com.google.android.material.textfield.TextInputLayout>

                <com.google.android.material.chip.ChipGroup
                    android:id="@+id/chipGroupIngredients"
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="16dp"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintTop_toBottomOf="@id/textInputLayoutIngredients">

                </com.google.android.material.chip.ChipGroup>

                <TextView
                    android:id="@+id/addIngredientsToFridge"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="16dp"
                    app:icon="@drawable/ic_add"
                    android:text="+ Thêm nguyên liệu vào tủ"
                    android:textColor="@color/green_dark"
                    android:textSize="14sp"
                    android:textStyle="bold"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintTop_toBottomOf="@id/chipGroupIngredients"/>

                <Button
                    android:id="@+id/btnScan"
                    android:layout_width="match_parent"
                    android:layout_height="48dp"
                    android:backgroundTint="@color/green_light"
                    android:text="Quét nguyên liệu"
                    android:textColor="@color/green_dark"
                    android:layout_marginTop="16dp"
                    app:cornerRadius="12dp"
                    app:icon="@drawable/ic_camera"
                    app:iconTint="@color/green_dark"
                    app:strokeColor="@color/green_dark"
                    app:strokeWidth="1dp"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintTop_toBottomOf="@id/addIngredientsToFridge"/>

                <Button
                    android:id="@+id/btnSearch"
                    android:layout_width="match_parent"
                    android:layout_height="48dp"
                    android:backgroundTint="@color/green_light"
                    android:text="Tìm món ăn"
                    android:textColor="@color/green_dark"
                    android:layout_marginTop="16dp"
                    app:cornerRadius="12dp"
                    app:icon="@drawable/ic_search"
                    app:iconTint="@color/green_dark"
                    app:strokeColor="@color/green_dark"
                    app:strokeWidth="1dp"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintTop_toBottomOf="@id/btnScan"/>

            </androidx.constraintlayout.widget.ConstraintLayout>

        </androidx.cardview.widget.CardView>
        
        <Space
            android:layout_width="match_parent"
            android:layout_height="24dp" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="DÀNH RIÊNG CHO BẠN"
            android:textColor="@color/green_dark"
            android:textSize="12sp"
            android:textStyle="bold" />

        <androidx.constraintlayout.widget.ConstraintLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp">

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Gợi ý hôm nay"
                android:textSize="18sp"
                android:textStyle="bold"
                app:layout_constraintStart_toStartOf="parent"
                app:layout_constraintTop_toTopOf="parent" />


        </androidx.constraintlayout.widget.ConstraintLayout>
        <androidx.recyclerview.widget.RecyclerView
            android:id="@+id/rvSuggestions"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager"
            android:orientation="horizontal"
            android:clipToPadding="false" />
    </LinearLayout>

</androidx.core.widget.NestedScrollView>
``
## `app\src\main\res\layout\fragment_placeholder.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center"
        android:text="Đang xây dựng..."
        android:textColor="@color/text_secondary"/>
</FrameLayout>
``
## `app\src\main\res\layout\fragment_recipe_detail.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.core.widget.NestedScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/cream_bg">

    <!-- wrap_content để NestedScrollView cuộn được -->
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content">

        <!-- Ảnh lớn phía trên -->
        <ImageView
            android:id="@+id/ivRecipeImage"
            android:layout_width="0dp"
            android:layout_height="260dp"
            android:contentDescription="@null"
            android:scaleType="centerCrop"
            android:src="@drawable/img_food"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />

        <!-- Phần nội dung: bo góc trên, đè lên cuối ảnh -->
        <LinearLayout
            android:id="@+id/layoutContent"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginTop="232dp"
            android:background="@drawable/bg_detail_sheet"
            android:orientation="vertical"
            android:paddingHorizontal="20dp"
            android:paddingTop="24dp"
            android:paddingBottom="32dp"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent">

            <TextView
                android:id="@+id/tvLabel"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:letterSpacing="0.04"
                android:text="CÔNG THỨC MÓN ĂN"
                android:textColor="@color/green_dark"
                android:textSize="12sp"
                android:textStyle="bold" />

            <TextView
                android:id="@+id/tvRecipeName"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="4dp"
                android:text="Trứng xào cà chua"
                android:textColor="@color/dark"
                android:textSize="26sp" />

            <TextView
                android:id="@+id/tvDescription"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="8dp"
                android:text="Món ăn quen thuộc, đậm đà và nhanh gọn cho một bữa cơm ấm bụng."
                android:textColor="@color/text_secondary"
                android:textSize="13sp" />

            <!-- Hàng 3 ô thông tin -->
            <View
                android:layout_width="match_parent"
                android:layout_height="1dp"
                android:layout_marginTop="20dp"
                android:background="@color/divider_light" />

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:gravity="center_vertical"
                android:orientation="horizontal"
                android:paddingVertical="12dp">

                <!-- Thời gian -->
                <LinearLayout
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:gravity="center"
                    android:orientation="horizontal">

                    <ImageView
                        android:layout_width="28dp"
                        android:layout_height="28dp"
                        android:background="@drawable/bg_circle_green_light"
                        android:contentDescription="@null"
                        android:padding="6dp"
                        android:src="@drawable/ic_clock"
                        app:tint="@color/green_dark" />

                    <LinearLayout
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="8dp"
                        android:orientation="vertical">

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="Thời gian"
                            android:textColor="@color/text_secondary"
                            android:textSize="10sp" />

                        <TextView
                            android:id="@+id/tvInfoTime"
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="15 Phút"
                            android:textColor="@color/dark"
                            android:textSize="12sp"
                            android:textStyle="bold" />
                    </LinearLayout>
                </LinearLayout>

                <View
                    android:layout_width="1dp"
                    android:layout_height="32dp"
                    android:background="@color/divider_light" />

                <!-- Khẩu phần -->
                <LinearLayout
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:gravity="center"
                    android:orientation="horizontal">

                    <ImageView
                        android:layout_width="28dp"
                        android:layout_height="28dp"
                        android:background="@drawable/bg_circle_green_light"
                        android:contentDescription="@null"
                        android:padding="6dp"
                        android:src="@drawable/ic_person"
                        app:tint="@color/green_dark" />

                    <LinearLayout
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="8dp"
                        android:orientation="vertical">

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="Khẩu phần"
                            android:textColor="@color/text_secondary"
                            android:textSize="10sp" />

                        <TextView
                            android:id="@+id/tvInfoServings"
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="2 người"
                            android:textColor="@color/dark"
                            android:textSize="12sp"
                            android:textStyle="bold" />
                    </LinearLayout>
                </LinearLayout>

                <View
                    android:layout_width="1dp"
                    android:layout_height="32dp"
                    android:background="@color/divider_light" />

                <!-- Độ khó -->
                <LinearLayout
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:gravity="center"
                    android:orientation="horizontal">

                    <ImageView
                        android:layout_width="28dp"
                        android:layout_height="28dp"
                        android:background="@drawable/bg_circle_green_light"
                        android:contentDescription="@null"
                        android:padding="6dp"
                        android:src="@drawable/ic_star"
                        app:tint="@color/green_dark" />

                    <LinearLayout
                        android:layout_width="wrap_content"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="8dp"
                        android:orientation="vertical">

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="Độ khó"
                            android:textColor="@color/text_secondary"
                            android:textSize="10sp" />

                        <TextView
                            android:id="@+id/tvInfoDifficulty"
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="Khó"
                            android:textColor="@color/dark"
                            android:textSize="12sp"
                            android:textStyle="bold" />
                    </LinearLayout>
                </LinearLayout>
            </LinearLayout>

            <View
                android:layout_width="match_parent"
                android:layout_height="1dp"
                android:background="@color/divider_light" />

            <!-- Nguyên liệu bạn đang có -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="24dp"
                android:fontFamily="sans-serif-medium"
                android:text="Nguyên liệu bạn đang có"
                android:textColor="@color/dark"
                android:textSize="16sp" />

            <LinearLayout
                android:id="@+id/layoutHaveIngredients"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="8dp"
                android:divider="@drawable/divider_line"
                android:orientation="vertical"
                android:showDividers="middle|end">

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:gravity="center_vertical"
                    android:orientation="horizontal"
                    android:paddingVertical="12dp">

                    <ImageView
                        android:layout_width="22dp"
                        android:layout_height="22dp"
                        android:background="@drawable/bg_square_green_light"
                        android:contentDescription="@null"
                        android:padding="5dp"
                        android:src="@drawable/ic_check"
                        app:tint="@color/green_dark" />

                    <TextView
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="12dp"
                        android:layout_weight="1"
                        android:text="3 quả trứng gà"
                        android:textColor="@color/dark"
                        android:textSize="14sp" />
                </LinearLayout>

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:gravity="center_vertical"
                    android:orientation="horizontal"
                    android:paddingVertical="12dp">

                    <ImageView
                        android:layout_width="22dp"
                        android:layout_height="22dp"
                        android:background="@drawable/bg_square_green_light"
                        android:contentDescription="@null"
                        android:padding="5dp"
                        android:src="@drawable/ic_check"
                        app:tint="@color/green_dark" />

                    <TextView
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="12dp"
                        android:layout_weight="1"
                        android:text="2 quả cà chua"
                        android:textColor="@color/dark"
                        android:textSize="14sp" />
                </LinearLayout>

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:gravity="center_vertical"
                    android:orientation="horizontal"
                    android:paddingVertical="12dp">

                    <ImageView
                        android:layout_width="22dp"
                        android:layout_height="22dp"
                        android:background="@drawable/bg_square_green_light"
                        android:contentDescription="@null"
                        android:padding="5dp"
                        android:src="@drawable/ic_check"
                        app:tint="@color/green_dark" />

                    <TextView
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="12dp"
                        android:layout_weight="1"
                        android:text="1 nhánh hành"
                        android:textColor="@color/dark"
                        android:textSize="14sp" />
                </LinearLayout>
            </LinearLayout>

            <!-- Nguyên liệu còn thiếu -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="24dp"
                android:fontFamily="sans-serif-medium"
                android:text="Nguyên liệu còn thiếu"
                android:textColor="@color/dark"
                android:textSize="16sp" />

            <LinearLayout
                android:id="@+id/layoutMissingIngredients"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="8dp"
                android:divider="@drawable/divider_line"
                android:orientation="vertical"
                android:showDividers="middle|end">

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:gravity="center_vertical"
                    android:orientation="horizontal"
                    android:paddingVertical="12dp">

                    <ImageView
                        android:layout_width="22dp"
                        android:layout_height="22dp"
                        android:background="@drawable/bg_square_orange_light"
                        android:contentDescription="@null"
                        android:padding="5dp"
                        android:src="@drawable/ic_add"
                        app:tint="@color/orange" />

                    <TextView
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="12dp"
                        android:layout_weight="1"
                        android:text="1 thìa nước mắm"
                        android:textColor="@color/dark"
                        android:textSize="14sp" />
                </LinearLayout>
            </LinearLayout>

            <!-- Cách chế biến -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="24dp"
                android:fontFamily="sans-serif-medium"
                android:text="Cách chế biến"
                android:textColor="@color/dark"
                android:textSize="16sp" />

            <LinearLayout
                android:id="@+id/layoutSteps"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="12dp"
                android:orientation="vertical">

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:orientation="horizontal"
                    android:paddingVertical="8dp">

                    <TextView
                        android:layout_width="28dp"
                        android:layout_height="28dp"
                        android:background="@drawable/bg_square_green_dark"
                        android:gravity="center"
                        android:text="1"
                        android:textColor="@color/white"
                        android:textSize="13sp"
                        android:textStyle="bold" />

                    <TextView
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="12dp"
                        android:layout_weight="1"
                        android:lineSpacingExtra="2dp"
                        android:text="Cà chua rửa sạch, cắt múi cau. Hành lá thái lát nhỏ"
                        android:textColor="@color/dark"
                        android:textSize="14sp" />
                </LinearLayout>

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:orientation="horizontal"
                    android:paddingVertical="8dp">

                    <TextView
                        android:layout_width="28dp"
                        android:layout_height="28dp"
                        android:background="@drawable/bg_square_green_dark"
                        android:gravity="center"
                        android:text="2"
                        android:textColor="@color/white"
                        android:textSize="13sp"
                        android:textStyle="bold" />

                    <TextView
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="12dp"
                        android:layout_weight="1"
                        android:lineSpacingExtra="2dp"
                        android:text="Đánh tan trứng với 1 chút gia vị, chiên vừa chín rồi để riêng"
                        android:textColor="@color/dark"
                        android:textSize="14sp" />
                </LinearLayout>

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:orientation="horizontal"
                    android:paddingVertical="8dp">

                    <TextView
                        android:layout_width="28dp"
                        android:layout_height="28dp"
                        android:background="@drawable/bg_square_green_dark"
                        android:gravity="center"
                        android:text="3"
                        android:textColor="@color/white"
                        android:textSize="13sp"
                        android:textStyle="bold" />

                    <TextView
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="12dp"
                        android:layout_weight="1"
                        android:lineSpacingExtra="2dp"
                        android:text="Phi thơm hành, cho cà chua vào xào mềm rồi đổ trứng vào đảo đều"
                        android:textColor="@color/dark"
                        android:textSize="14sp" />
                </LinearLayout>

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:orientation="horizontal"
                    android:paddingVertical="8dp">

                    <TextView
                        android:layout_width="28dp"
                        android:layout_height="28dp"
                        android:background="@drawable/bg_square_green_dark"
                        android:gravity="center"
                        android:text="4"
                        android:textColor="@color/white"
                        android:textSize="13sp"
                        android:textStyle="bold" />

                    <TextView
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_marginStart="12dp"
                        android:layout_weight="1"
                        android:lineSpacingExtra="2dp"
                        android:text="Nêm nếm lại cho vừa ăn, tắt bếp và bày ra đĩa dùng nóng"
                        android:textColor="@color/dark"
                        android:textSize="14sp" />
                </LinearLayout>
            </LinearLayout>
        </LinearLayout>

        <com.google.android.material.card.MaterialCardView
            android:id="@+id/cardBack"
            android:layout_width="36dp"
            android:layout_height="36dp"
            android:layout_marginStart="16dp"
            android:layout_marginTop="16dp"
            app:cardBackgroundColor="@color/white"
            app:cardCornerRadius="18dp"
            app:cardElevation="0dp"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent">

            <ImageButton
                android:id="@+id/btnBack"
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:background="@color/white"
                android:contentDescription="@string/back"
                android:padding="8dp"
                android:src="@drawable/ic_back"
                app:tint="@color/dark" />
        </com.google.android.material.card.MaterialCardView>

        <com.google.android.material.card.MaterialCardView
            android:id="@+id/cardFavorite"
            android:layout_width="36dp"
            android:layout_height="36dp"
            android:layout_marginTop="16dp"
            android:layout_marginEnd="16dp"
            app:cardBackgroundColor="@color/white"
            app:cardCornerRadius="18dp"
            app:cardElevation="0dp"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="parent">

            <ImageView
                android:id="@+id/ivFavorite"
                android:layout_width="18dp"
                android:layout_height="18dp"
                android:layout_gravity="center"
                android:contentDescription="@null"
                android:src="@drawable/ic_heart_red" />
        </com.google.android.material.card.MaterialCardView>
    </androidx.constraintlayout.widget.ConstraintLayout>
</androidx.core.widget.NestedScrollView>
``
## `app\src\main\res\layout\fragment_recipe_list.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:paddingHorizontal="20dp"
    android:paddingTop="16dp">

    <!-- Thanh trên: nút back tròn bên trái, tiêu đề căn giữa -->
    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginBottom="16dp">

        <ImageButton
            android:id="@+id/btnBack"
            android:layout_width="32dp"
            android:layout_height="32dp"
            android:background="@drawable/bg_circle_white"
            android:contentDescription="@string/back"
            android:padding="6dp"
            android:scaleType="fitCenter"
            android:src="@drawable/ic_back"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent"
            app:tint="@color/dark" />

        <TextView
            android:id="@+id/tvTitle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:fontFamily="sans-serif-medium"
            android:text="Gợi ý tìm món ăn"
            android:textColor="@color/dark"
            android:textSize="18sp"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
    </androidx.constraintlayout.widget.ConstraintLayout>

    <!-- Banner xanh nhạt -->
    <com.google.android.material.card.MaterialCardView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:cardBackgroundColor="@color/banner_green"
        app:cardCornerRadius="14dp"
        app:cardElevation="0dp">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:gravity="center_vertical"
            android:orientation="horizontal"
            android:paddingHorizontal="12dp"
            android:paddingVertical="16dp">

            <com.google.android.material.card.MaterialCardView
                android:layout_width="34dp"
                android:layout_height="34dp"
                app:cardBackgroundColor="@color/green_dark"
                app:cardCornerRadius="8dp"
                app:cardElevation="0dp">

                <ImageView
                    android:layout_width="20dp"
                    android:layout_height="20dp"
                    android:layout_gravity="center"
                    android:contentDescription="@null"
                    android:src="@drawable/ic_search"
                    app:tint="@color/white" />
            </com.google.android.material.card.MaterialCardView>

            <LinearLayout
                android:layout_width="0dp"
                android:layout_height="wrap_content"
                android:layout_marginStart="12dp"
                android:layout_weight="1"
                android:orientation="vertical">

                <TextView
                    android:id="@+id/tvResultCount"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:fontFamily="sans-serif-medium"
                    android:text="Tìm thấy 18 món phù hợp"
                    android:textColor="@color/dark"
                    android:textSize="16sp" />

                <TextView
                    android:id="@+id/tvIngredientsSummary"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="2dp"
                    android:text="Với trứng, cà chua, thịt cá,..."
                    android:textColor="@color/text_secondary"
                    android:textSize="13sp" />
            </LinearLayout>
        </LinearLayout>
    </com.google.android.material.card.MaterialCardView>

    <!-- Hai nút lọc: viền tròn, rộng bằng nhau -->
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="20dp"
        android:orientation="horizontal">

        <com.google.android.material.button.MaterialButton
            android:id="@+id/chipFewIngredients"
            style="?attr/materialButtonOutlinedStyle"
            android:layout_width="132dp"
            android:layout_height="34dp"
            android:checkable="true"
            android:insetTop="0dp"
            android:insetBottom="0dp"
            android:maxLines="1"
            android:padding="0dp"
            android:text="Ít nguyên liệu nhất"
            android:textAllCaps="false"
            android:textColor="@color/chip_filter_text"
            android:textSize="12sp"
            app:backgroundTint="@color/chip_filter_bg"
            app:cornerRadius="17dp"
            app:strokeColor="@color/chip_filter_stroke"
            app:strokeWidth="1.5dp" />

        <com.google.android.material.button.MaterialButton
            android:id="@+id/chipQuick"
            style="?attr/materialButtonOutlinedStyle"
            android:layout_width="132dp"
            android:layout_height="34dp"
            android:layout_marginStart="13dp"
            android:checkable="true"
            android:insetTop="0dp"
            android:insetBottom="0dp"
            android:maxLines="1"
            android:padding="0dp"
            android:text="Nấu nhanh"
            android:textAllCaps="false"
            android:textColor="@color/chip_filter_text"
            android:textSize="12sp"
            app:backgroundTint="@color/chip_filter_bg"
            app:cornerRadius="17dp"
            app:strokeColor="@color/chip_filter_stroke"
            app:strokeWidth="1.5dp" />
    </LinearLayout>

    <!-- Danh sách món + các trạng thái loading / rỗng / lỗi (layout_state) -->
    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_marginTop="36dp"
        android:layout_weight="1">

        <androidx.recyclerview.widget.RecyclerView
            android:id="@+id/rvRecipes"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:clipToPadding="false"
            android:paddingBottom="16dp" />

        <include
            layout="@layout/layout_state"
            android:layout_width="match_parent"
            android:layout_height="match_parent" />
    </FrameLayout>

</LinearLayout>
``
## `app\src\main\res\layout\item_ingredient.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_marginBottom="12dp"
    app:cardCornerRadius="16dp"
    app:cardElevation="0dp"
    app:cardBackgroundColor="@android:color/white">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:id="@+id/ingredient"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:paddingHorizontal="12dp"
        android:paddingVertical="10dp">

        <com.google.android.material.card.MaterialCardView
            android:id="@+id/ingredientIconContainer"
            android:layout_width="48dp"
            android:layout_height="48dp"
            app:cardCornerRadius="14dp"
            app:cardBackgroundColor="@color/green_light"
            app:cardElevation="0dp"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent"
            app:layout_constraintBottom_toBottomOf="parent">

            <ImageView
                android:id="@+id/ivIngredientIcon"
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:layout_gravity="center"
                android:padding="5dp"
                android:src="@drawable/img_tomato"
                android:scaleType="centerCrop"
                android:contentDescription="@string/ingredient_icon" />
        </com.google.android.material.card.MaterialCardView>

        <TextView
            android:id="@+id/tvIngredientName"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginStart="12dp"
            android:text="Trứng gà"
            android:textSize="16sp"
            android:textStyle="bold"
            android:textColor="@color/gray_dark"
            app:layout_constraintStart_toEndOf="@id/ingredientIconContainer"
            app:layout_constraintEnd_toStartOf="@id/ivArrow"
            app:layout_constraintTop_toTopOf="@id/ingredientIconContainer" />

        <LinearLayout
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:orientation="horizontal"
            app:layout_constraintBottom_toBottomOf="@id/ingredientIconContainer"
            app:layout_constraintStart_toEndOf="@+id/ingredientIconContainer"
            app:layout_constraintTop_toBottomOf="@+id/tvIngredientName">
            <TextView
                android:id="@+id/tvIngredientMeta"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginStart="12dp"
                android:layout_marginTop="2dp"
                android:text="3 quả · Còn 5 ngày"
                android:textSize="12sp"
                android:textColor="@color/text_secondary"/>

            <TextView
                android:id="@+id/tvUseSoon"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginStart="12dp"
                android:layout_marginTop="5dp"
                android:paddingHorizontal="8dp"
                android:paddingVertical="3dp"
                android:text="Nên dùng sớm"
                android:textSize="10sp"
                android:textColor="@color/orange"
                android:background="@drawable/bg_orange_tag"
                android:visibility="visible" />
        </LinearLayout>

        <ImageView
            android:id="@+id/ivArrow"
            android:layout_width="20dp"
            android:layout_height="20dp"
            android:src="@drawable/ic_arrow_right"
            app:tint="@color/gray_dark"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="parent"
            app:layout_constraintBottom_toBottomOf="parent" />

    </androidx.constraintlayout.widget.ConstraintLayout>
</com.google.android.material.card.MaterialCardView>
``
## `app\src\main\res\layout\item_recipe.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="250dp"
    android:layout_height="wrap_content"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_marginEnd="16dp"
    app:cardCornerRadius="16dp">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content">

        <ImageView
            android:id="@+id/imageRecipe"
            android:layout_width="250dp"
            android:layout_height="130dp"
            android:src="@drawable/img_food"
            android:scaleType="centerCrop"
            app:layout_constraintTop_toTopOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintEnd_toEndOf="parent"/>

        <TextView
            android:id="@+id/tvRecipeName"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:text="Trứng xào cà chua"
            android:textSize="16sp"
            android:textStyle="bold"
            android:textColor="@color/gray_dark"
            android:layout_marginStart="12dp"
            app:layout_constraintTop_toBottomOf="@id/imageRecipe"
            android:layout_marginTop="12dp"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintEnd_toEndOf="parent"/>


        <TextView
            android:id="@+id/tvTime"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="13 phút"
            android:textSize="12sp"
            android:textColor="#888888"
            android:layout_marginTop="4dp"
            android:layout_marginStart="16dp"
            android:drawableStart="@drawable/ic_clock"
            android:drawableTint="@color/gray_dark"
            android:drawablePadding="4dp"
            app:layout_constraintTop_toBottomOf="@id/tvRecipeName"
            app:layout_constraintStart_toStartOf="parent"/>

        <View
            android:id="@+id/divider"
            android:layout_width="0dp"
            android:layout_height="1dp"
            android:background="@color/dark"
            android:layout_marginTop="8dp"
            android:layout_marginHorizontal="12dp"
            app:layout_constraintTop_toBottomOf="@id/tvTime"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintEnd_toEndOf="parent" />

        <TextView
            android:id="@+id/tvIngredientStatusEnough"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Có 3 nguyên liệu"
            android:textSize="11sp"
            android:textColor="@color/green_dark"
            android:textStyle="bold"
            android:drawableStart="@drawable/ic_check"
            android:drawableTint="@color/green_dark"
            android:drawablePadding="4dp"
            android:layout_marginTop="8dp"
            android:layout_marginBottom="12dp"
            android:layout_marginHorizontal="12dp"
            app:layout_constraintTop_toBottomOf="@id/divider"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintStart_toStartOf="parent"/>

        <TextView
            android:id="@+id/tvIngredientStatusMiss"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginHorizontal="12dp"
            android:layout_marginStart="12dp"
            android:layout_marginTop="8dp"
            android:layout_marginBottom="12dp"
            android:drawableStart="@drawable/ic_add"
            android:drawablePadding="4dp"
            android:drawableTint="@color/orange"
            android:text="Có 3 nguyên liệu"
            android:textColor="@color/orange"
            android:textSize="11sp"
            android:textStyle="bold"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintStart_toEndOf="@id/tvIngredientStatusEnough"
            app:layout_constraintTop_toBottomOf="@id/divider"/>

    </androidx.constraintlayout.widget.ConstraintLayout>
</com.google.android.material.card.MaterialCardView>
``
## `app\src\main\res\layout\item_recipe_result.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_marginBottom="16dp"
    app:cardBackgroundColor="@color/white"
    app:cardCornerRadius="16dp"
    app:cardElevation="2dp">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:minHeight="120dp">

        <ImageView
            android:id="@+id/imageRecipe"
            android:layout_width="132dp"
            android:layout_height="120dp"
            android:contentDescription="@null"
            android:scaleType="centerCrop"
            android:src="@drawable/img_food"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />

        <!-- Nút tim đỏ nổi góc trên phải của ảnh, mặc định ẩn -->
        <com.google.android.material.card.MaterialCardView
            android:id="@+id/cardFavorite"
            android:layout_width="32dp"
            android:layout_height="32dp"
            android:layout_marginTop="12dp"
            android:layout_marginEnd="6dp"
            android:visibility="gone"
            tools:visibility="visible"
            app:cardBackgroundColor="@color/white"
            app:cardCornerRadius="16dp"
            app:cardElevation="0dp"
            app:layout_constraintEnd_toEndOf="@id/imageRecipe"
            app:layout_constraintTop_toTopOf="@id/imageRecipe">

            <ImageView
                android:id="@+id/ivFavorite"
                android:layout_width="17dp"
                android:layout_height="17dp"
                android:layout_gravity="center"
                android:contentDescription="@null"
                android:src="@drawable/ic_heart_red" />
        </com.google.android.material.card.MaterialCardView>

        <TextView
            android:id="@+id/tvRecipeName"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginStart="16dp"
            android:layout_marginTop="12dp"
            android:layout_marginEnd="12dp"
            android:ellipsize="end"
            android:maxLines="2"
            android:text="Trứng xào cà chua"
            android:textColor="@color/gray_dark"
            android:textSize="16sp"
            android:textStyle="bold"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toEndOf="@id/imageRecipe"
            app:layout_constraintTop_toTopOf="parent" />

        <TextView
            android:id="@+id/tvTime"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="4dp"
            android:drawableStart="@drawable/ic_clock"
            android:drawablePadding="4dp"
            android:drawableTint="@color/gray_dark"
            android:text="13 phút"
            android:textColor="#888888"
            android:textSize="12sp"
            app:layout_constraintStart_toStartOf="@id/tvRecipeName"
            app:layout_constraintTop_toBottomOf="@id/tvRecipeName" />

        <!-- Đường kẻ mảnh, màu nhạt theo thẻ Trello -->
        <View
            android:id="@+id/divider"
            android:layout_width="0dp"
            android:layout_height="1dp"
            android:layout_marginTop="5dp"
            android:layout_marginEnd="20dp"
            android:background="@color/divider_light"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="@id/tvRecipeName"
            app:layout_constraintTop_toBottomOf="@id/tvTime" />

        <TextView
            android:id="@+id/tvIngredientStatusEnough"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="6dp"
            android:drawableStart="@drawable/ic_check"
            android:drawablePadding="6dp"
            android:drawableTint="@color/green_dark"
            android:text="Có 3 nguyên liệu"
            android:textColor="@color/green_dark"
            android:textSize="12sp"
            android:textStyle="bold"
            app:layout_constraintStart_toStartOf="@id/tvRecipeName"
            app:layout_constraintTop_toBottomOf="@id/divider" />

        <TextView
            android:id="@+id/tvIngredientStatusMiss"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="4dp"
            android:layout_marginBottom="12dp"
            android:drawableStart="@drawable/ic_add"
            android:drawablePadding="6dp"
            android:drawableTint="@color/orange"
            android:text="Thiếu 1"
            android:textColor="@color/orange"
            android:textSize="12sp"
            android:textStyle="bold"
            app:layout_constraintStart_toStartOf="@id/tvRecipeName"
            app:layout_constraintTop_toBottomOf="@id/tvIngredientStatusEnough" />

    </androidx.constraintlayout.widget.ConstraintLayout>
</com.google.android.material.card.MaterialCardView>
``
## `app\src\main\res\layout\layout_state.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<!--
    Lớp phủ trạng thái dùng chung: loading / rỗng / lỗi mạng.
    Cả 3 khối đều ẩn mặc định, bật bằng show() / gone() (xem StateViews.kt).
    Đặt bên trong FrameLayout, phía trên RecyclerView.
-->
<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/stateRoot"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <!-- 1. LOADING -->
    <LinearLayout
        android:id="@+id/layoutLoading"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:gravity="center"
        android:orientation="vertical"
        android:visibility="gone">

        <com.google.android.material.progressindicator.CircularProgressIndicator
            android:id="@+id/progressBar"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:indeterminate="true"
            app:indicatorColor="@color/green_dark"
            app:indicatorSize="48dp"
            app:trackColor="@color/green_light"
            app:trackThickness="5dp" />

        <TextView
            android:id="@+id/tvLoading"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="20dp"
            android:text="Đang tìm món ngon cho bạn..."
            android:textColor="@color/text_secondary"
            android:textSize="14sp" />
    </LinearLayout>

    <!-- 2. KHÔNG CÓ KẾT QUẢ -->
    <LinearLayout
        android:id="@+id/layoutEmpty"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:gravity="center"
        android:orientation="vertical"
        android:paddingHorizontal="32dp"
        android:visibility="gone">

        <com.google.android.material.card.MaterialCardView
            android:layout_width="104dp"
            android:layout_height="104dp"
            app:cardBackgroundColor="@color/green_light"
            app:cardCornerRadius="52dp"
            app:cardElevation="0dp">

            <ImageView
                android:id="@+id/ivEmpty"
                android:layout_width="52dp"
                android:layout_height="52dp"
                android:layout_gravity="center"
                android:contentDescription="@null"
                android:src="@drawable/ic_state_empty"
                app:tint="@color/green_dark" />
        </com.google.android.material.card.MaterialCardView>

        <TextView
            android:id="@+id/tvEmptyTitle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:gravity="center"
            android:text="Chưa tìm thấy món phù hợp"
            android:textColor="@color/gray_dark"
            android:textSize="18sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvEmptyMessage"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:gravity="center"
            android:text="Thử thêm nguyên liệu hoặc bỏ bớt bộ lọc nhé"
            android:textColor="@color/text_secondary"
            android:textSize="14sp" />
    </LinearLayout>

    <!-- 3. LỖI MẠNG -->
    <LinearLayout
        android:id="@+id/layoutError"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:gravity="center"
        android:orientation="vertical"
        android:paddingHorizontal="32dp"
        android:visibility="gone">

        <com.google.android.material.card.MaterialCardView
            android:layout_width="104dp"
            android:layout_height="104dp"
            app:cardBackgroundColor="#FFF1E3"
            app:cardCornerRadius="52dp"
            app:cardElevation="0dp">

            <ImageView
                android:id="@+id/ivError"
                android:layout_width="52dp"
                android:layout_height="52dp"
                android:layout_gravity="center"
                android:contentDescription="@null"
                android:src="@drawable/ic_state_error"
                app:tint="@color/orange" />
        </com.google.android.material.card.MaterialCardView>

        <TextView
            android:id="@+id/tvErrorTitle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="24dp"
            android:gravity="center"
            android:text="Không có kết nối mạng"
            android:textColor="@color/gray_dark"
            android:textSize="18sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/tvErrorMessage"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:gravity="center"
            android:text="Kiểm tra lại Wi-Fi hoặc dữ liệu di động rồi thử lại nhé"
            android:textColor="@color/text_secondary"
            android:textSize="14sp" />

        <com.google.android.material.button.MaterialButton
            android:id="@+id/btnRetry"
            android:layout_width="wrap_content"
            android:layout_height="48dp"
            android:layout_marginTop="24dp"
            android:paddingHorizontal="28dp"
            android:text="Thử lại"
            android:textAllCaps="false"
            android:textColor="@color/white"
            android:textStyle="bold"
            app:backgroundTint="@color/green_dark"
            app:cornerRadius="14dp"
            app:icon="@drawable/ic_refresh"
            app:iconGravity="textStart"
            app:iconPadding="8dp"
            app:iconTint="@color/white" />
    </LinearLayout>
</FrameLayout>
``
## `app\src\main\res\menu\bottom_nav_menu.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:id="@+id/nav_home" android:icon="@drawable/ic_home" android:title="Trang chủ"/>
    <item android:id="@+id/nav_fridge" android:icon="@drawable/ic_fridge" android:title="Tủ lạnh"/>
    <item android:id="@+id/nav_favorite" android:icon="@drawable/ic_favorite" android:title="Yêu thích"/>
</menu>
``
## `app\src\main\res\mipmap-anydpi-v26\ic_launcher.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
    <monochrome android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
``
## `app\src\main\res\mipmap-anydpi-v26\ic_launcher_round.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
    <monochrome android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
``
## `app\src\main\res\values\chip_styles.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <style name="App.Chip.Category" parent="Widget.MaterialComponents.Chip.Choice">
        <item name="chipBackgroundColor">@color/chip_bg_color</item>
        <item name="android:textColor">@color/chip_text_color</item>
        <item name="android:textSize">13sp</item>
        <item name="chipStrokeColor">@color/fridge_green</item>
        <item name="chipStrokeWidth">1dp</item>
        <item name="chipMinHeight">36dp</item>
        <item name="checkedIconVisible">false</item>
    </style>
</resources>
``
## `app\src\main\res\values\colors.xml`

``xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
    <color name="gray_dark">#555555</color>
    <color name="green_dark">#52794A</color>
    <color name="green_mid">#CFE0C8</color>
    <color name="green_light">#EAF2E8</color>
    <color name="cream_bg">#F3F7F0</color>
    <color name="orange">#F89F3A</color>
    <color name="text_primary">#4A4A4A</color>
    <color name="text_secondary">#6B6B6B</color>
    <color name="nav_inactive">#A9C4A0</color>
    <color name="stroke_light">#DCE6D8</color>
    <color name="gray_light">#CBE3D1</color>
    <color name="dark">#000000</color>
    <color name="fridge_green">#4A6B3F</color>
    <color name="fridge_stroke">#CFE3C8</color>
    <color name="divider_light">#E6E6E6</color>
    <color name="banner_green">#EAF1E6</color>
    <color name="red">#E53935</color>
</resources>
``
## `app\src\main\res\values\strings.xml`

``xml
<resources>
    <string name="app_name">CuuHoTuLanh</string>
    <string name="back">Quay lại</string>
    <string name="ingredient_icon">Biểu tượng nguyên liệu</string>



</resources>
``
## `app\src\main\res\values\themes.xml`

``xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <!-- Base application theme. -->
    <style name="Base.Theme.CuuHoTuLanh" parent="Theme.Material3.Light.NoActionBar">
        <item name="colorPrimary">@color/green_dark</item>
        <item name="android:windowBackground">@color/cream_bg</item>
    </style>

    <style name="Theme.CuuHoTuLanh" parent="Base.Theme.CuuHoTuLanh" />

    <style name="App.ActiveIndicator" parent="Widget.Material3.BottomNavigationView.ActiveIndicator">
        <item name="android:color">@color/green_light</item>
    </style>
</resources>
``
## `app\src\main\res\values-night\themes.xml`

``xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <!-- Base application theme. -->
    <style name="Base.Theme.CuuHoTuLanh" parent="Theme.Material3.Light.NoActionBar">
        <item name="colorPrimary">@color/green_dark</item>
        <item name="android:windowBackground">@color/cream_bg</item>
    </style>
</resources>
``
## `app\src\main\res\xml\backup_rules.xml`

``xml
<?xml version="1.0" encoding="utf-8"?><!--
   Sample backup rules file; uncomment and customize as necessary.
   See https://developer.android.com/guide/topics/data/autobackup
   for details.
   Note: This file is ignored for devices older than API 31
   See https://developer.android.com/about/versions/12/backup-restore
-->
<full-backup-content>
    <!--
   <include domain="sharedpref" path="."/>
   <exclude domain="sharedpref" path="device.xml"/>
-->
</full-backup-content>
``
## `app\src\main\res\xml\data_extraction_rules.xml`

``xml
<?xml version="1.0" encoding="utf-8"?><!--
   Sample data extraction rules file; uncomment and customize as necessary.
   See https://developer.android.com/about/versions/12/backup-restore#xml-changes
   for details.
-->
<data-extraction-rules>
    <cloud-backup>
        <!-- TODO: Use <include> and <exclude> to control what is backed up.
        <include .../>
        <exclude .../>
        -->
    </cloud-backup>
    <!--
    <device-transfer>
        <include .../>
        <exclude .../>
    </device-transfer>
    -->
</data-extraction-rules>
``
## `app\build.gradle.kts`

``kotlin
plugins {
    alias(libs.plugins.android.application)

    id("com.google.devtools.ksp")
}

android {
    namespace = "com.ute.cuuhotulanh"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.ute.cuuhotulanh"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    val roomVersion = "2.8.5"
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.cardview)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.legacy.support.v4)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation("androidx.room:room-testing:$roomVersion")
    androidTestImplementation("androidx.test:core:1.7.0")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("com.google.mlkit:translate:17.0.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.8.1")
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")
}
``
## `build.gradle.kts`

``kotlin
// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false

    id("com.google.devtools.ksp") version "2.3.4" apply false

}
``
## `gradle\libs.versions.toml`

``toml
[versions]
agp = "9.4.1"
coreKtx = "1.19.1"
junit = "4.13.2"
junitVersion = "1.3.0"
espressoCore = "3.7.0"
appcompat = "1.8.0"
material = "1.14.0"
activityKtx = "1.13.0"
constraintlayout = "2.2.2"
cardview = "1.0.0"
legacySupportV4 = "1.0.0"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
junit = { group = "junit", name = "junit", version.ref = "junit" }
androidx-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
androidx-espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
androidx-appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
androidx-activity-ktx = { group = "androidx.activity", name = "activity-ktx", version.ref = "activityKtx" }
androidx-constraintlayout = { group = "androidx.constraintlayout", name = "constraintlayout", version.ref = "constraintlayout" }
androidx-cardview = { group = "androidx.cardview", name = "cardview", version.ref = "cardview" }
androidx-legacy-support-v4 = { group = "androidx.legacy", name = "legacy-support-v4", version.ref = "legacySupportV4" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
``
