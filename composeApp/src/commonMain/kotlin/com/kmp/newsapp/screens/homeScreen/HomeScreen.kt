package com.kmp.newsapp.homeScreen

import AppChip
import DSTextField
import ResourceWrapper
import ScreenConfiguration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import cafe.adriel.voyager.navigator.tab.TabOptions
import coil3.compose.rememberAsyncImagePainter
import com.kmp.newsapp.base.BaseTabScreen
import com.kmp.newsapp.screens.bookmarkScreen.MinimalNewsItem
import com.kmp.newsapp.screens.homeScreen.NewsItemViewModel
import com.kmp.newsapp.util.ResourceBuilder
import com.kmp.newsapp.util.currentNavigator
import h1SemiBold
import h3SemiBold
import h4Normal
import h4SemiBold
import model.NewsModel
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.getKoin
import secondaryMedium
import tertiaryMedium
import usecase.news.UpdateBookmarkUseCase
import white

class HomeScreen(
    private val homeViewModel: HomeViewModel,
) : BaseTabScreen<HomeViewModel>() {
    override fun initViewModel(): HomeViewModel = homeViewModel

    @Composable
    override fun buildView(
        viewModel: HomeViewModel,
        paddingValues: PaddingValues?,
    ) {
        LazyColumn(
            modifier =
                Modifier
                    .padding(
                        start = 20.dp,
                        top = 28.dp,
                    ).fillMaxWidth()
                    .fillMaxHeight(),
        ) {
            item {
                ScreenTitle()
                Box(modifier = Modifier.padding(top = 8.dp))
                ScreenSubTitle()
                Box(modifier = Modifier.padding(top = 32.dp))
                SearchField()
                Box(modifier = Modifier.padding(top = 20.dp))
                CategoryView(viewModel)
                Box(modifier = Modifier.padding(top = 20.dp))
                TopHeadLinesCategory(viewModel)
                Box(modifier = Modifier.padding(top = 48.dp))
                val newsData = viewModel.newsListState.value.data
                if (!newsData.isNullOrEmpty()) {
                    Text(
                        text = stringResource(ResourceWrapper.StringResource.recommendedForYou),
                        color = secondaryMedium(),
                        style = h3SemiBold(),
                    )
                }
            }
            val newsList = viewModel.newsListState.value.data ?: emptyList()
            items(newsList.size) { index ->
                val newsItem = newsList[index]
                Box(modifier = Modifier.padding(vertical = 16.dp)) {
                    MinimalNewsItem(newsItem) {
                        viewModel.navigateToNewsDetailScreen(it)
                    }
                }
            }
        }
    }

    override val options: TabOptions
        @Composable
        get() {
            val title = "Home"
            return TabOptions(
                index = 0u,
                title = title,
                icon = painterResource(ResourceWrapper.DrawableResource.home),
            )
        }

    @Composable
    override fun Content() = content()

    @Composable
    fun ScreenTitle() {
        Text(
            text = stringResource(ResourceWrapper.StringResource.browse),
            color = secondaryMedium(),
            style = h1SemiBold(),
        )
    }

    @Composable
    fun ScreenSubTitle() {
        Text(
            text = stringResource(ResourceWrapper.StringResource.discoverThingsOfThisWorld),
            color = tertiaryMedium(),
            style = h4Normal(),
        )
    }

    @Composable
    fun SearchField() {
        DSTextField(
            placeHolder = stringResource(ResourceWrapper.StringResource.search),
            searchQuery = "",
            onValueChange = {
            },
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(end = 20.dp),
        )
    }

    @Composable
    fun CategoryView(viewModel: HomeViewModel) {
        val categories = viewModel.categoryChipModels.collectAsState().value
        LazyRow {
            items(categories) { category ->
                Box(modifier = Modifier.padding(end = 8.dp)) {
                    AppChip(viewModel = category, onClick = {
                        viewModel.onCategoryUpdated(
                            category,
                        )
                    })
                }
            }
        }
    }

    @Composable
    fun TopHeadLinesCategory(viewModel: HomeViewModel) {
        val listState =
            remember {
                viewModel.getScrollState()
            }

        // Save scroll state when user scrolls
        LaunchedEffect(listState.firstVisibleItemIndex, listState.firstVisibleItemScrollOffset) {
            viewModel.saveScrollPosition(listState)
        }
        val newsList = viewModel.newsListState.collectAsStateWithLifecycle()
        ResourceBuilder(
            resource = newsList,
            onLoading = {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            },
            onSuccess = {
                LazyRow(state = listState) {
                    items(it, key = { news -> news.id }) { newsModel ->
                        NewsItem(newsModel, onBookMarkUpdated = {
                            viewModel.updateNewsModel(newsModel)
                            viewModel.getUpdatedNews(newsModel.category)
                        }, onItemClick = {
                            viewModel.navigateToNewsDetailScreen(newsModel)
                        })
                    }
                }
            },
        )
    }
}

@Composable
fun NewsItem(
    newsModel: NewsModel,
    onItemClick: (NewsModel) -> Unit = {},
    onBookMarkUpdated: (NewsModel) -> Unit = {},
) {
    val koin = getKoin()
    val viewModel =
        remember {
            NewsItemViewModel(
                koin.get<UpdateBookmarkUseCase>(),
            )
        }
    val screenConfiguration = ScreenConfiguration()
    val screenWidth = screenConfiguration.screenWidthDp.dp
    val screenHeight = screenConfiguration.screenWidthDp.dp
    Box(
        modifier =
            Modifier
                .padding(end = 8.dp)
                .size(
                    width = screenWidth * 0.7f,
                    height = screenHeight * 0.7f,
                ) // Square with 50% of screen width
                .clip(RoundedCornerShape(16.dp))
                .clickable(onClick = {
                    onItemClick(newsModel)
                }),
    ) {
        Image(
            painter = rememberAsyncImagePainter(newsModel.urlToImage),
            contentDescription = "Top Headlines",
            contentScale = ContentScale.Crop,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.Black)
                    .alpha(0.5f),
        )
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .padding(24.dp),
        ) {
            ResourceBuilder(
                resource = viewModel.updateBookmarkState.collectAsStateWithLifecycle(),
                onNone = {
                    Box(
                        modifier =
                            Modifier
                                .align(
                                    Alignment.End,
                                ).clickable(onClick = {
                                    val updatedNewsModel =
                                        newsModel.copy(
                                            isBookMarked = !newsModel.isBookMarked,
                                        )
                                    viewModel.updateBookMark(
                                        updatedNewsModel,
                                    )
                                }),
                    ) {
                        Image(
                            painter =
                                painterResource(
                                    if (newsModel.isBookMarked) ResourceWrapper.DrawableResource.bookmarkFilled else ResourceWrapper.DrawableResource.bookmark,
                                ),
                            contentDescription = "BookMark",
                            colorFilter =
                                ColorFilter.tint(
                                    white(),
                                ),
                        )
                    }
                },
                onLoading = {
                    Box(
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator()
                    }
                },
                onSuccess = {
                    onBookMarkUpdated(it)
                    Box(
                        modifier =
                            Modifier
                                .align(
                                    Alignment.End,
                                ).clickable(onClick = {
                                    viewModel.updateBookMark(
                                        it.copy(
                                            isBookMarked = !it.isBookMarked,
                                        ),
                                    )
                                }),
                    ) {
                        Image(
                            painter =
                                painterResource(
                                    if (it.isBookMarked) ResourceWrapper.DrawableResource.bookmarkFilled else ResourceWrapper.DrawableResource.bookmark,
                                ),
                            contentDescription = "BookMark",
                            colorFilter =
                                ColorFilter.tint(
                                    white(),
                                ),
                        )
                    }
                },
            )

            Box(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.align(Alignment.BottomStart)) {
                    Text(
                        text = newsModel.title,
                        color = Color.White,
                        style = h4SemiBold(),
                        textAlign = TextAlign.Start,
                    )
                }
            }
        }
    }
}
