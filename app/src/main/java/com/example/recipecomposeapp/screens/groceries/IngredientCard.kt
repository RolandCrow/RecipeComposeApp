package com.example.recipecomposeapp.screens.groceries

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.recipecomposeapp.data.model.Ingredient
import com.example.recipecomposeapp.ui.theme.BodyLarge
import com.example.recipecomposeapp.ui.theme.iconBackgroundColor
import com.example.recipecomposeapp.viewmodels.GroceryListViewModel

@Composable
fun IngredientCard(
    modifier: Modifier = Modifier,
    viewModel: GroceryListViewModel,
    ingredient: Ingredient,
    index: Int,
    isEven: Boolean,
    showCheckbox: Boolean
) {
    val cardColor = if(isEven) {
        CardDefaults.cardColors(containerColor = iconBackgroundColor)
    } else {
        CardDefaults.cardColors(containerColor = Color.White)
    }
    val border = if(isEven) {
        BorderStroke(width = 1.dp, Color.Black)
    } else {
        null
    }
    val groceriesUIState by viewModel.groceryUIState.collectAsState()
    val checkBoxStates = groceriesUIState.checkBoxes
    val checked = checkBoxStates[index]

    Card(
        colors = cardColor,
        border = border,
        modifier = modifier.padding(horizontal = 16.dp).fillMaxWidth()
    ) {
        val style = if(checked) {
            SpanStyle(textDecoration = TextDecoration.LineThrough)
        } else {
            SpanStyle()
        }
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = AnnotatedString(ingredient.name, spanStyle = style),
                style = BodyLarge,
                color = Color.Black,
                modifier = Modifier.padding(16.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            if(showCheckbox) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = {
                        val updateList = checkBoxStates.toMutableList()
                        updateList[index] = it
                        viewModel.updateCheckList(updateList)
                    }
                )
            }
        }
    }
}