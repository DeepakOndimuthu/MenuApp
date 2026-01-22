package com.example.menuapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.menuapp.data.remote.MenuApi
import com.example.menuapp.data.repository.MenuRepository
import com.example.menuapp.util.DetailUiState
import kotlinx.coroutines.launch

class DetailViewModel(
    private val repository: MenuRepository = MenuRepository(MenuApi())
) : ViewModel() {

    var uiState by mutableStateOf<DetailUiState>(DetailUiState.Loading)
        private set

    fun loadItem(id: Int) {
        viewModelScope.launch {
            try {
                val item = repository.getMenuItemById(id)
                if (item != null) {
                    uiState = DetailUiState.Success(item)
                } else {
                    uiState = DetailUiState.Error("Item not found")
                }
            } catch (e: Exception) {
                uiState = DetailUiState.Error("Something went wrong")
            }
        }
    }
}
