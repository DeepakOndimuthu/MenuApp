package com.example.menuapp.screens.details

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.menuapp.util.DetailUiState
import com.example.menuapp.viewmodel.DetailViewModel

@Composable
fun DetailScreen(itemId: String) {

    val viewModel = remember { DetailViewModel() }

    LaunchedEffect(Unit) {
        viewModel.loadItem(itemId.toInt())
    }

    when (val state = viewModel.uiState) {

        is DetailUiState.Loading -> {
            Text(
                text = "Loading...",
                modifier = Modifier.padding(16.dp)
            )
        }

        is DetailUiState.Success -> {
            DetailContent(state.item)
        }

        is DetailUiState.Error -> {
            Text(
                text = state.message,
                modifier = Modifier.padding(16.dp),
                color = Color.Red
            )
        }
    }
}
