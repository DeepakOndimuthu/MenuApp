package com.example.menuapp.util

import com.example.menuapp.data.model.MenuItem

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val item: MenuItem) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}