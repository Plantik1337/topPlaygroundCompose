package com.example.topplaygroundcompose.presentation.navigation

import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.topplaygroundcompose.presentation.saved.SavedSongsScreen
import com.example.topplaygroundcompose.presentation.search.SearchScreen

sealed class Screen(val route: String) {
    object Search : Screen("search")
    object Saved : Screen("saved")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Search.route,
        modifier = modifier
    ) {
        composable(Screen.Search.route) {
            SearchScreen(
                onNavigateToSaved = {
                    navController.navigate(Screen.Saved.route) {
                        popUpTo(Screen.Search.route) { inclusive = false }
                    }
                }
            )
        }
        
        composable(Screen.Saved.route) {
            SavedSongsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

