package com.example.recipecomposeapp.screens.recipes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recipecomposeapp.ui.theme.LabelLarge
import com.example.recipecomposeapp.viewmodels.RecipeViewModel

@Composable
fun ColumnScope.ChipRow(
    viewModel: RecipeViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .align(Alignment.CenterHorizontally),
        horizontalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.width(4.dp))
        FilterChip(
            selected = uiState.allChecked,
            leadingIcon = {
                if(uiState.allChecked) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null
                    )
                }
            },
            onClick = {
                val allChecked = !uiState.allChecked
                viewModel.setAllChecked(allChecked)
                if(allChecked) {
                    viewModel.setBookmarksChecked(false)
                }
            },
            label = {
                Text(text = "All", style = LabelLarge)
            }
        )
        Spacer(Modifier.width(4.dp))
        FilterChip(
            selected = uiState.bookmarkChecked,
            leadingIcon = {
                if(uiState.bookmarkChecked) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null
                    )
                }
            },
            onClick = {
                val bookmarkChecked = !uiState.bookmarkChecked
                viewModel.setBookmarksChecked(bookmarkChecked)
                if(bookmarkChecked) {
                    viewModel.setAllChecked(false)
                }
            },
            label = {
                Text(text = "Bookmarks", style = LabelLarge)
            }
        )
    }
}