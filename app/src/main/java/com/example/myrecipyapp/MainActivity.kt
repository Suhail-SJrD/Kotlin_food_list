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
import androidx.compose.material3.Button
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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.example.myrecipyapp.ui.theme.MyRecipyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
//            val viewModel: CategoriesDataFetchViewModal = viewModel()
//            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            App()
//            }
        }
    }
}

@Composable
fun App() {
    val navController = rememberNavController()

    val navHostFragment = rememberNavController()
    NavHost(navController = navController, startDestination = "showUi") {

        composable("showUi") {
            ShowAUi {
                navController.navigate("second")
            }
        }
        composable("second") {
            secondUi {
                navController.navigate("showUi")
            }
        }

    }
}

@Composable
fun ShowAUi(navigteToFirstScreen: () -> Unit) {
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
                Button(onClick = { navigteToFirstScreen() }) {
                    Text(text = "click Me")
                }
            }
        }
    }


}