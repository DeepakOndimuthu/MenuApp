package com.example.menuapp.data.repository

import com.example.menuapp.data.model.MenuItem
import com.example.menuapp.data.remote.ApiService

class MenuRepository(
    private val api: ApiService
) {
    suspend fun getMenuItems() = api.getMenuList()

    suspend fun getMenuItemById(id: Int): MenuItem? {
        return api.getMenuList().find { it.id == id }
    }
}