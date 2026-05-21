package com.example.cocktailapp.presentation.navigation

sealed class Screen(val route: String) {
    data object Home   : Screen("home")
    data object Detail : Screen("detail/{cocktailId}") {
        fun createRoute(id: String) = "detail/$id"
    }
}