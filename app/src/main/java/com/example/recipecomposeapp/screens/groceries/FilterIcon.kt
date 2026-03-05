package com.example.recipecomposeapp.screens.groceries

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recipecomposeapp.viewmodels.GroceryListViewModel

@Composable
fun RowScope.FilterIcon(viewModel: GroceryListViewModel) {
    val groceryUIState by viewModel.groceryUIState.collectAsState()
    val allListShowing = groceryUIState.allListShowing
    val expanded = remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.align(Alignment.CenterVertically)
    ) {
        IconButton(
            onClick = {
                expanded.value = !expanded.value
            }
        ) {
            Icon(Icons.Filled.FilterAlt, contentDescription = null)
        }
        Spacer(modifier = Modifier.width(4.dp))
        DropdownMenu(
            expanded = expanded.value,
            onDismissRequest = {expanded.value = false}
        ) {
            DropdownMenuItem(
                text = { Text(text = "All") },
                leadingIcon = {
                    if(allListShowing) {
                        Icon(
                            imageVector = Icons.Filled.CheckBox,
                            contentDescription = "All"
                        )
                    }
                },
                onClick = {
                    viewModel.setAllShowing(true)
                    expanded.value = false
                }
            )
            DropdownMenuItem(
                text = {Text("Need/Have")},
                leadingIcon = {
                    if(!allListShowing) {
                        Icon(
                            imageVector = Icons.Filled.CheckBox,
                            contentDescription = "Need"
                        )
                    }
                },
                onClick = {
                    viewModel.setAllShowing(false)
                    expanded.value = false
                }
            )
        }
    }
}