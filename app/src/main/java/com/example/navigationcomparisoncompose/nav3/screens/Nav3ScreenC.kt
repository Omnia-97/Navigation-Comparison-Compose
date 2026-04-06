package com.example.navigationcomparisoncompose.nav3.screens

import androidx.compose.runtime.Composable
import com.example.navigationcomparisoncompose.Screens
import com.example.navigationcomparisoncompose.nav3.Nav3Manager
import com.example.navigationcomparisoncompose.nav3.PayloadViewModel
import com.example.navigationcomparisoncompose.screenContent.ScreenCContent

@Composable
fun Nav3ScreenC(
    backStack: MutableList<Screens>,
    value: Int,
    vm: PayloadViewModel
) {
    with(Nav3Manager) {
        ScreenCContent(
            value = value,
            onBack = {
                vm.set("result_from_c", "C said hi! value=$value")
                backStack.navigateTo(Screens.Back())
            },
            onBackToA = {
                vm.set("result_from_c", "jumped to A")
                backStack.navigateTo(Screens.BackTo(Screens.ScreenA, exclusive = false))
            }
        )
    }
}