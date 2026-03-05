package com.example.recipecomposeapp.viewmodels.state

import com.example.recipecomposeapp.data.model.Ingredient

data class GroceryState(
    val allListShowing: Boolean = true,
    val searching: Boolean = false,
    val ingredients: List<Ingredient> = listOf(),
    val searchIngredients: List<Ingredient> = listOf(),
    val checkBoxes: List<Boolean> = listOf(),
)