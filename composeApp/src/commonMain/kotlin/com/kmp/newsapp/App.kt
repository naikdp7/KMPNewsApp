package com.kmp.newsapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import com.kmp.newsapp.domain.usecase.GetListUseCase
import com.kmp.newsapp.splash.SplashScreen
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import kmpnewsapp.composeapp.generated.resources.Res
import kmpnewsapp.composeapp.generated.resources.compose_multiplatform
import kotlinx.coroutines.launch
import org.koin.compose.getKoin
import usecase.news.GetNewsUseCase
import usecase.news.GetNewsUseCaseParam

@Composable
@Preview
fun App() {
    MaterialTheme(
        typography = MaterialTheme.typography,
    ) {
        Navigator(
            key = "mainNavigator",
            screen = SplashScreen()
        )
    }
}