package com.example.recipecomposeapp.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipecomposeapp.data.Prefs
import com.example.recipecomposeapp.data.model.Ingredient
import com.example.recipecomposeapp.data.model.Recipe
import com.example.recipecomposeapp.data.model.RecipeInformationResponse
import com.example.recipecomposeapp.network.RetrofitInstance
import com.example.recipecomposeapp.repository.RecipeRepository
import com.example.recipecomposeapp.repository.extendedIngredientsToIngredientEntities
import com.example.recipecomposeapp.repository.ingredientEntitiesToExtendedIngredients
import com.example.recipecomposeapp.repository.ingredientEntitiesToIngredients
import com.example.recipecomposeapp.repository.recipeEntitiesToRecipes
import com.example.recipecomposeapp.repository.recipeEntityToRecipeInformation
import com.example.recipecomposeapp.repository.recipeInformationToRecipeEntity
import com.example.recipecomposeapp.repository.recipeToDb
import com.example.recipecomposeapp.viewmodels.state.QueryState
import com.example.recipecomposeapp.viewmodels.state.UIState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RecipeViewModel(
    private val prefs: Prefs,
    private val repository: RecipeRepository
): ViewModel() {
    private val spoonService = RetrofitInstance.spoonService

    private val _recipeListState = MutableStateFlow<List<Recipe>>(listOf())
    val recipeListState = _recipeListState.asStateFlow()

    private val _recipeState = MutableStateFlow<RecipeInformationResponse?>(null)
    val recipeState = _recipeState.asStateFlow()

    private val _queryState = MutableStateFlow(QueryState())
    val queryState = _queryState.asStateFlow()

    private val _uiState = MutableStateFlow(UIState())
    val uiState = _uiState.asStateFlow()

    private val _bookmarkState = MutableStateFlow<MutableList<Recipe>>(mutableListOf())
    val bookmarkState = _bookmarkState.asStateFlow()

    private val _ingredientsState = MutableStateFlow<MutableList<Ingredient>>(mutableListOf())
    val ingredientsState = _ingredientsState.asStateFlow()

    init {
        viewModelScope.launch {
            val previousSearchString = prefs.getString(PREVIOUS_SEARCH_KEY)
            if(!previousSearchString.isNullOrEmpty()) {
                val currentList = previousSearchString.split(",")
                val updateList = mutableListOf<String>()
                updateList.addAll(currentList)
                _uiState.value = _uiState.value.copy(previousSearches = updateList)
            }
        }
    }

    fun queryRecipes(
        query: String,
        offset: Int,
        number: Int = 20
    ) {
        viewModelScope.launch {
            try {
                val response = spoonService.queryRecipes(query,offset,number)
                _recipeListState.value = response.results
                _queryState.value = QueryState(query,offset,number,response.totalResults)
            } catch (e: Exception) {
                Log.e(e.toString(),"Problems getting Recipes")
                _recipeListState.value = listOf()
            }
        }
    }

    private fun savePreviousSearches() {
        viewModelScope.launch {
            val searchString = _uiState.value.previousSearches.joinToString(",")
            prefs.saveString(PREVIOUS_SEARCH_KEY,searchString)
        }
    }

    suspend fun queryRecipe(id: Int) {
        viewModelScope.launch(Dispatchers.Default) {
            try {
                val spoonRecipe = spoonService.queryRecipe(id)
                _recipeState.value = spoonRecipe
            } catch (e: Exception) {
                Log.e(e.toString(), "Problems getting Recipe for id $id")
                _recipeState.value = null
            }
        }
    }

    suspend fun getBookmarks() {
        withContext(Dispatchers.IO) {
            val allRecipes = repository.findAllRecipes()
            _bookmarkState.value = recipeEntitiesToRecipes(allRecipes).toMutableList()
        }
    }

    suspend fun getIngredients() {
        withContext(Dispatchers.IO) {
            val allIngredients = repository.findAllIngredients()
            _ingredientsState.value = ingredientEntitiesToIngredients(allIngredients).toMutableList()
        }
    }

    suspend fun getBookmark(bookmarkId: Int) {
        withContext(Dispatchers.IO) {
            val recipe = repository.findRecipeById(bookmarkId)
            val ingredients = repository.findRecipeIngredients(bookmarkId)
            _recipeState.value = recipeEntityToRecipeInformation(recipe,
                ingredientEntitiesToExtendedIngredients(ingredients))
        }
    }

    suspend fun bookmarkRecipe(recipe: RecipeInformationResponse) {
        withContext(Dispatchers.IO) {
            repository.insertRecipe(recipeInformationToRecipeEntity(recipe))
            repository.insertIngredients(
                extendedIngredientsToIngredientEntities(recipe.id,recipe.extendedIngredient)
            )
        }
    }

    fun addPreviousSearch(searchString: String) {
        if(!_uiState.value.previousSearches.contains(searchString)) {
            val updateSearches = mutableListOf<String>()
            updateSearches.addAll(uiState.value.previousSearches)
            updateSearches.add(searchString)
            _uiState.value = _uiState.value.copy(previousSearches = updateSearches)
            savePreviousSearches()
        }
    }

    fun updateQueryState(queryState: QueryState) {
        _queryState.value = queryState
    }

    fun setSearching(searching: Boolean = true) {
        _uiState.value = _uiState.value.copy(searching = searching)
    }

    fun setAllChecked(allChecked: Boolean = true) {
        _uiState.value = _uiState.value.copy(allChecked = allChecked)
    }

    fun setBookmarksChecked(bookmarksChecked: Boolean = true) {
        _uiState.value = _uiState.value.copy(bookmarkChecked = bookmarksChecked)
    }

    suspend fun deleteBookmark(recipe: Recipe) {
        withContext(Dispatchers.IO) {
            val recipeEntity = recipeToDb(recipe)
            repository.deleteRecipe(recipeEntity)
            repository.deleteRecipeIngredients(recipe.id)
            val localList = _bookmarkState.value.toMutableList()
            localList.remove(recipe)
            _bookmarkState.value = localList
        }
    }

    suspend fun deleteBookmark(recipeId: Int) {
        withContext(Dispatchers.IO) {
            repository.deleteRecipeById(recipeId)
            repository.deleteRecipeIngredients(recipeId)
            val localList = _bookmarkState.value.toMutableList()
            localList.removeIf {
                it.id == recipeId
            }
            _bookmarkState.value = localList
        }
    }

    companion object {
        const val PREVIOUS_SEARCH_KEY = "PREVIOUS_SEARCH_KEY"
    }
}