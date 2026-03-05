package com.example.recipecomposeapp.screens.widgets


import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.example.recipecomposeapp.data.model.BottomItem

@Composable
fun BottomBar(bottomItems: List<BottomItem>) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primary
    ) {
        bottomItems.forEach { item->
            NavigationBarItem(
                selected = item.selected,
                onClick = item.onClick,
                label = {
                    Text(
                        text = item.icon.contextText,
                        style = TextStyle(
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 12.sp
                        )
                    )
                },
                icon = {
                    Icon(
                        item.icon.icon,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        contentDescription = item.icon.contextText
                    )
                }
            )
        }
    }
}