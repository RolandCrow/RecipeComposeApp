package com.example.recipecomposeapp.repository

import com.example.recipecomposeapp.database.RecipeDatabase
import com.example.recipecomposeapp.database.dao.IngredientDao
import com.example.recipecomposeapp.database.dao.RecipeDao
import com.example.recipecomposeapp.database.entity.IngredientEntity
import com.example.recipecomposeapp.database.entity.RecipeEntity

class RecipeRepository(recipeDatabase: RecipeDatabase) {
    private val recipeDao: RecipeDao = recipeDatabase.recipeDao()
    private val ingredientDao: IngredientDao = recipeDatabase.ingredientDao()

    suspend fun findAllRecipes(): List<RecipeEntity> {
        return recipeDao.getAllRecipes()
    }

    suspend fun findBookmarkById(id: Int): RecipeEntity {
        return recipeDao.findRecipeById(id)
    }

    suspend fun findRecipeById(id: Int): RecipeEntity {
        return recipeDao.findRecipeById(id)
    }

    suspend fun findAllIngredients(): List<IngredientEntity> {
        return ingredientDao.getAllIngredients()
    }

    suspend fun findRecipeIngredients(recipe: Int): List<IngredientEntity> {
        return ingredientDao.findIngredientByRecipe(recipe)
    }

    suspend fun insertRecipe(recipe: RecipeEntity) {
        return recipeDao.addRecipe(recipe)
    }

    suspend fun insertIngredients(ingredients: List<IngredientEntity>) {
        ingredients.forEach {
            ingredientDao.addIngredient(it)
        }
    }

    suspend fun deleteRecipe(recipe: RecipeEntity) {
        recipeDao.deleteRecipe(recipe)
    }

    suspend fun deleteRecipeById(recipeId: Int) {
        recipeDao.deleteRecipeById(recipeId)
    }

    suspend fun deleteIngredient(ingredientEntity: IngredientEntity) {
        return ingredientDao.deleteIngredient(ingredientEntity)
    }

    suspend fun deleteIngredients(ingredients: List<IngredientEntity>) {
        ingredients.forEach {
            ingredientDao.deleteIngredient(it)
        }
    }

    suspend fun deleteRecipeIngredients(recipeId: Int) {
        val ingredients = findRecipeIngredients(recipeId)
        ingredients.forEach {
            ingredientDao.deleteIngredient(it)
        }
    }
}