package com.example.navigationcomparisoncompose

import kotlinx.serialization.Serializable

sealed interface Screens {
    @Serializable
    data object ScreenA : Screens

    @Serializable
    data class ScreenB(val message: String = "") : Screens

    @Serializable
    data class ScreenC(val value: Int = 0) : Screens

    @Serializable
    data class Back(val payload: Map<String, String>? = null) : Screens
    @Serializable
    data class BackTo(
        val screen: Screens,
        val exclusive: Boolean = false,
        val payload: Map<String, String>? = null
    ) : Screens

    @Serializable
    data class NavigateToRoot(val screen: Screens) : Screens
}