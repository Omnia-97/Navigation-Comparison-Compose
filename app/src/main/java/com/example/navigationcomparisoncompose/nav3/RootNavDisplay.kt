package com.example.navigationcomparisoncompose.nav3

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.navigationcomparisoncompose.Screens
import com.example.navigationcomparisoncompose.nav3.screens.Nav3ScreenA
import com.example.navigationcomparisoncompose.nav3.screens.Nav3ScreenB
import com.example.navigationcomparisoncompose.nav3.screens.Nav3ScreenC

@Composable
fun Nav3Root() {
    val backStack = remember { mutableStateListOf<Screens>(Screens.ScreenA) }
    val payloadVm: PayloadViewModel = viewModel()

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Screens.ScreenA> { Nav3ScreenA(backStack) }
            entry<Screens.ScreenB> { key -> Nav3ScreenB(backStack, key.message, payloadVm) }
            entry<Screens.ScreenC> { key -> Nav3ScreenC(backStack, key.value, payloadVm) }
        }
    )
}