package com.example.menuapp.data.remote

import com.example.menuapp.data.model.MenuItem
import retrofit2.http.GET

interface ApiService {
    @GET("products?limit=5")
    suspend fun getMenuList(): List<MenuItem>
}