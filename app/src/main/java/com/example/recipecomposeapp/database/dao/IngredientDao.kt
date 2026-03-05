package com.example.recipecomposeapp.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.recipecomposeapp.database.entity.IngredientEntity

@Dao
interface IngredientDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addIngredient(entity: IngredientEntity)

    @Query("SELECT * FROM ingredients WHERE id=:id")
    suspend fun findIngredientById(id: Int): IngredientEntity

    @Query("SELECT * FROM ingredients WHERE recipeId=:id")
    suspend fun findIngredientByRecipe(id: Int): List<IngredientEntity>

    @Query("SELECT * FROM ingredients")
    suspend fun getAllIngredients(): List<IngredientEntity>

    @Update
    suspend fun updateIngredientDetails(ingredientEntity: IngredientEntity)

    @Delete
    suspend fun deleteIngredient(ingredientEntity: IngredientEntity)
}