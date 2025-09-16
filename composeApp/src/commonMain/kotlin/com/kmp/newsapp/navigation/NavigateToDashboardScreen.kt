package com.kmp.newsapp.navigation

import androidx.compose.runtime.Composable
import com.kmp.newsapp.base.BaseViewModelPrimaryState
import com.kmp.newsapp.screens.dashboardScreen.DashboardScreen
import com.kmp.newsapp.util.AppNavigator
import com.kmp.newsapp.util.Routes
import com.kmp.newsapp.util.currentNavigator

class NavigateToDashboardScreen : BaseViewModelPrimaryState() {
    @Composable
    override fun call() {
        AppNavigator.push(Routes.Home.path)
    }
}
