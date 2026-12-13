package com.ute.cuuhotulanh.ui.fridge

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.data.local.IngredientDao
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.databinding.FragmentAddIngredientBinding
import com.ute.cuuhotulanh.util.IngredientParser
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider
import com.ute.cuuhotulanh.util.IngredientUnit
import com.ute.cuuhotulanh.util.ValidationMode
import com.ute.cuuhotulanh.util.Validators
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Calendar
import java.util.Locale

class AddIngredientFragment : Fragment(R.layout.fragment_add_ingredient) {

    private var _binding: FragmentAddIngredientBinding? = null
    private val binding get() = _binding!!

    private var selectedCategory: String = "Rau củ"
    private var editingIngredientId: Long = -1L
    private var existingIngredient: IngredientEntity? = null
    private var isLoadingExisting: Boolean = false
    private var isDeleting: Boolean = false
    private var deleteConfirmDialog: AlertDialog? = null
    private var datePickerDialog: DatePickerDialog? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentAddIngredientBinding.bind(view)
        selectedCategory = savedInstanceState?.getString("selected_category") ?: selectedCategory
        isDeleting = false

        val viewModel = ViewModelProvider(requireActivity())[FridgeViewModel::class.java]
        editingIngredientId = arguments?.getLong("ingredient_id", -1L) ?: -1L
        val isEditMode = editingIngredientId != -1L

        binding.btnBack.setOnClickListener { parentFragmentManager.popBackStack() }

        val units = IngredientUnit.displayNames()
        val adapter =
            ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, units)
        binding.autoUnit.setAdapter(adapter)
        binding.autoUnit.setText(IngredientUnit.QUA.displayName, false)

        setupQuickInput()
        setupErrorClearListeners()
        setupDatePicker(isEditMode)

        val categoryButtons = listOf(
            binding.btnCategoryVegetable to "Rau củ",
            binding.btnCategoryMeat to "Thịt",
            binding.btnCategoryWater to "Nước",
            binding.btnCategoryEgg to "Trứng",
            binding.btnCategoryFruit to "Trái cây",
            binding.btnCategoryFish to "Cá",
            binding.btnCategoryDry to "Đồ khô",
            binding.btnCategoryOther to "Khác"
        )

        categoryButtons.forEach { (button, categoryName) ->
            button.setOnClickListener {
                selectedCategory = categoryName
                updateCategorySelection(categoryButtons)
            }
        }
        updateCategorySelection(categoryButtons)

        if (isEditMode) {
            binding.tvTitle.text = getString(R.string.fridge_edit_title)
            binding.btnSaveIngredient.text = getString(R.string.fridge_update_button)
            binding.btnDeleteIngredient.visibility = View.VISIBLE
            isLoadingExisting = true
            binding.btnSaveIngredient.isEnabled = false
            binding.btnDeleteIngredient.isEnabled = false
            viewLifecycleOwner.lifecycleScope.launch {
                val item = viewModel.getIngredientById(editingIngredientId)
                if (!isAdded || _binding?.root !== view) return@launch
                isLoadingExisting = false
                if (item == null) {
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.fridge_edit_not_found),
                        Toast.LENGTH_SHORT
                    ).show()
                    parentFragmentManager.popBackStack()
                    return@launch
                }
                existingIngredient = item
                if (savedInstanceState == null) {
                binding.etIngredientName.setText(item.NameVi)
                binding.etQuantity.setText(formatQuantityForInput(item.quantity))
                binding.autoUnit.setText(item.unit, false)
                val formattedExpiry = item.expiryDate
                    ?.let { Validators.parseFlexibleDate(it)?.format() ?: it }
                    .orEmpty()
                binding.etExpiryDate.setText(formattedExpiry)
                binding.etNote.setText(item.note.orEmpty())
                selectedCategory = categoryButtons.map { it.second }
                    .firstOrNull { it == item.category } ?: "Rau củ"
                }
                updateCategorySelection(categoryButtons)
                binding.btnSaveIngredient.isEnabled = true
                binding.btnDeleteIngredient.isEnabled = true
            }
        }

        binding.btnDeleteIngredient.setOnClickListener {
            if (!isEditMode || editingIngredientId <= 0L || isLoadingExisting || isDeleting) {
                return@setOnClickListener
            }
            if (!binding.btnDeleteIngredient.isEnabled) return@setOnClickListener
            if (deleteConfirmDialog?.isShowing == true) return@setOnClickListener

            deleteConfirmDialog = MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.delete_ingredient_confirm_title)
                .setMessage(R.string.delete_ingredient_confirm_message)
                .setNegativeButton(R.string.action_cancel) { dialog, _ ->
                    dialog.dismiss()
                }
                .setPositiveButton(R.string.action_delete) { _, _ ->
                    if (!isAdded || _binding?.root !== view || isDeleting) return@setPositiveButton
                    isDeleting = true
                    binding.btnDeleteIngredient.isEnabled = false
                    binding.btnSaveIngredient.isEnabled = false

                    val deletedName = existingIngredient?.NameVi
                    viewModel.deleteIngredientById(
                        id = editingIngredientId,
                        onSuccess = {
                            if (!isAdded || _binding?.root !== view) return@deleteIngredientById
                            isDeleting = false
                            val msg = if (!deletedName.isNullOrBlank()) {
                                getString(R.string.fridge_deleted_name, deletedName)
                            } else {
                                getString(R.string.fridge_deleted)
                            }
                            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                            parentFragmentManager.popBackStack()
                        },
                        onError = { message ->
                            if (!isAdded || _binding?.root !== view) return@deleteIngredientById
                            isDeleting = false
                            binding.btnDeleteIngredient.isEnabled = true
                            binding.btnSaveIngredient.isEnabled = existingIngredient != null
                            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
                .setOnDismissListener {
                    deleteConfirmDialog = null
                }
                .show()
        }

        binding.btnSaveIngredient.setOnClickListener {
            if (!binding.btnSaveIngredient.isEnabled) return@setOnClickListener
            if (isEditMode && (isLoadingExisting || existingIngredient == null)) return@setOnClickListener

            val name = binding.etIngredientName.text?.toString()?.trim().orEmpty()
            val quantity = binding.etQuantity.text?.toString()?.trim().orEmpty()
            val unit = binding.autoUnit.text?.toString()?.trim().orEmpty()
            val expiry = binding.etExpiryDate.text?.toString()?.trim().orEmpty()
            val note = binding.etNote.text?.toString()?.trim().orEmpty()

            val mode = if (isEditMode) ValidationMode.EDIT else ValidationMode.ADD
            val validationResult = Validators.validateIngredientForm(
                name = name,
                quantity = quantity,
                date = expiry,
                mode = mode,
                originalDate = existingIngredient?.expiryDate
            )
            val parsedUnit = IngredientUnit.fromDisplayName(unit)
            val unitError = when {
                unit.isBlank() -> getString(R.string.fridge_choose_unit)
                parsedUnit == null -> getString(R.string.fridge_invalid_unit)
                else -> null
            }

            binding.tilIngredientName.error = validationResult.nameError
            binding.tilQuantity.error = validationResult.qtyError
            binding.tilExpiryDate.error = validationResult.dateError
            binding.tilUnit.error = unitError

            if (!validationResult.isValid || parsedUnit == null) {
                return@setOnClickListener
            }

            val quantityValue = quantity.toDouble()
            val normalizedId = IngredientDao.normalizeIngredientId(name)
            val canonicalUnit = parsedUnit.displayName
            val validCategory = categoryButtons.map { it.second }
                .firstOrNull { it == selectedCategory } ?: "Rau củ"
            val formattedExpiry = Validators.parseFlexibleDate(expiry)?.format() ?: expiry
            val normalizedNote = note.takeIf { it.isNotEmpty() }

            binding.btnSaveIngredient.isEnabled = false

            viewLifecycleOwner.lifecycleScope.launch {
                val appContext = requireContext().applicationContext
                val apiName = withContext(Dispatchers.IO) {
                    IngredientDictionaryProvider.toApiName(appContext, name)
                }
                if (!isAdded || _binding?.root !== view) return@launch

                if (!isEditMode) {
                    val entity = IngredientEntity(
                        ingredientId = normalizedId,
                        NameVi = name,
                        apiName = apiName,
                        category = validCategory,
                        quantity = quantityValue,
                        unit = canonicalUnit,
                        note = normalizedNote,
                        expiryDate = formattedExpiry
                    )

                    viewModel.addIngredient(
                        ingredient = entity,
                        onSuccess = {
                            if (!isAdded || _binding?.root !== view) return@addIngredient
                            binding.btnSaveIngredient.isEnabled = true
                            Toast.makeText(
                                requireContext(),
                                getString(R.string.fridge_added_name, name, validCategory),
                                Toast.LENGTH_SHORT
                            ).show()
                            parentFragmentManager.popBackStack()
                        },
                        onError = { message ->
                            if (!isAdded || _binding?.root !== view) return@addIngredient
                            binding.btnSaveIngredient.isEnabled = true
                            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                        }
                    )
                } else {
                    val current = existingIngredient
                    if (current == null) {
                        binding.btnSaveIngredient.isEnabled = true
                        return@launch
                    }
                    val updatedEntity = current.copy(
                        ingredientId = normalizedId,
                        NameVi = name,
                        apiName = apiName,
                        category = validCategory,
                        quantity = quantityValue,
                        unit = canonicalUnit,
                        note = normalizedNote,
                        expiryDate = formattedExpiry
                    )
                    viewModel.updateIngredient(
                        ingredient = updatedEntity,
                        onSuccess = {
                            if (!isAdded || _binding?.root !== view) return@updateIngredient
                            binding.btnSaveIngredient.isEnabled = true
                            Toast.makeText(requireContext(), getString(R.string.fridge_updated_name, name), Toast.LENGTH_SHORT).show()
                            binding.btnDeleteIngredient.visibility = View.GONE
                            parentFragmentManager.popBackStack()
                        },
                        onError = { message ->
                            if (!isAdded || _binding?.root !== view) return@updateIngredient
                            binding.btnSaveIngredient.isEnabled = true
                            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }

    private fun setupQuickInput() {
        val applyQuickParse = {
            val rawInput = binding.etQuickInput.text?.toString().orEmpty()
            val parsed = IngredientParser.parse(rawInput)
            if (parsed == null) {
                binding.tilQuickInput.error = getString(R.string.fridge_quick_invalid)
            } else {
                binding.tilQuickInput.error = null
                binding.etIngredientName.setText(parsed.name)
                binding.etQuantity.setText(parsed.formattedQuantity)
                binding.autoUnit.setText(parsed.unit.displayName, false)
                binding.tilIngredientName.error = null
                binding.tilQuantity.error = null
                binding.tilUnit.error = null
            }
        }

        binding.btnParseQuickInput.setOnClickListener { applyQuickParse() }
        binding.etQuickInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                applyQuickParse()
                true
            } else {
                false
            }
        }
    }

    private fun setupErrorClearListeners() {
        binding.etQuickInput.doAfterTextChanged { binding.tilQuickInput.error = null }
        binding.etIngredientName.doAfterTextChanged { binding.tilIngredientName.error = null }
        binding.etQuantity.doAfterTextChanged { binding.tilQuantity.error = null }
        binding.autoUnit.doAfterTextChanged { binding.tilUnit.error = null }
        binding.etExpiryDate.doAfterTextChanged { binding.tilExpiryDate.error = null }
    }

    private fun setupDatePicker(isEditMode: Boolean) {
        val openPicker = picker@{
            if (datePickerDialog?.isShowing == true) return@picker
            val existingDate = Validators.parseFlexibleDate(
                binding.etExpiryDate.text?.toString().orEmpty()
            )
            val calendar = Calendar.getInstance()
            val initialYear = existingDate?.year ?: calendar.get(Calendar.YEAR)
            val initialMonth = (existingDate?.month?.minus(1)) ?: calendar.get(Calendar.MONTH)
            val initialDay = existingDate?.day ?: calendar.get(Calendar.DAY_OF_MONTH)

            val dialog = DatePickerDialog(
                requireContext(),
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formatted = String.format(
                        Locale.US,
                        "%02d/%02d/%04d",
                        selectedDay,
                        selectedMonth + 1,
                        selectedYear
                    )
                    binding.etExpiryDate.setText(formatted)
                    binding.tilExpiryDate.error = null
                },
                initialYear,
                initialMonth,
                initialDay
            )

            if (!isEditMode) {
                val todayStart = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }
                dialog.datePicker.minDate = todayStart.timeInMillis
            }

            datePickerDialog = dialog
            dialog.setOnDismissListener { if (datePickerDialog === dialog) datePickerDialog = null }
            dialog.show()
        }

        binding.etExpiryDate.setOnClickListener { openPicker() }
        binding.tilExpiryDate.setEndIconOnClickListener { openPicker() }
    }

    private fun formatQuantityForInput(value: Double): String =
        if (value % 1.0 == 0.0) value.toInt().toString() else value.toString()

    private fun updateCategorySelection(categoryButtons: List<Pair<MaterialButton, String>>) {
        categoryButtons.forEach { (button, categoryName) ->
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

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("selected_category", selectedCategory)
    }

    override fun onDestroyView() {
        datePickerDialog?.dismiss()
        datePickerDialog = null
        deleteConfirmDialog?.dismiss()
        deleteConfirmDialog = null
        _binding = null
        super.onDestroyView()
    }
}
