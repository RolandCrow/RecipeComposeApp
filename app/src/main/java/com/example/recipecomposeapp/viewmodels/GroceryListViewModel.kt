package com.example.recipecomposeapp.viewmodels

import androidx.lifecycle.ViewModel
import com.example.recipecomposeapp.data.model.Ingredient
import com.example.recipecomposeapp.viewmodels.state.GroceryState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class GroceryListViewModel: ViewModel() {
    private val _groceryUIState: MutableStateFlow<GroceryState> =
        MutableStateFlow(GroceryState())
    val groceryUIState = _groceryUIState.asStateFlow()

    fun setAllShowing(showing: Boolean)  {
        _groceryUIState.value = _groceryUIState.value.copy(allListShowing = showing)
    }

    fun setSearching(searching: Boolean) {
        _groceryUIState.value = _groceryUIState.value.copy(searching = searching)
    }

    fun setSearchIngredients(searchIngredients: List<Ingredient>) {
        _groceryUIState.value = _groceryUIState.value.copy(
            searchIngredients = searchIngredients,
            searching = searchIngredients.isNotEmpty()
        )
    }

    fun setIngredients(ingredients: MutableList<Ingredient>) {
        _groceryUIState.value = _groceryUIState.value.copy(ingredients = ingredients, checkBoxes =
            MutableList(ingredients.size) {false})
    }

    fun updateCheckList(updatedList: MutableList<Boolean>) {
        _groceryUIState.value = _groceryUIState.value.copy(checkBoxes = updatedList)
    }
}