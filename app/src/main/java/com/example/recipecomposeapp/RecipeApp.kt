package com.example.recipecomposeapp

import android.app.Application
import androidx.room.Room
import com.example.recipecomposeapp.data.Prefs
import com.example.recipecomposeapp.database.RecipeDatabase
import com.example.recipecomposeapp.repository.RecipeRepository

class RecipeApp: Application() {
    lateinit var prefs: Prefs
    lateinit var repository: RecipeRepository

    override fun onCreate() {
        super.onCreate()
        prefs = Prefs(this)
        repository = RecipeRepository(
            Room.databaseBuilder(
                this,
                RecipeDatabase::class.java,
                "Recipes"
            ).build()
        )
    }
}