package com.kmp.newsapp.base

import androidx.lifecycle.ViewModel
import cafe.adriel.voyager.core.model.ScreenModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

open class BaseScreenViewModel : ViewModel() {
    private val _primaryStateFlow = MutableSharedFlow<BaseViewModelPrimaryState?>()
    val primaryStateFlow: MutableSharedFlow<BaseViewModelPrimaryState?> = _primaryStateFlow
    val primaryState: SharedFlow<BaseViewModelPrimaryState?> = _primaryStateFlow.asSharedFlow()

    fun clearPrimaryState() {
        _primaryStateFlow.tryEmit(null)
    }
}
