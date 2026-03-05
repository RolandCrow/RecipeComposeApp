package com.example.recipecomposeapp.database.entity

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "ingredients")
data class IngredientEntity(
    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = "id")
    val id: Int,
    @ColumnInfo("recipeId")
    val recipeId: Int?,
    @ColumnInfo("name")
    val name: String,
    @ColumnInfo("aisle")
    val aisle: String = "",
    @ColumnInfo("image")
    val image: String? = "",
    @ColumnInfo("original")
    val original: String = "",
    @ColumnInfo("amount")
    val amount: Double = 0.0,
    @ColumnInfo("unit")
    val unit: String = ""
): Parcelable
