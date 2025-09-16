package com.kmp.newsapp.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.kmp.newsapp.screens.bookmarkScreen.BookMarkScreen
import com.kmp.newsapp.screens.bookmarkScreen.BookMarkViewModel
import com.kmp.newsapp.screens.dashboardScreen.DashboardScreen
import com.kmp.newsapp.screens.dashboardScreen.DashboardViewModel
import com.kmp.newsapp.screens.newsDetailScreen.NewsDetailScreen
import com.kmp.newsapp.screens.newsDetailScreen.NewsDetailScreenConfiguration
import com.kmp.newsapp.screens.newsDetailScreen.NewsDetailViewModel
import com.kmp.newsapp.splash.SplashScreen
import com.kmp.newsapp.splash.SplashViewModel
import model.NewsModel
import org.koin.compose.getKoin

@Suppress("ktlint:standard:function-naming")
@Composable
fun RouteBuilder(
    navController: NavHostController,
    initialRoute: String,
) {
    CompositionLocalProvider(
        AppNavigator.controller provides navController,
    ) {
        NavHost(
            navController = navController,
            startDestination = initialRoute, // <-- use the parameter
        ) {
            composable(Routes.Splash.path) {
                SplashScreen(getKoin().get<SplashViewModel>()).content()
            }

            composable(Routes.Home.path) {
                DashboardScreen(getKoin().get<DashboardViewModel>()).content() // replace with HomeScreen()
            }

            composable(Routes.BookMark.path) {
                BookMarkScreen(getKoin().get<BookMarkViewModel>()).content() // replace with HomeScreen()
            }

            composable(
                Routes.NewsDetailsScreen.path,
                arguments =
                    listOf(
                        navArgument("data", {
                            defaultValue = ""
                            type = NavType.StringType
                        }),
                    ),
            ) { backStackEntry ->
                val args = backStackEntry.arguments?.getString("data") ?: ""
                NewsDetailScreen(
                    NewsDetailScreenConfiguration(NewsModel()),
                    getKoin().get<NewsDetailViewModel>(),
                ).content()
            }
        }
    }
}
