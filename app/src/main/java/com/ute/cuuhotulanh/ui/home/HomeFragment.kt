package com.ute.cuuhotulanh.ui.home

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.ArrayAdapter
import android.widget.Filter
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.lifecycleScope
import com.google.android.material.chip.Chip
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.FragmentHomeBinding
import com.ute.cuuhotulanh.ui.RecipeDetailFragment
import com.ute.cuuhotulanh.ui.RecipeListFragment
import com.ute.cuuhotulanh.ui.camera.CameraScanFragment
import com.ute.cuuhotulanh.ui.fridge.AddIngredientFragment
import com.ute.cuuhotulanh.ui.fridge.FridgeViewModel
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider
import com.ute.cuuhotulanh.util.IngredientTranslator
import com.ute.cuuhotulanh.util.ScanResult
import com.ute.cuuhotulanh.util.pickFridgeSearchNames
import com.ute.cuuhotulanh.util.toast
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var homeViewModel: HomeViewModel
    private lateinit var fridgeViewModel: FridgeViewModel
    private lateinit var recipeAdapter: RecipeAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        homeViewModel = ViewModelProvider(requireActivity())[HomeViewModel::class.java]
        fridgeViewModel = ViewModelProvider(requireActivity())[FridgeViewModel::class.java]

        setupSuggestions()
        setupIngredientInput()
        observeChips()
        setupActions()
        parentFragmentManager.setFragmentResultListener("scan_result", viewLifecycleOwner) { _, result ->
            val translator = IngredientDictionaryProvider.get(requireContext())
            val count = result.getStringArrayList("names").orEmpty().count { name ->
                when (homeViewModel.addChip(name, translator)) {
                    is AddChipResult.Added, is AddChipResult.AddedWithWarning -> true
                    else -> false
                }
            }
            requireContext().toast(getString(R.string.home_scan_added, count))
        }
    }

    private fun setupSuggestions() {
        recipeAdapter = RecipeAdapter { selectedId ->
            navigateToRecipeDetail(selectedId)
        }
        binding.rvSuggestions.adapter = recipeAdapter
        binding.tvSeeAllSuggestions.setOnClickListener {
            navigateToRecipeList(homeViewModel.suggestionNamesVi)
        }
        binding.btnRetrySuggestions.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                homeViewModel.loadSuggestions(fridgeViewModel.allIngredients.first(), force = true)
            }
        }
        homeViewModel.suggestions.observe(viewLifecycleOwner) { state ->
            binding.progressSuggestions.visibility = if (state is HomeSuggestionState.Loading || state is HomeSuggestionState.Idle) View.VISIBLE else View.GONE
            binding.rvSuggestions.visibility = if (state is HomeSuggestionState.Content) View.VISIBLE else View.GONE
            binding.tvSeeAllSuggestions.visibility = if (homeViewModel.suggestionNamesVi.isNotEmpty()) View.VISIBLE else View.GONE
            binding.btnRetrySuggestions.visibility = if (state is HomeSuggestionState.Error) View.VISIBLE else View.GONE
            val message = when (state) {
                HomeSuggestionState.Guide -> getString(R.string.home_suggestion_guide)
                HomeSuggestionState.Empty -> getString(R.string.home_suggestion_empty)
                is HomeSuggestionState.Error -> state.message
                else -> null
            }
            binding.tvSuggestionState.visibility = if (message == null) View.GONE else View.VISIBLE
            binding.tvSuggestionState.text = message
            if (state is HomeSuggestionState.Content) recipeAdapter.submitList(state.recipes)
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                fridgeViewModel.allIngredients.collect { homeViewModel.loadSuggestions(it) }
            }
        }
    }

    private fun setupIngredientInput() {
        val inputLayout = binding.textInputLayoutIngredients
        val autoCompleteView = binding.editTextIngredients

        val translator = IngredientDictionaryProvider.get(requireContext())
        val suggestionAdapter = IngredientSuggestionAdapter(
            context = requireContext(),
            translator = translator,
            maxSuggestions = IngredientTranslator.DEFAULT_SUGGESTION_LIMIT
        )
        autoCompleteView.setAdapter(suggestionAdapter)

        autoCompleteView.doAfterTextChanged {
            inputLayout.error = null
            inputLayout.helperText = null
        }

        fun submitIngredient(rawName: String = autoCompleteView.text?.toString().orEmpty()) {
            when (val result = homeViewModel.addChip(rawName, translator)) {
                is AddChipResult.Added -> {
                    autoCompleteView.setText("", false)
                    autoCompleteView.dismissDropDown()
                    inputLayout.error = null
                    inputLayout.helperText = null
                }
                is AddChipResult.AddedWithWarning -> {
                    autoCompleteView.setText("", false)
                    autoCompleteView.dismissDropDown()
                    inputLayout.error = null
                    inputLayout.helperText = result.warning
                    requireContext().toast(result.warning)
                }
                is AddChipResult.Duplicate -> {
                    autoCompleteView.setText("", false)
                    autoCompleteView.dismissDropDown()
                    inputLayout.error = null
                    requireContext().toast(result.message)
                }
                is AddChipResult.LimitReached -> {
                    autoCompleteView.dismissDropDown()
                    inputLayout.error = result.message
                    requireContext().toast(result.message)
                }
                is AddChipResult.Invalid -> {
                    autoCompleteView.dismissDropDown()
                    inputLayout.error = result.message
                }
            }
        }

        autoCompleteView.setOnItemClickListener { parent, _, position, _ ->
            val selected = parent.getItemAtPosition(position) as? String ?: return@setOnItemClickListener
            submitIngredient(selected)
        }

        inputLayout.setEndIconOnClickListener { submitIngredient() }
        autoCompleteView.imeOptions = EditorInfo.IME_ACTION_DONE
        autoCompleteView.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                submitIngredient()
                true
            } else {
                false
            }
        }
    }

    /**
     * Dựng lại toàn bộ ChipGroup từ LiveData mỗi khi onViewCreated chạy
     * để giữ danh sách chip qua thao tác Back và xoay màn hình (BR-22b, TC-F18-05, TC-F18-06).
     */
    private fun observeChips() {
        homeViewModel.chips.observe(viewLifecycleOwner) { chips ->
            renderChips(chips)
        }
    }

    private fun renderChips(chips: List<String>) {
        val chipGroup = binding.chipGroupIngredients
        chipGroup.removeAllViews()
        chips.forEach { name ->
            val chip = Chip(requireContext()).apply {
                text = name
                isCloseIconVisible = true
                setOnCloseIconClickListener {
                    homeViewModel.removeChip(name)
                }
            }
            chipGroup.addView(chip)
        }
    }

    private fun setupActions() {
        binding.btnScan.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, CameraScanFragment())
                .addToBackStack(null)
                .commit()
        }
        binding.addIngredientsToFridge.setOnClickListener {
            val chips = homeViewModel.getCurrentChips()
            if (chips.isEmpty()) {
                navigateToAddIngredient()
            } else {
                binding.addIngredientsToFridge.isEnabled = false
                fridgeViewModel.addQuickIngredients(chips.map { ScanResult(it, null, "") }, { count ->
                    if (_binding != null) {
                        binding.addIngredientsToFridge.isEnabled = true
                        requireContext().toast(getString(R.string.home_fridge_added, count))
                    }
                }, { message ->
                    if (_binding != null) {
                        binding.addIngredientsToFridge.isEnabled = true
                        requireContext().toast(message)
                    }
                })
            }
        }

        binding.btnSearch.setOnClickListener {
            if (homeViewModel.getCurrentChips().isNotEmpty()) {
                handleSearchAction(hasFridgeIngredients = true)
            } else {
                viewLifecycleOwner.lifecycleScope.launch {
                    val fridgeItems = fridgeViewModel.allIngredients.first()
                    if (!isAdded || _binding == null) return@launch
                    handleSearchAction(fridgeItems.isNotEmpty(), pickFridgeSearchNames(fridgeItems))
                }
            }
        }
    }

    private fun handleSearchAction(hasFridgeIngredients: Boolean, fridgeNames: List<String> = emptyList()) {
        when (val action = homeViewModel.resolveSearchAction(hasFridgeIngredients)) {
            is HomeSearchAction.ShowEmptyWarning -> {
                requireContext().toast(action.message)
            }
            is HomeSearchAction.NavigateToRecipeList -> {
                navigateToRecipeList(action.ingredients.ifEmpty { fridgeNames })
            }
        }
    }

    private fun navigateToAddIngredient() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, AddIngredientFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun navigateToRecipeDetail(id: Int) {
        val fragment = RecipeDetailFragment().apply {
            arguments = Bundle().apply {
                putInt(RecipeDetailFragment.ARG_ID, id)
                putStringArrayList(RecipeDetailFragment.ARG_SEARCH_NAMES, ArrayList(homeViewModel.suggestionNamesEn))
            }
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun navigateToRecipeList(ingredients: List<String>) {
        val fragment = RecipeListFragment().apply {
            arguments = Bundle().apply {
                putStringArrayList(RecipeListFragment.ARG_INGREDIENTS, ArrayList(ingredients))
            }
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private class IngredientSuggestionAdapter(
        context: Context,
        private val translator: IngredientTranslator,
        private val maxSuggestions: Int = IngredientTranslator.DEFAULT_SUGGESTION_LIMIT
    ) : ArrayAdapter<String>(context, android.R.layout.simple_dropdown_item_1line, mutableListOf()) {

        private val items = mutableListOf<String>()

        override fun getCount(): Int = items.size

        override fun getItem(position: Int): String? = items.getOrNull(position)

        override fun getFilter(): Filter = object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val query = constraint?.toString().orEmpty()
                val matches = translator.suggest(query, maxSuggestions)
                return FilterResults().apply {
                    values = matches
                    count = matches.size
                }
            }

            @Suppress("UNCHECKED_CAST")
            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                items.clear()
                val matched = results?.values as? List<String>
                if (!matched.isNullOrEmpty()) {
                    items.addAll(matched)
                    notifyDataSetChanged()
                } else {
                    notifyDataSetInvalidated()
                }
            }

            override fun convertResultToString(resultValue: Any?): CharSequence {
                return resultValue?.toString().orEmpty()
            }
        }
    }
}
