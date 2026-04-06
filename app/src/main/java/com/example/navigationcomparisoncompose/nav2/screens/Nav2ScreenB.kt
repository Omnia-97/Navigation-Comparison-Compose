package com.example.navigationcomparisoncompose.nav2.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.navigationcomparisoncompose.Screens
import com.example.navigationcomparisoncompose.nav2.Nav2Manager
import com.example.navigationcomparisoncompose.screenContent.ScreenBContent

@Composable
fun Nav2ScreenB(navController: NavController, message: String) {
    val result by navController.currentBackStackEntry!!
        .savedStateHandle
        .getStateFlow("result_from_c", "")
        .collectAsStateWithLifecycle()

    with(Nav2Manager) {
        ScreenBContent(
            message = message,
            resultFromC = result,
            onGoToC = { navController.navigateTo(Screens.ScreenC(value = 42)) },
            onBack = { navController.navigateTo(Screens.Back()) },
            onBackToA = { navController.navigateTo(Screens.BackTo(screen = Screens.ScreenA)) },
            onRootA = { navController.navigateTo(Screens.NavigateToRoot(Screens.ScreenA)) },
        )
    }
}