package com.example.aptiace.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aptiace.presentation.feature.home.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
object PracticeRoute

@Serializable
object LearnRoute

@Serializable
object MockTestRoute

@Serializable
object ExamSelectionRoute

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ExamSelectionRoute) {
        composable<ExamSelectionRoute> {
            com.example.aptiace.presentation.feature.exam.ExamSelectionScreen(
                onExamSelected = { examId ->
                    // Normally save this to DataStore, then navigate
                    navController.navigate(HomeRoute) {
                        popUpTo(ExamSelectionRoute) { inclusive = true }
                    }
                }
            )
        }
        composable<HomeRoute> {
            HomeScreen(
                onTopicSelected = { topicId -> 
                    navController.navigate(LearnRoute) 
                }
            )
        }
        composable<PracticeRoute> {
            // TODO: PracticeScreen
        }
        composable<LearnRoute> {
            com.example.aptiace.presentation.feature.learn.LearnScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable<MockTestRoute> {
            // TODO: MockTestScreen
        }
    }
}
