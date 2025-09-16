package com.kmp.newsapp.screens.newsDetailScreen

import androidx.lifecycle.viewModelScope
import cafe.adriel.voyager.core.model.screenModelScope
import com.kmp.newsapp.base.BaseScreenViewModel
import com.kmp.newsapp.navigation.NavigatePop
import com.kmp.newsapp.navigation.NavigateToDashboardScreen
import kotlinx.coroutines.launch

class NewsDetailViewModel : BaseScreenViewModel() {
    fun onBackClick() {
        viewModelScope.launch {
            primaryStateFlow.emit(
                NavigatePop(),
            )
        }
    }
}
