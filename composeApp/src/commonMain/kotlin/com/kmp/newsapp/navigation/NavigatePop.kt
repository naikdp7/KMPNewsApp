package com.kmp.newsapp.navigation

import androidx.compose.runtime.Composable
import com.kmp.newsapp.base.BaseViewModelPrimaryState
import com.kmp.newsapp.util.AppNavigator
import com.kmp.newsapp.util.currentNavigator

class NavigatePop : BaseViewModelPrimaryState() {
    @Composable
    override fun call() {
        AppNavigator.pop()
    }
}
