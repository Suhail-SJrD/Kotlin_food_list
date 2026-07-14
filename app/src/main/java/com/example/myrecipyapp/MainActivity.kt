package com.example.myrecipyapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.myrecipyapp.ui.theme.MyRecipyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
//            val viewModel: CategoriesDataFetchViewModal = viewModel()
//            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            ShowAUi()
//            }
        }
    }
}

@Composable
fun ShowAUi() {
    val viewModel: CategoriesDataFetchViewModal = viewModel()

    val response = viewModel.fetchData.value?.categories ?: emptyList()

//    items(categories)

    Log.d("response ", response.toString())

    LazyVerticalGrid(GridCells.Fixed(2)) {
        items(response) { data ->
            Column() {
                Image(
                    painter = rememberAsyncImagePainter(data.strCategoryThumb),
                    contentDescription = null,
                    modifier = Modifier.size(150.dp)
                )
                Text(
                    text = data.strCategory,
                    color = Color.DarkGray,
                    style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 5.em)
                )
            }
        }
    }


}