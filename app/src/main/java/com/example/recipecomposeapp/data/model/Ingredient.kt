package com.example.recipecomposeapp.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Ingredient(
    val id: Int,
    val recipeId: Int?,
    val name: String,
    val aisle: String? = "",
    val image: String? = "",
    val original: String = "",
    val unit: String = "",
    val amount: Double
)
