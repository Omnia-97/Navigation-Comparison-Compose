package com.example.navigationcomparisoncompose.nav3

import com.example.navigationcomparisoncompose.Screens

object Nav3Manager {

    fun MutableList<Screens>.navigateTo(screen: Screens) {
        when (screen) {

            is Screens.Back -> {
                removeLastOrNull()
            }

            is Screens.BackTo -> {
                val targetClass = screen.screen::class
                val idx = indexOfLast { it::class == targetClass }
                if (idx != -1) {
                    val removeFrom = if (screen.exclusive) idx else idx + 1
                    subList(removeFrom, size).clear()
                } else {
                    removeLastOrNull()
                }
            }

            is Screens.NavigateToRoot -> {
                clear()
                add(screen.screen)
            }

            else -> add(screen)
        }
    }
}