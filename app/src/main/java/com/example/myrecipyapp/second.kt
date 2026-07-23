package com.example.myrecipyapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun secondUi(category: Categories?, navigation: () -> Unit) {
    Column {
        Text(text = "Category: ${category?.strCategory ?: "Unknown"}", modifier = Modifier.clickable(true) {
            navigation()
        })
        Text(text = category?.strCategoryDescription ?: "")
    }
}
