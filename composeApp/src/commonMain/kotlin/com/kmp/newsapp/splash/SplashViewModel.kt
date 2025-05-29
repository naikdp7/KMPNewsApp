package com.kmp.newsapp.splash

import cafe.adriel.voyager.core.model.screenModelScope
import com.kmp.newsapp.navigation.NavigateToDashboardScreen
import com.kmp.newsapp.base.BaseScreenViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel: BaseScreenViewModel() {
    private val _uiState = MutableStateFlow(false)
    val uiState: StateFlow<Boolean> = _uiState.asStateFlow()


    init {
        screenModelScope.launch {
            delay(3000)
            _uiState.value = true
        }
    }

    fun onTimerCompleted() {
        _uiState.value = false
    }

    fun navigateToDashboardScreen() {
        screenModelScope.launch{
            primaryStateFlow.emit(
                NavigateToDashboardScreen()
            )
        }
    }
}