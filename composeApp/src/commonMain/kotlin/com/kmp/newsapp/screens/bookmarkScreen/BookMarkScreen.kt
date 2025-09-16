package com.kmp.newsapp.screens.bookmarkScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import cafe.adriel.voyager.navigator.tab.TabOptions
import com.kmp.newsapp.base.BaseTabScreen
import com.kmp.newsapp.util.ResourceBuilder
import com.kmp.newsapp.util.currentNavigator
import h1SemiBold
import h4Normal
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.getKoin
import secondaryMedium
import tertiaryMedium
import usecase.news.ListenBookmarkUpdateUseCase

class BookMarkScreen(
    private val bookMarkViewModel: BookMarkViewModel,
) : BaseTabScreen<BookMarkViewModel>() {
    override fun initViewModel(): BookMarkViewModel = bookMarkViewModel

    @Composable
    override fun buildView(
        viewModel: BookMarkViewModel,
        paddingValues: PaddingValues?,
    ) {
        Column(
            modifier =
                Modifier
                    .padding(
                        start = 20.dp,
                        top = 28.dp,
                    ).fillMaxWidth()
                    .fillMaxHeight(),
        ) {
            Text(
                text = stringResource(ResourceWrapper.StringResource.bookmarks),
                color = secondaryMedium(),
                style = h1SemiBold(),
            )
            Box(modifier = Modifier.padding(top = 8.dp))
            Text(
                text = stringResource(ResourceWrapper.StringResource.savedArticles),
                color = tertiaryMedium(),
                style = h4Normal(),
            )
            Box(modifier = Modifier.padding(top = 32.dp))
            ResourceBuilder(
                resource = viewModel.bookMarksState.collectAsStateWithLifecycle(),
                onLoading = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator()
                    }
                },
                onSuccess = { newsList ->
                    LazyColumn {
                        items(newsList.size) { index ->
                            val newsItem = newsList[index]
                            Box(modifier = Modifier.padding(vertical = 16.dp)) {
                                MinimalNewsItem(newsItem) {
                                    viewModel.navigateToNewsDetailScreen(newsItem)
                                }
                            }
                        }
                    }
                },
            )
        }
    }

    override val options: TabOptions
        @Composable
        get() {
            val title = "BookMark"

            return TabOptions(
                index = 1u,
                title = title,
                icon = painterResource(ResourceWrapper.DrawableResource.bookmark),
            )
        }

    @Composable
    override fun Content() = content()
}
