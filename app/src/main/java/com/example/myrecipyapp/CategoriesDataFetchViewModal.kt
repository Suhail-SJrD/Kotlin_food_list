package com.example.myrecipyapp

import android.util.Log
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.GsonBuilder
import kotlinx.coroutines.launch

class CategoriesDataFetchViewModal : ViewModel() {

    private val _fetchData = mutableStateOf<CategoriesList?>(null);

    val fetchData: State<CategoriesList?> = _fetchData

    init {
        fetchCategoriesData()
    }

    fun fetchCategoriesData() {
        viewModelScope.launch {
            try {

                val response = retrofitResponse.getCategories()

//                val prettyJson = GsonBuilder()
//                    .setPrettyPrinting()
//                    .create()
//                    .toJson(response)
//
//                Log.d("API", prettyJson)

                _fetchData.value = response
            } catch (E: Exception) {
                Log.e("API", "ERROR : ${E.message}")
            }

        }
    }

//    @Composable
//    fun showAUi(){
//        Text("Hai bro this is what the response looks like in console see it")
//    }


}