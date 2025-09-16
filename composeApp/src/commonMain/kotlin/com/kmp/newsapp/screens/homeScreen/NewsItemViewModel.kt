package com.kmp.newsapp.screens.homeScreen

import androidx.lifecycle.viewModelScope
import cafe.adriel.voyager.core.model.screenModelScope
import com.kmp.newsapp.base.BaseScreenViewModel
import com.kmp.newsapp.util.RequestManager
import com.kmp.newsapp.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import model.NewsModel
import usecase.news.UpdateBookmarkUseCase
import usecase.news.UpdateBookmarkUseCaseParam

class NewsItemViewModel(
    private val updateBookmarkUseCase: UpdateBookmarkUseCase,
) : BaseScreenViewModel() {
    private val _updateBookmarkState = MutableStateFlow(Resource.none<NewsModel>())
    val updateBookmarkState: StateFlow<Resource<NewsModel>> = _updateBookmarkState.asStateFlow()

    fun updateBookMark(newsModel: NewsModel) {
        viewModelScope.launch {
            val params = UpdateBookmarkUseCaseParam(newsModel)
            RequestManager(
                params = params,
                createCall = {
                    updateBookmarkUseCase.execute(param = params)
                },
            ).resource.collect {
                _updateBookmarkState.value = it
            }
        }
    }
}
