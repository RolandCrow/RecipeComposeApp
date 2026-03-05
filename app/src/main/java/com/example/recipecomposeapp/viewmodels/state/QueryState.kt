package com.example.recipecomposeapp.viewmodels.state

data class QueryState(
    val query: String = "",
    val offset: Int = 0,
    val number: Int = 20,
    val totalResults: Int = 0
)

data class UIState(
    val searching: Boolean = false,
    val allChecked: Boolean = true,
    val bookmarkChecked: Boolean = false,
    val previousSearches: MutableList<String> = arrayListOf()
)
