package com.example.recipecomposeapp.network

import com.example.recipecomposeapp.data.model.RecipeInformationResponse
import com.example.recipecomposeapp.data.model.SearchRecipesResponse
import com.squareup.moshi.Moshi
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

const val apiKey = "442b665571114e41a9b7c9dedbf9e805"

interface SpoonService {
    @GET("recipes/complexSearch?&apiKey=$apiKey")
    suspend fun queryRecipes(
        @Query("query")
        query: String,
        @Query("offset")
        offset: Int,
        @Query("number")
        number: Int = 20
    ): SearchRecipesResponse

    @GET("recipes/{id}/information?includeNutrition=false&apiKey=$apiKey")
    suspend fun queryRecipe(
        @Path("id")
        id: Int
    ): RecipeInformationResponse
}

object RetrofitInstance {
    private const val  BASE_URL = "https://api.spoonacular.com/"

    private fun provideMoshi(): Moshi {
        return Moshi.Builder().build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(provideMoshi()))
            .build()
    }

    val spoonService: SpoonService by lazy {
        retrofit.create(SpoonService::class.java)
    }
}