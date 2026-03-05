package com.example.recipecomposeapp.screens.recipes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipecomposeapp.LocalPrefsProvider
import com.example.recipecomposeapp.LocalRepositoryProvider
import com.example.recipecomposeapp.data.model.Recipe
import com.example.recipecomposeapp.viewmodels.RecipeViewModel
import com.example.recipecomposeapp.viewmodels.viewModelFactory
import kotlinx.coroutines.launch

@Composable
fun RecipeList() {
    val prefs = LocalPrefsProvider.current
    val repository = LocalRepositoryProvider.current
    val viewModel: RecipeViewModel = viewModel(factory = viewModelFactory {
        RecipeViewModel(prefs,repository)
    })
    val recipeListState = remember { mutableStateOf(listOf<Recipe>()) }
    val scope = rememberCoroutineScope()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        scope.launch {
            viewModel.queryState.collect { state->
                if(state.number > 0 ) {
                    viewModel.setSearching(false)
                }
            }
        }
        scope.launch {
            viewModel.recipeListState.collect { state->
                recipeListState.value = state
            }
        }
    }
    Column(modifier = Modifier.fillMaxSize()) {
        ImageRow()
        ChipRow(viewModel)
        if(uiState.allChecked) {
            SearchRow(viewModel)
            ShowRecipeList(recipeListState,viewModel)
        } else {
            ShowBookmarks(viewModel)
        }
    }
}