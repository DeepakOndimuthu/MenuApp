package com.example.menuapp.data.model

import com.google.gson.annotations.SerializedName

data class MenuItem(
    val id: Int,
    val title: String,
    val description: String,
    @SerializedName("image") //maps JSON field
    val imageUrl: String
)