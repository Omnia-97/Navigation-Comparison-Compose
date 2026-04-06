package com.example.navigationcomparisoncompose.nav3.screens

import androidx.compose.runtime.Composable
import com.example.navigationcomparisoncompose.Screens
import com.example.navigationcomparisoncompose.nav3.Nav3Manager
import com.example.navigationcomparisoncompose.screenContent.ScreenAContent

@Composable
fun Nav3ScreenA(backStack: MutableList<Screens>) {
    with(Nav3Manager) {
        ScreenAContent(
            onGoToB = { backStack.navigateTo(Screens.ScreenB(message = "Hello from A")) }
        )
    }
}