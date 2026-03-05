package com.example.recipecomposeapp.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.example.recipecomposeapp.LocalPrefsProvider
import com.example.recipecomposeapp.R
import com.example.recipecomposeapp.data.model.BottomItem
import com.example.recipecomposeapp.data.model.IconInfo
import com.example.recipecomposeapp.screens.groceries.GroceryList
import com.example.recipecomposeapp.screens.recipes.RecipeList
import com.example.recipecomposeapp.screens.widgets.CreateScaffold
import kotlinx.coroutines.launch

@Composable
fun MainScreen() {
    val selectedIndex = remember {
        mutableIntStateOf(0)
    }
    val prefs = LocalPrefsProvider.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {
            val currentIndex = prefs.getInt(CURRENT_INDEX_KEY)
            if(currentIndex != null) {
                selectedIndex.intValue = currentIndex
            }
        }
    }

    CreateScaffold(
        bottomBarList = listOf(
            BottomItem(
                selected = selectedIndex.intValue == 0,
                icon = IconInfo(ImageVector.vectorResource(
                    R.drawable.icon_recipe,
                ),"Recipes"),
                onClick = {
                    selectedIndex.intValue = 0
                    scope.launch {
                        prefs.saveInt(CURRENT_INDEX_KEY,0)
                    }
                }
            ),
            BottomItem(
                selected = selectedIndex.intValue == 1,
                icon = IconInfo(
                    ImageVector.vectorResource(R.drawable.shopping_cart),
                    contextText = "Groceries"
                ),
                onClick = {
                    selectedIndex.intValue = 1
                    scope.launch {
                        prefs.saveInt(CURRENT_INDEX_KEY,1)
                    }
                }
            )
        ),
        content = { padding ->
            Box(
                modifier = Modifier.padding(padding)
            ) {
                when(selectedIndex.intValue) {
                    0 -> RecipeList()
                    1 -> GroceryList()
                }
            }
        }
    )
}