package com.example.navigationcomparisoncompose.nav3.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.navigationcomparisoncompose.Screens
import com.example.navigationcomparisoncompose.nav3.Nav3Manager
import com.example.navigationcomparisoncompose.nav3.PayloadViewModel
import com.example.navigationcomparisoncompose.screenContent.ScreenBContent

@Composable
fun Nav3ScreenB(
    backStack: MutableList<Screens>,
    message: String,
    vm: PayloadViewModel
) {
    val payload by vm.payload.collectAsStateWithLifecycle()
    val resultFromC = payload["result_from_c"] ?: ""

    with(Nav3Manager) {
        ScreenBContent(
            message = message,
            resultFromC = resultFromC,
            onGoToC = { backStack.navigateTo(Screens.ScreenC(value = 42)) },
            onBack = { backStack.navigateTo(Screens.Back()) },
            onBackToA = { backStack.navigateTo(Screens.BackTo(Screens.ScreenA)) },
            onRootA = { backStack.navigateTo(Screens.NavigateToRoot(Screens.ScreenA)) },
        )
    }
}