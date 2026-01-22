package com.example.menuapp.data.remote

import com.example.menuapp.data.model.MenuItem

interface ApiService {
    suspend fun getMenuList(): List<MenuItem>
}