package com.example.aptiace.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aptiace.ui.screens.home.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
object PracticeRoute

@Serializable
object LearnRoute

@Serializable
object MockTestRoute

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = HomeRoute) {
        composable<HomeRoute> {
            HomeScreen(
                onNavigateToPractice = { navController.navigate(PracticeRoute) },
                onNavigateToLearn = { navController.navigate(LearnRoute) },
                onNavigateToMockTest = { navController.navigate(MockTestRoute) }
            )
        }
        // Additional routes will be added here
        composable<PracticeRoute> {
            // TODO: PracticeScreen
        }
        composable<LearnRoute> {
            // TODO: LearnScreen
        }
        composable<MockTestRoute> {
            // TODO: MockTestScreen
        }
    }
}
