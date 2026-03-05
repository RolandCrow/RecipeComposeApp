package com.example.recipecomposeapp.screens.widgets

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.example.recipecomposeapp.data.model.BottomItem
import com.example.recipecomposeapp.data.model.ToolbarInfo

@Composable
fun CreateScaffold(
    toolbarInfo: ToolbarInfo? = null,
    bottomBarList: List<BottomItem>,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {

        },
        bottomBar = {

        },
        content = content
    )
}