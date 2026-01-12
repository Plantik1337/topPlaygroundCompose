package com.example.topplaygroundcompose.ui.app

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.topplaygroundcompose.ui.matchdetail.MatchDetailScreen
import com.example.topplaygroundcompose.ui.matchdetail.MatchDetailViewModel
import com.example.topplaygroundcompose.ui.publicmatches.PublicMatchesScreen
import com.example.topplaygroundcompose.ui.publicmatches.PublicMatchesViewModel
import com.example.topplaygroundcompose.ui.savedmatches.SavedMatchesScreen
import com.example.topplaygroundcompose.ui.savedmatches.SavedMatchesViewModel

private object Destinations {
    const val PublicMatches = "public_matches"
    const val MatchDetail = "match_detail"
    const val SavedMatches = "saved_matches"
    const val MatchIdArg = "matchId"

    fun matchDetailRoute(matchId: Long) = "$MatchDetail/$matchId"
}

@Composable
fun TopPlaygroundApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destinations.PublicMatches
    ) {
        composable(Destinations.PublicMatches) {
            val viewModel: PublicMatchesViewModel = hiltViewModel()
            val uiState = viewModel.uiState.collectAsStateWithLifecycle()

            PublicMatchesScreen(
                state = uiState.value,
                onRetry = { viewModel.refresh() },
                onMatchSelected = { matchId ->
                    navController.navigate(Destinations.matchDetailRoute(matchId)) {
                        launchSingleTop = true
                    }
                },
                onSavedClick = {
                    navController.navigate(Destinations.SavedMatches) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(
            route = "${Destinations.MatchDetail}/{${Destinations.MatchIdArg}}",
            arguments = listOf(
                navArgument(Destinations.MatchIdArg) {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val matchId = backStackEntry.arguments?.getLong(Destinations.MatchIdArg) ?: return@composable
            val viewModel: MatchDetailViewModel = hiltViewModel()
            val uiState = viewModel.uiState.collectAsStateWithLifecycle()
            val isSaved = viewModel.isSaved.collectAsStateWithLifecycle()

            MatchDetailScreen(
                state = uiState.value,
                isSaved = isSaved.value,
                onBack = { navController.popBackStack() },
                onRefresh = { viewModel.refresh() },
                onToggleSave = { viewModel.toggleSave() }
            )
        }

        composable(Destinations.SavedMatches) {
            val viewModel: SavedMatchesViewModel = hiltViewModel()
            val uiState = viewModel.uiState.collectAsStateWithLifecycle()

            SavedMatchesScreen(
                state = uiState.value,
                onBack = { navController.popBackStack() },
                onMatchSelected = { matchId ->
                    navController.popBackStack()
                    navController.navigate(Destinations.matchDetailRoute(matchId)) {
                        launchSingleTop = true
                    }
                },
                onDelete = { matchId -> viewModel.delete(matchId) }
            )
        }
    }
}

