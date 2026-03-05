package com.example.recipecomposeapp.repository

import com.example.recipecomposeapp.data.model.ExtendedIngredient
import com.example.recipecomposeapp.data.model.Ingredient
import com.example.recipecomposeapp.data.model.Recipe
import com.example.recipecomposeapp.data.model.RecipeInformationResponse
import com.example.recipecomposeapp.database.entity.IngredientEntity
import com.example.recipecomposeapp.database.entity.RecipeEntity

fun recipeToDb(recipe: Recipe): RecipeEntity {
    return RecipeEntity(id = recipe.id, title = recipe.title, image = recipe.image)
}

fun recipeEntityToRecipe(recipe: RecipeEntity): Recipe {
    return Recipe(id = recipe.id, title = recipe.title, image = recipe.image)
}

fun recipeEntitiesToRecipes(recipes: List<RecipeEntity>): List<Recipe> {
    val modelRecipes = mutableListOf<Recipe>()
    recipes.forEach {
        modelRecipes.add(recipeEntityToRecipe(it))
    }
    return modelRecipes
}

fun recipeEntityToRecipeInformation(
    recipeEntity: RecipeEntity, ingredients: List<ExtendedIngredient>
): RecipeInformationResponse {
    return RecipeInformationResponse(
        id = recipeEntity.id,
        title = recipeEntity.title,
        image = recipeEntity.image,
        extendedIngredient = ingredients,
        preparationMinutes = recipeEntity.preparationMinutes,
        cookingMinutes = recipeEntity.cookingMinutes,
        servings = recipeEntity.servings,
        summary = recipeEntity.summary,
        instructions = recipeEntity.instructions,
        sourceUrl = recipeEntity.sourceUrl,
        readyInMinutes = recipeEntity.readyInMinutes
    )
}

fun recipeInformationToRecipeEntity(recipe: RecipeInformationResponse): RecipeEntity {
    return RecipeEntity(
        id =  recipe.id,
        title = recipe.title,
        image = recipe.image,
        summary = recipe.summary,
        instructions = recipe.instructions,
        sourceUrl = recipe.sourceUrl,
        preparationMinutes = recipe.preparationMinutes,
        cookingMinutes = recipe.cookingMinutes,
        readyInMinutes = recipe.readyInMinutes,
        servings = recipe.servings
    )
}

fun ingredientEntityToExtendedIngredient(ingredientEntity: IngredientEntity): ExtendedIngredient {
    return ExtendedIngredient(
        id = ingredientEntity.id,
        name = ingredientEntity.name,
        amount = ingredientEntity.amount,
        aisle = ingredientEntity.aisle,
        image = ingredientEntity.image,
        original = ingredientEntity.original,
        unit = ingredientEntity.unit
    )
}

fun ingredientEntityToIngredient(ingredientEntity: IngredientEntity): Ingredient {
    return Ingredient(
        id = ingredientEntity.id,
        recipeId = ingredientEntity.recipeId,
        name = ingredientEntity.name,
        aisle = ingredientEntity.aisle,
        image = ingredientEntity.image,
        unit = ingredientEntity.unit,
        original = ingredientEntity.original,
        amount = ingredientEntity.amount
    )
}

fun extendedIngredientToIngredientEntity(recipeId: Int,extendedIngredient: ExtendedIngredient): IngredientEntity {
    return IngredientEntity(
        id = extendedIngredient.id,
        recipeId = recipeId,
        name = extendedIngredient.name,
        aisle = extendedIngredient.name,
        image = extendedIngredient.image,
        unit = extendedIngredient.unit,
        original = extendedIngredient.original,
        amount = extendedIngredient.amount
    )
}

fun extendedIngredientsToIngredientEntities(
    recipeId: Int, extendedIngredients: List<ExtendedIngredient>
): List<IngredientEntity> {
    val modelIngredients = mutableListOf<IngredientEntity>()
    extendedIngredients.forEach {
        modelIngredients.add(extendedIngredientToIngredientEntity(recipeId,it))
    }
    return modelIngredients
}

fun ingredientEntitiesToExtendedIngredients(ingredientEntity: List<IngredientEntity>): List<ExtendedIngredient> {
    val extendedIngredients = mutableListOf<ExtendedIngredient>()
    ingredientEntity.forEach {
        extendedIngredients.add(ingredientEntityToExtendedIngredient(it))
    }
    return extendedIngredients
}

fun ingredientEntitiesToIngredients(ingredientEntity: List<IngredientEntity>): List<Ingredient> {
    val ingredients = mutableListOf<Ingredient>()
    ingredientEntity.forEach {
        ingredients.add(ingredientEntityToIngredient(it))
    }
    return ingredients
}






