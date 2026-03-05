package com.example.recipecomposeapp.screens

import android.util.Log
import android.widget.TextView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.text.HtmlCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import coil.compose.AsyncImagePainter
import com.example.recipecomposeapp.LocalNavigationProvider
import com.example.recipecomposeapp.LocalPrefsProvider
import com.example.recipecomposeapp.LocalRepositoryProvider
import com.example.recipecomposeapp.R
import com.example.recipecomposeapp.data.model.RecipeInformationResponse
import com.example.recipecomposeapp.screens.recipes.buildRecipeImageBuilder
import com.example.recipecomposeapp.ui.theme.HeadlineSmall
import com.example.recipecomposeapp.ui.theme.lighterBlue
import com.example.recipecomposeapp.viewmodels.RecipeViewModel
import com.example.recipecomposeapp.viewmodels.viewModelFactory
import kotlinx.coroutines.launch

const val CURRENT_INDEX_KEY = "CURRENT_INDEX_KEY"

@Composable
fun RecipeDetails(
    recipeId: Int? = null,
    databaseRecipeId: Int? = null
) {
    val scope = rememberCoroutineScope()
    val prefs = LocalPrefsProvider.current
    val repository = LocalRepositoryProvider.current
    val viewModel: RecipeViewModel = viewModel(factory = viewModelFactory {
        RecipeViewModel(prefs, repository)
    })
    val recipeState = remember { mutableStateOf<RecipeInformationResponse?>(null) }
    val navController = LocalNavigationProvider.current

    if(recipeId != null) {
        LaunchedEffect(Unit) {
            scope.launch {
                viewModel.recipeState.collect { state->
                    recipeState.value = state
                }
            }
            scope.launch {
                viewModel.queryRecipe(recipeId)
            }
        }
    } else if(databaseRecipeId !=null ) {
        LaunchedEffect(Unit) {
            scope.launch {
                viewModel.recipeState.collect { state ->
                    recipeState.value = state
                }
            }
            scope.launch {
                viewModel.getBookmark(databaseRecipeId)
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        if(recipeState.value != null) {
            recipeState.value?.let { recipe ->
                Box(
                    modifier = Modifier.height(200.dp)
                ) {
                    if(recipe.image != null) {
                        AsyncImage(
                            modifier = Modifier.fillMaxWidth(),
                            model = buildRecipeImageBuilder(recipe.image),
                            contentScale = ContentScale.FillWidth,
                            onState = { state ->
                                if(state is AsyncImagePainter.State.Error) {
                                    Log.e(
                                        state.result.throwable.toString(),
                                        "Problems loading image ${recipe.image}"
                                    )
                                }
                            },
                            contentDescription = null
                        )
                    }
                    TitleRow(
                        modifier = Modifier.align(Alignment.BottomStart),
                        navController,
                        viewModel,
                        recipe,
                        databaseRecipeId != null
                    )
                }
                Description(description = recipe.summary)
            }
        }
    }
}

@Composable
fun TitleRow(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    viewModel: RecipeViewModel,
    recipe: RecipeInformationResponse,
    isBookmark: Boolean
) {
    val scope = rememberCoroutineScope()
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(lighterBlue)
    ) {
        IconButton(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                tint = Color.Black,
                contentDescription = "Go back"
            )
        }
        Text(
            modifier = Modifier.align(Alignment.CenterVertically),
            text = recipe.title,
            style = HeadlineSmall.copy(color = Color.Black)
        )
        Spacer(modifier = Modifier.weight(1f))
        IconButton(
            onClick = {
                scope.launch {
                    if(isBookmark) {
                        viewModel.deleteBookmark(recipe.id)
                    } else {
                        viewModel.bookmarkRecipe(recipe)
                    }
                }
                navController.popBackStack()
            }
        ) {
            val imageVector = ImageVector.vectorResource(if(isBookmark) {
                R.drawable.icon_bookmark_filled
            } else{
                R.drawable.icon_bookmark
            })

            Icon(
                imageVector = imageVector,
                tint = Color.Black,
                contentDescription = null
            )
        }
    }
}

@Composable
fun Description(
    modifier: Modifier = Modifier,
    description: String
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = modifier.padding(8.dp)
            .fillMaxSize(1f),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        AndroidView(
            modifier = modifier.padding(16.dp),
            factory = {
                TextView(it)
            },
            update = {
                it.text = HtmlCompat.fromHtml(description,0)
            }
        )
    }
}
