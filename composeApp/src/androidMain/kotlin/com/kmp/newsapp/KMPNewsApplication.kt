package com.kmp.newsapp

import android.app.Application
import androidModule
import com.kmp.newsapp.di.initKoin
import org.koin.android.ext.koin.androidContext

class KMPNewsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize Koin
        initKoin(appDeclaration = {
            androidContext(this@KMPNewsApplication)
        }, modules = listOf(androidModule))
    }
}
