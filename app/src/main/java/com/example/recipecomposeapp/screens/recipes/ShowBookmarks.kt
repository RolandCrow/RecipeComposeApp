package com.example.recipecomposeapp.screens.recipes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.recipecomposeapp.data.model.Recipe
import com.example.recipecomposeapp.screens.widgets.BookmarkCard
import com.example.recipecomposeapp.viewmodels.RecipeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun ShowBookmarks(viewModel: RecipeViewModel) {
    val scope = rememberCoroutineScope()
    val bookmarkListState = remember { mutableStateOf(listOf<Recipe>()) }
    LaunchedEffect(Unit) {
        scope.launch {
            viewModel.bookmarkState.collect { bookmarks ->
                bookmarkListState.value = bookmarks
            }
        }
        scope.launch {
            withContext(Dispatchers.IO) {
                viewModel.getBookmarks()
            }
        }
    }
    val bookmarks = bookmarkListState.value
    LazyColumn(
        content = {
            items(
                count = bookmarks.size,
                key = {index -> bookmarks[index].id},
                itemContent = { index ->
                    val recipe = bookmarks[index]
                    val currentItem by rememberUpdatedState(recipe)
                    val dismissState = rememberSwipeToDismissBoxState(
                        confirmValueChange = {
                            scope.launch {
                                withContext(Dispatchers.IO) {
                                    viewModel.deleteBookmark(currentItem)
                                }
                            }
                            true
                        }
                    )
                    SwipeToDismissBox(state = dismissState, backgroundContent = {
                        val alignment = when(dismissState.dismissDirection) {
                            SwipeToDismissBoxValue.StartToEnd -> Alignment.CenterStart
                            SwipeToDismissBoxValue.EndToStart -> Alignment.CenterEnd
                            else -> return@SwipeToDismissBox
                        }
                        Box(
                            modifier = Modifier.fillMaxSize()
                                .background(Color.Gray)
                                .padding(horizontal = 20.dp),
                            contentAlignment = alignment
                        ) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Delete"
                            )
                        }
                    },
                        content = {
                            BookmarkCard(modifier = Modifier.fillMaxWidth(),recipe)
                        })
                }
            )
        }
    )
}