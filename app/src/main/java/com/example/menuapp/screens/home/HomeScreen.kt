package com.example.menuapp.screens.home

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import com.example.menuapp.navigation.Screen
import com.example.menuapp.util.ResultState
import com.example.menuapp.viewmodel.HomeViewModel

@Composable
fun HomeScreen(navController: NavController) {

    val viewModel = remember { HomeViewModel() }

    when (val state = viewModel.uiState) {

        is ResultState.Loading -> {
            Text("Loading...")
        }

        is ResultState.Success -> {
            LazyColumn {
                items(state.data) { item ->
                    MenuItemCard(item) {
                        navController.navigate(Screen.Detail.passId(item.id))
                    }
                }
            }
        }

        is ResultState.Error -> {
            Text(state.message)
        }
    }
}
