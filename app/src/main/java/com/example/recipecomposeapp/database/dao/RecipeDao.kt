package com.example.recipecomposeapp.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.recipecomposeapp.database.entity.RecipeEntity

@Dao
interface RecipeDao {

    @Insert(onConflict = OnConflictStrategy.Companion.IGNORE)
    suspend fun addRecipe(recipe: RecipeEntity)

    @Query("SELECT * FROM recipes WHERE id=:id")
    suspend fun findRecipeById(id:Int): RecipeEntity

    @Query("SELECT * FROM recipes")
    suspend fun getAllRecipes(): List<RecipeEntity>

    @Update
    suspend fun updateRecipeDetails(recipeEntity: RecipeEntity)

    @Delete
    suspend fun deleteRecipe(recipeEntity: RecipeEntity)

    @Query("DELETE FROM recipes WHERE id= :recipeId")
    suspend fun deleteRecipeById(recipeId: Int)
}