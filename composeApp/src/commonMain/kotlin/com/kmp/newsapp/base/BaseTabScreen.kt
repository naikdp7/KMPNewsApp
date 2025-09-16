package com.kmp.newsapp.base

import androidx.compose.foundation.layout.PaddingValues
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions

abstract class BaseTabScreen<VM : BaseScreenViewModel> :
    BaseScreen<VM>(),
    Tab
