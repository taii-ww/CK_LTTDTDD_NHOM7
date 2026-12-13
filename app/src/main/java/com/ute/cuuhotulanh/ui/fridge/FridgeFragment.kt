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
import com.ute.cuuhotulanh.util.SimpleDate
import com.ute.cuuhotulanh.util.StateLayout
import com.ute.cuuhotulanh.util.UiState
import com.ute.cuuhotulanh.util.Validators
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.concurrent.TimeUnit
import kotlin.math.roundToLong

class FridgeFragment : Fragment(R.layout.fragment_fridge) {

    private var _binding: FragmentFridgeBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: IngredientAdapter
    private var stateLayout: StateLayout? = null

    private var selectedCategory: String? = null
    private var latestEntities: List<IngredientEntity> = emptyList()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentFridgeBinding.bind(view)

        adapter = IngredientAdapter { selectedIngredient ->
            navigateToIngredientDetail(selectedIngredient.id)
        }
        binding.rvIngredients.layoutManager = LinearLayoutManager(requireContext())
        binding.rvIngredients.adapter = adapter
        stateLayout = StateLayout(view, binding.rvIngredients)

        setupCategoryChips()

        val viewModel = ViewModelProvider(requireActivity())[FridgeViewModel::class.java]

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allIngredients.collect { entities ->
                    latestEntities = entities
                    renderFridge(entities)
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

    override fun onViewStateRestored(savedInstanceState: Bundle?) {
        super.onViewStateRestored(savedInstanceState)
        val categories = mapOf(
            R.id.chipVegetable to "Rau củ", R.id.chipMeat to "Thịt",
            R.id.chipWater to "Nước", R.id.chipEgg to "Trứng",
            R.id.chipFruit to "Trái cây", R.id.chipFish to "Cá",
            R.id.chipDry to "Đồ khô", R.id.chipOther to "Khác"
        )
        selectedCategory = categories[binding.chipGroupCategory.checkedChipId]
        renderFridge(latestEntities)
    }

    private fun setupCategoryChips() {
        val chipToCategory = mapOf(
            R.id.chipAll to null,
            R.id.chipVegetable to "Rau củ",
            R.id.chipMeat to "Thịt",
            R.id.chipWater to "Nước",
            R.id.chipEgg to "Trứng",
            R.id.chipFruit to "Trái cây",
            R.id.chipFish to "Cá",
            R.id.chipDry to "Đồ khô",
            R.id.chipOther to "Khác"
        )

        binding.chipGroupCategory.setOnCheckedStateChangeListener { _, checkedIds ->
            val checkedId = checkedIds.firstOrNull() ?: R.id.chipAll
            selectedCategory = chipToCategory[checkedId]
            renderFridge(latestEntities)
        }
    }

    private fun renderFridge(entities: List<IngredientEntity>) {
        if (_binding == null) return

        val today = SimpleDate.today()
        val totalCount = entities.size
        val useSoonCount = entities.count { isExpiringSoon(it.expiryDate, today) }

        binding.tvTotalIngredients.text = getString(R.string.fridge_total, totalCount)
        binding.tvUseSoon.text = getString(R.string.fridge_use_soon, useSoonCount)

        val filtered = if (selectedCategory == null) {
            entities
        } else {
            entities.filter { it.category.equals(selectedCategory, ignoreCase = true) }
        }

        val sorted = sortIngredients(filtered)
        val uiList = sorted.map { it.toUiModel(today) }
        adapter.updateData(uiList)

        when {
            entities.isEmpty() -> {
                stateLayout?.setEmptyText(
                    getString(R.string.fridge_empty_title),
                    getString(R.string.fridge_empty_message)
                )
                stateLayout?.render(UiState.EMPTY)
            }
            uiList.isEmpty() -> {
                stateLayout?.setEmptyText(
                    getString(R.string.fridge_category_empty_title),
                    getString(R.string.fridge_category_empty_message)
                )
                stateLayout?.render(UiState.EMPTY)
            }
            else -> {
                stateLayout?.render(UiState.CONTENT)
            }
        }
    }

    override fun onDestroyView() {
        binding.chipGroupCategory.setOnCheckedStateChangeListener(null)
        binding.rvIngredients.adapter = null
        stateLayout = null
        _binding = null
        super.onDestroyView()
    }

    private fun navigateToIngredientDetail(id: Long) {
        val fragment = AddIngredientFragment()

        val bundle = Bundle()
        bundle.putLong("ingredient_id", id)
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun IngredientEntity.toUiModel(today: SimpleDate): Ingredient {
        val (expiryText, useSoon) = formatExpiry(expiryDate, today)
        return Ingredient(
            id = id,
            name = NameVi,
            quantity = quantity.toInt(),
            unit = unit,
            expiry = expiryText,
            shouldUseSoon = useSoon,
            imageRes = getCategoryIcon(category),
            formattedQuantity = formatQuantity(quantity)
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

    companion object {
        internal fun sortIngredients(entities: List<IngredientEntity>): List<IngredientEntity> {
            return entities.sortedWith(
                compareBy<IngredientEntity>(
                    { it.expiryDate?.let { d -> Validators.parseFlexibleDate(d) } == null },
                    { it.expiryDate?.let { d -> Validators.parseFlexibleDate(d) } }
                ).thenByDescending { it.updatedAt }
            )
        }

        internal fun daysUntilExpiry(
            expiryDate: String?,
            today: SimpleDate = SimpleDate.today()
        ): Long? {
            val raw = expiryDate?.trim().orEmpty()
            if (raw.isEmpty()) return null
            val parsed = Validators.parseFlexibleDate(raw) ?: return null

            val expMillis = Calendar.getInstance().apply {
                set(parsed.year, parsed.month - 1, parsed.day, 0, 0, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

            val todayMillis = Calendar.getInstance().apply {
                set(today.year, today.month - 1, today.day, 0, 0, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

            return ((expMillis - todayMillis).toDouble() / TimeUnit.DAYS.toMillis(1)).roundToLong()
        }

        internal fun isExpiringSoon(
            expiryDate: String?,
            today: SimpleDate = SimpleDate.today()
        ): Boolean {
            val diffDays = daysUntilExpiry(expiryDate, today) ?: return false
            return diffDays <= 3L
        }

        internal fun formatExpiry(
            expiryDate: String?,
            today: SimpleDate = SimpleDate.today()
        ): Pair<String, Boolean> {
            val raw = expiryDate?.trim().orEmpty()
            if (raw.isEmpty()) return "Chưa rõ HSD" to false
            val diffDays = daysUntilExpiry(raw, today) ?: return raw to false
            return when {
                diffDays < 0L -> "Đã hết hạn" to true
                diffDays == 0L -> "Hết hạn hôm nay" to true
                diffDays <= 3L -> "Còn $diffDays ngày" to true
                else -> "Còn $diffDays ngày" to false
            }
        }

        internal fun formatQuantity(value: Double): String {
            return if (value % 1.0 == 0.0) {
                value.toLong().toString()
            } else {
                value.toBigDecimal().stripTrailingZeros().toPlainString()
            }
        }
    }
}