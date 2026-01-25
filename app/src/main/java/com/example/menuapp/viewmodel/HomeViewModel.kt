package com.example.menuapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.menuapp.data.repository.MenuRepository
import com.example.menuapp.util.ResultState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MenuRepository
) : ViewModel() {

    var uiState by mutableStateOf<ResultState>(ResultState.Loading)
        private set

    init {
        loadMenu()
    }

    private fun loadMenu() {
        viewModelScope.launch {
            try {
                uiState = ResultState.Success(repository.getMenuItems())
            } catch (e: Exception) {
                uiState = ResultState.Error(e.message ?: "Network error")
            }
        }
    }
}