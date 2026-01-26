package com.example.menuapp.screens.common

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.menuapp.navigation.NavGraph
import com.example.menuapp.screens.drawer.DrawerContent
import com.example.menuapp.util.limitToWords
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent { route ->
                scope.launch { drawerState.close() }
                navController.navigate(route)
            }
        }
    ) {

        // Observe current route
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        val isDetailScreen = currentRoute?.startsWith("detail") == true

        val title =
            navBackStackEntry
                ?.savedStateHandle
                ?.get<String>("title")

        Scaffold(
            topBar = {
                AppTopBar(
                    title = if (isDetailScreen) {
                        title?.let { limitToWords(it, 3) } ?: "Details"
                    } else {
                        "Menu App"
                    },
                    showBack = isDetailScreen,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    }
                )
            }
        ) { padding ->
            Box(Modifier.padding(padding)) {
                NavGraph(navController)
            }
        }
    }
}
