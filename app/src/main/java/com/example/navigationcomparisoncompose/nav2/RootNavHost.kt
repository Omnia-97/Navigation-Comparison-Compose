package com.example.navigationcomparisoncompose.nav2

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.navigationcomparisoncompose.Screens
import com.example.navigationcomparisoncompose.nav2.screens.Nav2ScreenA
import com.example.navigationcomparisoncompose.nav2.screens.Nav2ScreenB
import com.example.navigationcomparisoncompose.nav2.screens.Nav2ScreenC

@Composable
fun Nav2Root() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.ScreenA
    ) {
        composable<Screens.ScreenA> {
            Nav2ScreenA(navController)
        }
        composable<Screens.ScreenB> { entry ->
            val screen = entry.toRoute<Screens.ScreenB>()
            Nav2ScreenB(navController, screen.message)
        }
        composable<Screens.ScreenC> { entry ->
            val screen = entry.toRoute<Screens.ScreenC>()
            Nav2ScreenC(navController, screen.value)
        }
    }
}