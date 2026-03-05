package com.example.recipecomposeapp.data.model

import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable

data class ToolbarInfo(
    val title: String, val navInfo: NavInfo? = null, val actions: @Composable RowScope.() -> Unit
)
