package com.example.recipecomposeapp.screens.groceries

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipecomposeapp.LocalPrefsProvider
import com.example.recipecomposeapp.LocalRepositoryProvider
import com.example.recipecomposeapp.viewmodels.GroceryListViewModel
import com.example.recipecomposeapp.viewmodels.RecipeViewModel
import com.example.recipecomposeapp.viewmodels.viewModelFactory
import kotlinx.coroutines.launch

@Composable
fun GroceryList() {
    val prefs = LocalPrefsProvider.current
    val repository = LocalRepositoryProvider.current
    val recipeViewModel: RecipeViewModel = viewModel(factory = viewModelFactory {
        RecipeViewModel(prefs,repository)
    })
    val groceryListViewModel: GroceryListViewModel = viewModel()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {
            recipeViewModel.ingredientsState.collect { ingredients ->
                groceryListViewModel.setIngredients(ingredients)
            }
        }
        scope.launch {
            recipeViewModel.getIngredients()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        ShoppingImageRow()
        ShoppingSearchRow(groceryListViewModel)
        IngredientList(groceryListViewModel)
    }
}