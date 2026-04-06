package com.example.navigationcomparisoncompose.nav3

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PayloadViewModel : ViewModel() {
    private val _payload = MutableStateFlow<Map<String, String>>(emptyMap())
    val payload: StateFlow<Map<String, String>> = _payload.asStateFlow()

    fun set(key: String, value: String) {
        _payload.update { it + (key to value) }
    }

    fun consume(key: String): String? {
        var result: String? = null
        _payload.update { current ->
            result = current[key]
            current - key
        }
        return result
    }
}