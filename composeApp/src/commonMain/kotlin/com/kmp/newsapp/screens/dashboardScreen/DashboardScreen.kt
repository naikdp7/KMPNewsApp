package com.kmp.newsapp.screens.dashboardScreen

import ScreenConfiguration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import cafe.adriel.voyager.navigator.tab.LocalTabNavigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import com.kmp.newsapp.base.BaseScreen
import com.kmp.newsapp.homeScreen.HomeScreen
import com.kmp.newsapp.homeScreen.HomeViewModel
import com.kmp.newsapp.screens.bookmarkScreen.BookMarkScreen
import com.kmp.newsapp.screens.bookmarkScreen.BookMarkViewModel
import com.kmp.newsapp.util.currentNavigator
import org.koin.compose.getKoin
import primaryMedium
import tertiaryMedium
import usecase.news.GetNewsUseCase
import usecase.news.GetRecommendedNewsUseCase
import usecase.news.GetUpdatedNewsUseCase
import white

class DashboardScreen(
    private val dashboardViewModel: DashboardViewModel,
) : BaseScreen<DashboardViewModel>() {
    override fun initViewModel(): DashboardViewModel = dashboardViewModel

    @Composable
    override fun buildView(
        viewModel: DashboardViewModel,
        paddingValues: PaddingValues?,
    ) {
        val tabNavigator = LocalTabNavigator.current
        val currentTab = tabNavigator.current
        currentTab.Content()
    }

    @Composable
    override fun initTabNavigator(contentTab: @Composable (tabNavigator: TabNavigator) -> Unit) {
        var koin = getKoin()
        TabNavigator(
            HomeScreen(
                homeViewModel =
                    HomeViewModel(
                        koin.get<GetNewsUseCase>(),
                        koin.get<GetRecommendedNewsUseCase>(),
                        koin.get<GetUpdatedNewsUseCase>(),
                    ),
            ),
        ) {
            contentTab(it)
        }
    }

    override fun shouldWrapWithTabNavigator(): Boolean = true

    @Composable
    override fun bottomBar(tabNavigator: TabNavigator?): @Composable () -> Unit {
        val screenConfiguration = ScreenConfiguration()

        return {
            Box(
                modifier =
                    Modifier.padding(
                        bottom = screenConfiguration.bottomPaddingDp, // Adjust as needed for your layout
                    ),
            ) {
                BottomNavigation(
                    backgroundColor = white(),
                ) {
                    listOf(HomeScreen(getKoin().get<HomeViewModel>()), BookMarkScreen(getKoin().get<BookMarkViewModel>())).forEach { tab ->
                        TabNavigationItem(tab, tabNavigator)
                    }
                }
            }
        }
    }

    @Suppress("ktlint:standard:function-naming")
    @Composable
    private fun RowScope.TabNavigationItem(
        tab: Tab,
        tabNavigator: TabNavigator?,
    ) {
        val options = tab.options // inside composable, this is valid now
        BottomNavigationItem(
            selectedContentColor = primaryMedium(),
            unselectedContentColor = tertiaryMedium(),
            selected = tabNavigator?.current == tab,
            onClick = { tabNavigator?.current = tab },
            icon = {
                options.icon?.let {
                    Icon(
                        painter = it,
                        contentDescription = options.title,
                    )
                }
            },
        )
    }
}
