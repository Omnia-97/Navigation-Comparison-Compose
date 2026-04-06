package com.example.navigationcomparisoncompose.screenContent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScreenAContent(onGoToB: () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp), verticalArrangement = Arrangement.Center
    ) {
        Text("Screen A", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onGoToB) { Text("Go to B") }
    }
}

@Composable
fun ScreenBContent(
    message: String,
    resultFromC: String,
    onGoToC: () -> Unit,
    onBack: () -> Unit,
    onBackToA: () -> Unit,
    onRootA: () -> Unit,
) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp), verticalArrangement = Arrangement.Center
    ) {
        Text("Screen B", style = MaterialTheme.typography.headlineLarge)
        Text("Message: $message", style = MaterialTheme.typography.bodyMedium)
        if (resultFromC.isNotEmpty())
            Text("From C: $resultFromC", color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onGoToC) { Text("Go to C") }
        OutlinedButton(onClick = onBack) { Text("Back") }
        OutlinedButton(onClick = onBackToA) { Text("BackTo A") }
        OutlinedButton(onClick = onRootA) { Text("NavigateToRoot(A)") }
    }
}

@Composable
fun ScreenCContent(value: Int, onBack: () -> Unit, onBackToA: () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp), verticalArrangement = Arrangement.Center
    ) {
        Text("Screen C", style = MaterialTheme.typography.headlineLarge)
        Text("Value: $value")
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("Back (with payload)") }
        OutlinedButton(onClick = onBackToA) { Text("BackTo A (skip B)") }
    }
}