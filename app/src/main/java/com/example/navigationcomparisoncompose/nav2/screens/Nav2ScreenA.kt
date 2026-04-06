package com.example.navigationcomparisoncompose.nav2.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.navigationcomparisoncompose.Screens
import com.example.navigationcomparisoncompose.nav2.Nav2Manager
import com.example.navigationcomparisoncompose.screenContent.ScreenAContent

@Composable
fun Nav2ScreenA(navController: NavController) {
    with(Nav2Manager) {
        ScreenAContent(
            onGoToB = { navController.navigateTo(Screens.ScreenB(message = "Hello from A")) },
        )
    }
}