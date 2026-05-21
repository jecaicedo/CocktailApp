package com.example.cocktailapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cocktailapp.presentation.detail.DetailScreen
import com.example.cocktailapp.presentation.home.HomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Home.route) {

        composable(Screen.Home.route) {
            HomeScreen(
                onCocktailClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                }
            )
        }

        composable(
            route     = Screen.Detail.route,
            arguments = listOf(navArgument("cocktailId") { type = NavType.StringType })
        ) { backStack ->
            val id = backStack.arguments?.getString("cocktailId") ?: return@composable
            DetailScreen(
                cocktailId  = id,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}