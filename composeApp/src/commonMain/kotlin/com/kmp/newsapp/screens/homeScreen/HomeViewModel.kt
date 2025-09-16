package com.kmp.newsapp.homeScreen

import AppChipViewModel
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.util.fastFirst
import androidx.lifecycle.viewModelScope
import cafe.adriel.voyager.core.model.screenModelScope
import com.kmp.newsapp.base.BaseScreenViewModel
import com.kmp.newsapp.model.CategoryModel
import com.kmp.newsapp.model.displayValue
import com.kmp.newsapp.navigation.NavigateToNewsDetailScreen
import com.kmp.newsapp.screens.newsDetailScreen.NewsDetailScreenConfiguration
import com.kmp.newsapp.util.RequestManager
import com.kmp.newsapp.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import model.NewsModel
import usecase.news.GetNewsUseCase
import usecase.news.GetNewsUseCaseParam
import usecase.news.GetRecommendedNewsUseCase
import usecase.news.GetRecommendedNewsUseCaseParam
import usecase.news.GetUpdatedNewsUseCase
import usecase.news.GetUpdatedNewsUseCaseParam

class HomeViewModel(
    private val getNewsUseCase: GetNewsUseCase,
    private val getRecommendedNewsUseCase: GetRecommendedNewsUseCase,
    private val getUpdatedNewsUseCase: GetUpdatedNewsUseCase,
) : BaseScreenViewModel() {
    private val _newsListState = MutableStateFlow(Resource.none<List<NewsModel>>())
    val newsListState: StateFlow<Resource<List<NewsModel>>> = _newsListState.asStateFlow()
    private val _categoryChipModels = MutableStateFlow(listOf<AppChipViewModel>())
    val categoryChipModels: StateFlow<List<AppChipViewModel>> = _categoryChipModels.asStateFlow()
    private val _categoriesState = MutableStateFlow(listOf<CategoryModel>())
    private val categoriesState: StateFlow<List<CategoryModel>> = _categoriesState.asStateFlow()
    private val _recommendedNewsState = MutableStateFlow(Resource.none<List<NewsModel>>())
    val recommendedNewsState: StateFlow<Resource<List<NewsModel>>> =
        _recommendedNewsState.asStateFlow()
    var lazyRowScrollIndex by mutableStateOf(0)
    var lazyRowScrollOffset by mutableStateOf(0)

    fun saveScrollPosition(state: LazyListState) {
        lazyRowScrollIndex = state.firstVisibleItemIndex
        lazyRowScrollOffset = state.firstVisibleItemScrollOffset
    }

    fun getScrollState(): LazyListState =
        LazyListState(
            firstVisibleItemIndex = lazyRowScrollIndex,
            firstVisibleItemScrollOffset = lazyRowScrollOffset,
        )

    init {
        _categoriesState.value =
            listOf(
                CategoryModel.Business,
                CategoryModel.Entertainment,
                CategoryModel.General,
                CategoryModel.Health,
                CategoryModel.Science,
                CategoryModel.Sports,
                CategoryModel.Technology,
            )
        _categoryChipModels.value =
            _categoriesState.value.mapIndexed { index, it ->
                AppChipViewModel(label = it.displayValue(), isSelected = index == 0, value = it.value)
            }
        getNews(_categoriesState.value.first().value)
        getRecommendedNews()
    }

    fun onCategoryUpdated(category: AppChipViewModel) {
        _categoryChipModels.value.map {
            if (it.isSelected.value && category.label != it.label) {
                it.deselect()
                return@map
            }
        }
        getNews(category.value)
    }

    private fun getNews(categoryValue: String = _categoryChipModels.value.fastFirst { it.isSelected.value }.value) {
        viewModelScope.launch {
            val params = GetNewsUseCaseParam(categoryValue)
            RequestManager(
                params = params,
                createCall = {
                    getNewsUseCase.execute(param = params)
                },
            ).resource.collect {
                _newsListState.value = it
            }
        }
    }

    fun getUpdatedNews(categoryValue: String = _categoryChipModels.value.fastFirst { it.isSelected.value }.value) {
        viewModelScope.launch {
            val params = GetUpdatedNewsUseCaseParam(categoryValue)
            RequestManager(
                params = params,
                createCall = {
                    getUpdatedNewsUseCase.execute(param = params)
                },
            ).resource.collect {
                _newsListState.value = it
            }
        }
    }

    private fun getRecommendedNews(categoryValue: String = _categoryChipModels.value.random().value) {
        viewModelScope.launch {
            val params = GetRecommendedNewsUseCaseParam(categoryValue)
            RequestManager(
                params = params,
                createCall = {
                    getRecommendedNewsUseCase.execute(param = params)
                },
            ).resource.collect {
                _recommendedNewsState.value = it
            }
        }
    }

    fun updateNewsModel(newsModel: NewsModel) {
        val currentList = (_newsListState.value as? Resource.Success)?.data ?: return

        val updatedList =
            currentList.map {
                if (it.id == newsModel.id) {
                    // 🔁 Create a new instance with updated data
                    it.copy(isBookMarked = !it.isBookMarked)
                } else {
                    it
                }
            }

        _newsListState.value = Resource.success(updatedList)
    }

    fun navigateToNewsDetailScreen(newsModel: NewsModel) {
        viewModelScope.launch {
            primaryStateFlow.emit(
                NavigateToNewsDetailScreen(
                    newsDetailScreenConfiguration =
                        NewsDetailScreenConfiguration(
                            newsModel =
                                newsModel.copy(
                                    category =
                                        _categoryChipModels.value
                                            .firstOrNull {
                                                it.isSelected.value
                                            }?.value ?: categoriesState.value.first().value,
                                ),
                        ),
                ),
            )
        }
    }
}
