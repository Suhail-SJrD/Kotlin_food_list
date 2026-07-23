package com.example.myrecipyapp

import kotlinx.serialization.Serializable

@Serializable
data class Categories (
    val idCategory : String,
    val strCategory : String,
    val strCategoryThumb : String,
    val strCategoryDescription : String
)

@Serializable
data class CategoriesList(val categories: List<Categories>)

//"idCategory": "1",
//"strCategory": "Beef",
//"strCategoryThumb": "https://www.themealdb.com/images/category/beef.png",
//"strCategoryDescription": "Beef