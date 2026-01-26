package com.example.menuapp.screens.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.menuapp.navigation.Screen
import com.example.menuapp.util.ResultState
import com.example.menuapp.viewmodel.HomeViewModel

@Composable
fun HomeScreen(navController: NavController) {

    val viewModel: HomeViewModel = hiltViewModel()

    when (val state = viewModel.uiState) {

        is ResultState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is ResultState.Success -> {
            LazyColumn {
                items(state.data) { item ->
                    MenuItemCard(item) {
                        navController.navigate(Screen.Detail.passId(item.id))
                        navController.currentBackStackEntry
                            ?.savedStateHandle
                            ?.set("title", item.title)
                    }
                }
            }
        }

        is ResultState.Error -> {
            Text(
                text = state.message,
                color = Color.Red,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

