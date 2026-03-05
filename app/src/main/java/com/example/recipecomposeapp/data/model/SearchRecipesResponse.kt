package com.example.recipecomposeapp.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SearchRecipesResponse(
    val offset: Int,
    val number: Int,
    val totalResults: Int,
    val results: List<Recipe>,
)
