package com.example.menuapp.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Detail : Screen("detail/{id}") {
        fun passId(id: Int) = "detail/$id"
    }
}
