package com.kmp.newsapp.screens.bookmarkScreen

import androidx.lifecycle.viewModelScope
import cafe.adriel.voyager.core.model.screenModelScope
import com.kmp.newsapp.base.BaseScreenViewModel
import com.kmp.newsapp.model.CategoryModel
import com.kmp.newsapp.navigation.NavigateToNewsDetailScreen
import com.kmp.newsapp.screens.newsDetailScreen.NewsDetailScreenConfiguration
import com.kmp.newsapp.util.RequestManager
import com.kmp.newsapp.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import model.NewsModel
import usecase.news.ListenBookmarkUpdateUseCase
import usecase.news.ListenBookmarkUpdateUseCaseParam

class BookMarkViewModel(
    private val listenBookmarkUpdateUseCase: ListenBookmarkUpdateUseCase,
) : BaseScreenViewModel() {
    private val _bookMarksState = MutableStateFlow(Resource.none<List<NewsModel>>())
    val bookMarksState: StateFlow<Resource<List<NewsModel>>> = _bookMarksState.asStateFlow()

    init {
        listenBookMarkUpdate()
    }

    private fun listenBookMarkUpdate() {
        viewModelScope.launch {
            val params = ListenBookmarkUpdateUseCaseParam()
            RequestManager(
                params = params,
                createCall = {
                    listenBookmarkUpdateUseCase.execute(param = params)
                },
            ).resource.collect {
                it.data?.collect { newsList ->
                    _bookMarksState.value = Resource.success(data = newsList)
                } ?: run {
//                    _bookMarksState.value = Resource.error(error = Exception("No bookmarks found"))
                }
            }
        }
    }

    fun navigateToNewsDetailScreen(newsModel: NewsModel) {
        viewModelScope.launch {
            primaryStateFlow.emit(
                NavigateToNewsDetailScreen(
                    newsDetailScreenConfiguration =
                        NewsDetailScreenConfiguration(
                            newsModel = newsModel,
                        ),
                ),
            )
        }
    }
}
