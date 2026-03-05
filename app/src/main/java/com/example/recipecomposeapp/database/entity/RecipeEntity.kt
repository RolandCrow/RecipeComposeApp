package com.example.recipecomposeapp.database.entity

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "id")
    val id: Int,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "image")
    val image: String?,
    @ColumnInfo(name = "summary")
    val summary: String = "",
    @ColumnInfo(name = "instructions")
    val instructions: String? = "",
    @ColumnInfo(name = "sourceUrl")
    val sourceUrl: String = "",
    @ColumnInfo(name = "preparationMinutes")
    val preparationMinutes: Int = 0,
    @ColumnInfo(name = "cookingMinutes")
    val cookingMinutes: Int = 0,
    @ColumnInfo(name = "readyInMinutes")
    val readyInMinutes: Int = 0,
    @ColumnInfo(name = "servings")
    val servings: Int = 0
): Parcelable
