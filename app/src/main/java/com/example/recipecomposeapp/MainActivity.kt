package com.example.recipecomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipecomposeapp.data.Prefs
import com.example.recipecomposeapp.repository.RecipeRepository
import com.example.recipecomposeapp.screens.MainScreen
import com.example.recipecomposeapp.screens.RecipeDetails
import com.example.recipecomposeapp.ui.theme.RecipeComposeAppTheme

val LocalNavigationProvider = compositionLocalOf<NavHostController> {error("No Navigation")}

val LocalRepositoryProvider = compositionLocalOf<RecipeRepository> { error("Error repository provided") }

val LocalPrefsProvider = compositionLocalOf<Prefs> {error("No Prefs provided")  }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeComposeAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    CompositionLocalProvider(
                        LocalNavigationProvider provides navController,
                        LocalPrefsProvider provides (application as RecipeApp).prefs,
                        LocalRepositoryProvider provides (application as RecipeApp).repository
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = "main"
                        ) {
                            composable("main") { MainScreen() }
                            composable(
                                "details/{recipeId}",
                                arguments = listOf(navArgument("recipeId") {
                                    type = NavType.IntType
                                })
                            ) { backStackEntry ->
                                RecipeDetails(
                                    recipeId = backStackEntry.arguments?.getInt("recipeId") ?: 0
                                )
                            }
                            composable(
                                "bookmarks/{recipeId}",
                                arguments = listOf(navArgument("recipeId"){
                                    type = NavType.IntType
                                })
                            ) {backStackEntry ->
                                RecipeDetails(
                                    databaseRecipeId = backStackEntry.arguments?.getInt("recipeId") ?: 0
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
