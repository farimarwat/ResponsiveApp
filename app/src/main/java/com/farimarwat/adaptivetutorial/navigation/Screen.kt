package com.farimarwat.adaptivetutorial.navigation

sealed class Screen {
    object ListScreen : Screen()
    object DetailScreen : Screen()
}