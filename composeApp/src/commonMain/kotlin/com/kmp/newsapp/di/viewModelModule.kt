package com.kmp.newsapp.di

import com.kmp.newsapp.screens.bookmarkScreen.BookMarkViewModel
import com.kmp.newsapp.homeScreen.HomeViewModel
import com.kmp.newsapp.screens.dashboardScreen.DashboardViewModel
import com.kmp.newsapp.screens.newsDetailScreen.NewsDetailViewModel
import com.kmp.newsapp.splash.SplashViewModel
import org.koin.core.qualifier.Qualifier
import org.koin.core.qualifier.QualifierValue
import org.koin.dsl.module

object HomeScope: Qualifier{
    override val value: QualifierValue
        get() = "Home"
}

val viewModelModule = module {
    factory { SplashViewModel() }
    factory { DashboardViewModel() }
    factory { HomeViewModel(get(),get(),get()) }
    factory { BookMarkViewModel(get()) }
    factory { NewsDetailViewModel() }
}