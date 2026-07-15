package com.example.myrecipyapp

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun secondUi (navigationArg: ()-> Unit){
    Text(text = "this is second screen")
}