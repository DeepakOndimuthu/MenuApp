package com.example.menuapp.util

import com.example.menuapp.data.model.MenuItem

sealed class ResultState {
    object Loading : ResultState()
    data class Success(val data: List<MenuItem>) : ResultState()
    data class Error(val message: String) : ResultState()
}
