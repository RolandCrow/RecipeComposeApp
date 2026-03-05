package com.example.recipecomposeapp.data.model

data class BottomItem(
    val selected: Boolean = false, val onClick: () -> Unit, val icon: IconInfo
)
