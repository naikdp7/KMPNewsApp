package com.kmp.newsapp.splash

import androidx.lifecycle.viewModelScope
import cafe.adriel.voyager.core.model.screenModelScope
import com.kmp.newsapp.base.BaseScreenViewModel
import com.kmp.newsapp.navigation.NavigateToDashboardScreen
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel : BaseScreenViewModel() {
    private val _uiState = MutableStateFlow(false)
    val uiState: StateFlow<Boolean> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            delay(3000)
            _uiState.value = true
        }
    }

    fun onTimerCompleted() {
        _uiState.value = false
    }

    fun navigateToDashboardScreen() {
        viewModelScope.launch {
            primaryStateFlow.emit(
                NavigateToDashboardScreen(),
            )
        }
    }
}
