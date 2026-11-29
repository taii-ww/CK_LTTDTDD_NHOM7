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