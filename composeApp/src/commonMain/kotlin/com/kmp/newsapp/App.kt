package com.kmp.newsapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cafe.adriel.voyager.navigator.Navigator
import com.kmp.newsapp.domain.usecase.GetListUseCase
import com.kmp.newsapp.splash.SplashScreen
import com.kmp.newsapp.util.AppNavigator
import com.kmp.newsapp.util.RouteBuilder
import com.kmp.newsapp.util.Routes
import kmpnewsapp.composeapp.generated.resources.Res
import kmpnewsapp.composeapp.generated.resources.compose_multiplatform
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.getKoin
import usecase.news.GetNewsUseCase
import usecase.news.GetNewsUseCaseParam

@Composable
@Preview
fun App() {
    MaterialTheme(
        typography = MaterialTheme.typography,
    ) {
        val navController = rememberNavController()
        CompositionLocalProvider(
            AppNavigator.controller provides navController,
        ) {
            RouteBuilder(
                navController = navController,
                initialRoute = Routes.Splash.path,
            )
        }
    }
}
