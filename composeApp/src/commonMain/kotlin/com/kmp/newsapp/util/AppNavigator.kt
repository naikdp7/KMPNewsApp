package com.kmp.newsapp.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavController

object AppNavigator {
    // static CompositionLocal for NavController
    val controller =
        staticCompositionLocalOf<NavController> {
            error("No NavController provided")
        }

    @Composable
    fun push(path: String) {
        controller.current.navigate(path)
    }

//    @Composable
//    fun pushAndReplace(path: String) : Unit {
//        controller.current.navigate(path) {
//           popUpTo("/")
//        }
//    }

    @Composable
    fun pushAndRemoveUntil(
        path: String,
        removeUntil: String,
    ) {
        controller.current.navigate(path) {
            popUpTo(removeUntil) {
                inclusive = false
            }
        }
    }

    @Composable
    fun popUntil(removeUntil: String) {
        controller.current.popBackStack(removeUntil, false)
    }

    @Composable
    fun pop() {
        controller.current.popBackStack()
    }
}
