package com.example.navigationcomparisoncompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.navigationcomparisoncompose.nav2.Nav2Root
import com.example.navigationcomparisoncompose.nav3.Nav3Root
import com.example.navigationcomparisoncompose.ui.theme.NavigationComparisonComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NavigationComparisonComposeTheme {
                val useNav3 = true

                if (useNav3) Nav3Root() else Nav2Root()
            }
        }
    }
}