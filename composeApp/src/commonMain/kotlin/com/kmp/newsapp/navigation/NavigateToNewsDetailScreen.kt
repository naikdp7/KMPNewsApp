package com.kmp.newsapp.navigation

import androidx.compose.runtime.Composable
import com.kmp.newsapp.base.BaseViewModelPrimaryState
import com.kmp.newsapp.screens.newsDetailScreen.NewsDetailScreen
import com.kmp.newsapp.screens.newsDetailScreen.NewsDetailScreenConfiguration
import com.kmp.newsapp.util.currentNavigator

class NavigateToNewsDetailScreen(private val newsDetailScreenConfiguration: NewsDetailScreenConfiguration) : BaseViewModelPrimaryState() {
    @Composable
    override fun call(){
        currentNavigator().push(NewsDetailScreen(newsDetailScreenConfiguration))
    }
}