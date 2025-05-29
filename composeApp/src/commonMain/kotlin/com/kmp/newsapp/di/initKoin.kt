package com.kmp.newsapp.di

import org.koin.core.context.startKoin
import dataModule
import org.koin.core.context.KoinContext
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import useCaseModule

fun initKoin(appDeclaration: KoinAppDeclaration, modules: List<Module> = emptyList()) {
    startKoin {
        appDeclaration.invoke(this)
        val allModules = listOf(
            viewModelModule,
            useCaseModule,
            *modules.toTypedArray(),
            dataModule,
            // if `modules` is another list
        )
        modules(
            allModules
        )
    }
}
