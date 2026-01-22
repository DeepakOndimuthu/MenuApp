package com.example.menuapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.menuapp.screens.common.SimpleScreen
import com.example.menuapp.screens.details.DetailScreen
import com.example.menuapp.screens.home.HomeScreen

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        composable(Screen.Detail.route) {
            val id = it.arguments?.getString("id") ?: ""
            DetailScreen(id)
        }

        composable("profile") {
            SimpleScreen("Profile")
        }

        composable("settings") {
            SimpleScreen("Settings")
        }
    }
}
