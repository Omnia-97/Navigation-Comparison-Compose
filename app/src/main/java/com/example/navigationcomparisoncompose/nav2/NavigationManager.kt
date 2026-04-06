package com.example.navigationcomparisoncompose.nav2

import android.annotation.SuppressLint
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import com.example.navigationcomparisoncompose.Screens

object Nav2Manager {
    @SuppressLint("RestrictedApi")

    fun NavController.navigateTo(screen: Screens) {
        when (screen) {

            is Screens.Back -> {
                screen.payload?.forEach { (k, v) ->
                    previousBackStackEntry?.savedStateHandle?.set(k, v)
                }
                popBackStack()
            }

            is Screens.BackTo -> {
                val targetClass = screen.screen::class
                val entry = currentBackStack.value.findLast {
                    it.destination.hasRoute(targetClass)
                }
                if (entry != null) {
                    screen.payload?.forEach { (k, v) ->
                        entry.savedStateHandle[k] = v
                    }
                    popBackStack(entry.destination.id, inclusive = screen.exclusive)
                } else {
                    popBackStack()
                }
            }

            is Screens.NavigateToRoot -> {
                navigate(screen.screen) {
                    popUpTo(0) { inclusive = true }
                    launchSingleTop = true
                }
            }

            else -> navigate(screen)
        }
    }
}