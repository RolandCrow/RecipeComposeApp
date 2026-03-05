package com.example.recipecomposeapp.screens.groceries

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.recipecomposeapp.viewmodels.GroceryListViewModel

@Composable
fun ShoppingSearchRow(
    viewModel: GroceryListViewModel
) {
    val searchText = remember {
        mutableStateOf("")
    }
    val keyboard = LocalSoftwareKeyboardController.current
    val groceryUIState by viewModel.groceryUIState.collectAsState()
    val ingredients = groceryUIState.ingredients

    fun startSearch(search: String) {
        val searchIngredients = ingredients.filter { it.name.contains(search) }
        viewModel.setSearchIngredients(searchIngredients)
    }

    Row(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterVertically)
                .clickable {
                    if(searchText.value.isNotEmpty()) {
                        startSearch(searchText.value.trim())
                        keyboard?.hide()
                    }
                }
        ) {
            Icon(
                Icons.Filled.Search,
                contentDescription = "Search"
            )
        }
        Spacer(modifier = Modifier.width(4.dp))
        TextField(
            modifier = Modifier.weight(1f),
            value = searchText.value,
            onValueChange = {
                searchText.value = it
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(
                onSearch = {
                    if(searchText.value.isNotEmpty()) {
                        startSearch(searchText.value.trim())
                        keyboard?.hide()
                    }
                },
            ),
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            label = { Text(text = "Search...")}
        )
        Spacer(modifier = Modifier.weight(1f))
        Box(
            modifier = Modifier.align(Alignment.CenterVertically
            )
        ) {
            IconButton(
                onClick = {
                    searchText.value = ""
                    viewModel.setSearching(false)
                }
            ) {
                Icon(
                    Icons.Filled.Clear,
                    contentDescription = null
                )
            }
        }
        FilterIcon(viewModel)
    }
}