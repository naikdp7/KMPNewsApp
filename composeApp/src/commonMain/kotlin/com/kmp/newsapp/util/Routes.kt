package com.kmp.newsapp.util

sealed class Routes(
    val path: String,
) {
    data object Splash : Routes("splash")

    data object Home : Routes("dashboard")

    data object BookMark : Routes("bookmark")

    data object NewsDetailsScreen : Routes("newsDetailScreen/{data}") {
        fun createRoute(data: String): String = "newsDetailScreen/$data"
    }
}
