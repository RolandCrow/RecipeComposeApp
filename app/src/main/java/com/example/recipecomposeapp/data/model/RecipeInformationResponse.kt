package com.example.recipecomposeapp.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RecipeInformationResponse(
    val id: Int = 0,
    val title: String = "",
    val image: String? = "",
    val imageType: String = "",
    val summary: String = "",
    val instructions: String? = "",
    val sourceUrl: String = "",
    val preparationMinutes: Int = 0,
    val cookingMinutes: Int = 0,
    val extendedIngredient: List<ExtendedIngredient> = listOf(),
    val readyInMinutes: Int = 0,
    val servings: Int = 0,
)
