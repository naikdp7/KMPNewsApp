package com.kmp.newsapp.splash

import ResourceWrapper
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import com.kmp.newsapp.base.BaseScreen
import com.kmp.newsapp.base.BaseScreenViewModel
import com.kmp.newsapp.homeScreen.HomeViewModel
import com.kmp.newsapp.util.currentNavigator
import h1Bold
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.getKoin
import primaryMedium

class SplashScreen(
    private val splashViewModel: SplashViewModel,
) : BaseScreen<SplashViewModel>() {
    override fun initViewModel(): SplashViewModel = splashViewModel

    @Composable
    override fun buildView(
        viewModel: SplashViewModel,
        paddingValues: PaddingValues?,
    ) {
        val timerCompleted by viewModel.uiState.collectAsState()
        timerCompleted.apply {
            viewModel.onTimerCompleted()
            viewModel.navigateToDashboardScreen()
        }
        Box(
            modifier =
                Modifier.fillMaxHeight().fillMaxWidth().background(
                    color = primaryMedium(),
                ),
        ) {
            Column(
                modifier = Modifier.fillMaxHeight().fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(
                    painter = painterResource(ResourceWrapper.DrawableResource.logoIcon),
                    contentDescription = "App Logo",
                    modifier = Modifier.height(96.dp).width(96.dp),
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    stringResource(ResourceWrapper.StringResource.newsNode),
                    color = Color.White,
                    style = h1Bold(),
                )
            }
        }
    }
}
// class SplashScreen : BaseScreen<SplashViewModel>() {
//    @Composable
//    override fun initViewModel(): SplashViewModel {
//        val viewModel = SplashViewModel();
//        return viewModel
//    }
//
//    @Composable
//    override fun buildView(
//        viewModel: SplashViewModel,
//        paddingValues: PaddingValues?
//    ) {
//        val timerCompleted by viewModel.uiState.collectAsState()
//        timerCompleted.apply {
//            if (this) {
//                viewModel.onTimerCompleted()
//                viewModel.navigateToDashboardScreen()
//            }
//        }
//        Box(
//            modifier = Modifier.fillMaxHeight().fillMaxWidth().background(
//                color = primaryMedium()
//            ),
//        ) {
//            Column(
//                modifier = Modifier.fillMaxHeight().fillMaxWidth(),
//                verticalArrangement = Arrangement.Center,
//                horizontalAlignment = Alignment.CenterHorizontally,
//            ) {
//                Image(
//                    painter = painterResource(ResourceWrapper.DrawableResource.logoIcon),
//                    contentDescription = "App Logo",
//                    modifier = Modifier.height(96.dp).width(96.dp),
//                )
//                Spacer(modifier = Modifier.height(24.dp))
//                Text(
//                    stringResource(ResourceWrapper.StringResource.newsNode),
//                    color = Color.White,
//                    style = h1Bold()
//                )
//            }
//        }
//    }
// }
