package com.ute.cuuhotulanh.ui.home

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.ArrayAdapter
import android.widget.Filter
import androidx.fragment.app.Fragment
import com.google.android.material.chip.Chip
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.FragmentHomeBinding
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.ui.RecipeDetailFragment
import com.ute.cuuhotulanh.ui.RecipeListFragment
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider
import com.ute.cuuhotulanh.util.IngredientTranslator

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        val listRecipe: List<Recipe> = listOf(
            Recipe(
                1,
                "Trứng xào cà chua",
                null,
                13,
                3,
                3
            ),
            Recipe(
                2,
                "Bún đậu mắm tôm",
                null,
                13,
                3,
                3
            ),
            Recipe(
                3,
                "Bánh mì chảo",
                null,
                13,
                3,
                3
            ),
            Recipe(
                4,
                "Bánh mì chảo",
                null,
                13,
                3,
                3
            ),
        )
        val adapter = RecipeAdapter(listRecipe) { selectedId ->
            navigateToRecipeDetail(selectedId)
        }
        binding.rvSuggestions.adapter = adapter

        setupIngredientInput()
        binding.btnSearch.setOnClickListener {
            navigateToRecipeList(getIngredients())
        }
    }

    private fun setupIngredientInput() {
        val inputLayout = binding.textInputLayoutIngredients
        val autoCompleteView = binding.editTextIngredients
        val chipGroup = binding.chipGroupIngredients

        val translator = IngredientDictionaryProvider.get(requireContext())
        val suggestionAdapter = IngredientSuggestionAdapter(
            context = requireContext(),
            translator = translator,
            maxSuggestions = IngredientTranslator.DEFAULT_SUGGESTION_LIMIT
        )
        autoCompleteView.setAdapter(suggestionAdapter)

        fun addChip(rawName: String = autoCompleteView.text?.toString().orEmpty()) {
            val name = rawName.trim()
            if (name.isEmpty()) return

            val normalizedNew = translator.normalize(name)
            val exists = (0 until chipGroup.childCount).any {
                val existingText = (chipGroup.getChildAt(it) as Chip).text.toString()
                existingText.equals(name, ignoreCase = true) ||
                    (normalizedNew.isNotEmpty() && translator.normalize(existingText) == normalizedNew)
            }
            if (!exists) {
                val chip = Chip(requireContext()).apply {
                    text = name
                    isCloseIconVisible = true
                    setOnCloseIconClickListener { chipGroup.removeView(this) }
                }
                chipGroup.addView(chip)
            }
            autoCompleteView.setText("", false)
            autoCompleteView.dismissDropDown()
        }

        autoCompleteView.setOnItemClickListener { parent, _, position, _ ->
            val selected = parent.getItemAtPosition(position) as? String ?: return@setOnItemClickListener
            addChip(selected)
        }

        inputLayout.setEndIconOnClickListener { addChip() }
        autoCompleteView.imeOptions = EditorInfo.IME_ACTION_DONE
        autoCompleteView.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                addChip()
                true
            } else {
                false
            }
        }
    }

    private fun getIngredients(): List<String> {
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
