package com.example.navigationcomparisoncompose.nav2.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.navigationcomparisoncompose.Screens
import com.example.navigationcomparisoncompose.nav2.Nav2Manager
import com.example.navigationcomparisoncompose.screenContent.ScreenCContent

@Composable
fun Nav2ScreenC(navController: NavController, value: Int) {
    with(Nav2Manager) {
        ScreenCContent(
            value = value,
            onBack = {
                navController.navigateTo(
                    Screens.Back(payload = mapOf("result_from_c" to "C said hi! value=$value"))
                )
            },
            onBackToA = {
                navController.navigateTo(
                    Screens.BackTo(
                        screen = Screens.ScreenA,
                        exclusive = false,
                        payload = mapOf("result_from_c" to "jumped to A")
                    )
                )
            }
        )
    }
}