package com.kmp.newsapp.base

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material.FabPosition
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.core.screen.uniqueScreenKey
import cafe.adriel.voyager.navigator.tab.CurrentTab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import kotlinx.coroutines.flow.distinctUntilChanged


abstract class BaseScreen<VM : BaseScreenViewModel> : Screen {

    override val key: ScreenKey
        get() = uniqueScreenKey

    @Composable
    abstract fun initViewModel(): VM

    @Composable
    override fun Content() {
        val viewModel = initViewModel()
        viewModel.primaryState.distinctUntilChanged().collectAsState(initial = null).value?.call()
        viewModel.clearPrimaryState()
        shouldWrapWithTabNavigator().let {
            if (it) {
                initTabNavigator { tabNavigator ->

                    Scaffold(
                        topBar = topBar(),
                        bottomBar = bottomBar(tabNavigator),
                        floatingActionButton = floatingActionButton(),
                        isFloatingActionButtonDocked = isFloatingActionButtonDocked(),
                        floatingActionButtonPosition = floatingActionButtonPosition(),
                    ) { paddingValues: PaddingValues ->
                        buildView(viewModel, paddingValues = paddingValues)
                    }
                }
            } else {
                Scaffold(
                    topBar = topBar(),
                    bottomBar = bottomBar(null),
                    floatingActionButton = floatingActionButton(),
                    isFloatingActionButtonDocked = isFloatingActionButtonDocked(),
                    floatingActionButtonPosition = floatingActionButtonPosition(),
                ) { paddingValues: PaddingValues ->
                    buildView(viewModel, paddingValues = paddingValues)
                }
            }
        }
    }

    @Composable
    open fun initTabNavigator(contentTab: @Composable (tabNavigator: TabNavigator) -> Unit) {

    }

    open fun shouldWrapWithTabNavigator(): Boolean {
        return false
    }

    @Composable
    open fun topBar(): @Composable () -> Unit {
        return {}
    }

    @Composable
    open fun bottomBar(tabNavigator: TabNavigator?): @Composable () -> Unit {
        return { }
    }

    @Composable
    open fun floatingActionButton(): @Composable () -> Unit {
        return {}
    }

    @Composable
    open fun isFloatingActionButtonDocked(): Boolean {
        return false
    }

    @Composable
    open fun floatingActionButtonPosition(): FabPosition {
        return if (isFloatingActionButtonDocked()) {
            FabPosition.Center
        } else {
            FabPosition.End
        }
    }

    @Composable
    abstract fun buildView(viewModel: VM, paddingValues: PaddingValues?)

}