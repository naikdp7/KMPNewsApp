package com.kmp.newsapp

import androidx.compose.ui.window.ComposeUIViewController
import com.kmp.newsapp.di.initKoin
import iosModule

@Suppress("ktlint:standard:function-naming")
fun MainViewController() =
    ComposeUIViewController {
        initKoin(appDeclaration = {
            // No Android context needed in iOS
        }, modules = listOf(iosModule)) // No additional modules for iOS{

        App()
    }
