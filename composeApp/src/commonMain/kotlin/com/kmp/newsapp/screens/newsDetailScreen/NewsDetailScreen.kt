package com.kmp.newsapp.screens.newsDetailScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import cafe.adriel.voyager.koin.getScreenModel
import coil3.compose.rememberAsyncImagePainter
import com.kmp.newsapp.base.BaseScreen
import com.kmp.newsapp.base.BaseScreenViewModel
import com.kmp.newsapp.homeScreen.HomeViewModel
import com.kmp.newsapp.util.currentNavigator
import h3Bold
import h3Medium
import h4Normal
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.getKoin
import tertiaryDark
import white

class NewsDetailScreen(
    private val newsDetailScreenConfiguration: NewsDetailScreenConfiguration,
    private val newsDetailViewModel: NewsDetailViewModel,
) : BaseScreen<NewsDetailViewModel>() {
    override fun initViewModel(): NewsDetailViewModel = newsDetailViewModel

    @Composable
    override fun buildView(
        viewModel: NewsDetailViewModel,
        paddingValues: PaddingValues?,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background image from network
            Image(
                painter = rememberAsyncImagePainter(newsDetailScreenConfiguration.newsModel.urlToImage),
                contentDescription = "Top Headlines",
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(Color.Black)
                        .alpha(0.5f),
            )

            // Top AppBar items
            Row(
                modifier =
                    Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Box(
                    modifier =
                        Modifier.clickable {
                            (viewModel as NewsDetailViewModel).onBackClick()
                        },
                ) {
                    Image(
                        painter = painterResource(ResourceWrapper.DrawableResource.backArrow),
                        contentDescription = "Back Arrow",
                        modifier = Modifier.height(12.dp).width(12.dp),
                    )
                }
            }

            Column(
                modifier =
                    Modifier.padding(
                        top = 140.dp,
                        bottom = 16.dp,
                        start = 16.dp,
                        end = 16.dp,
                    ),
            ) {
                Box(
                    modifier =
                        Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF4D5DFA))
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                ) {
                    Column {
                        Text(
                            newsDetailScreenConfiguration.newsModel.category,
                            color = Color.White,
                            style = h4Normal(),
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = newsDetailScreenConfiguration.newsModel.title,
                    style = h3Medium(),
                    color = white(),
                    fontWeight = FontWeight.Bold,
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            // Overlay content
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(top = 260.dp)
                        .background(
                            color = Color.White,
                            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                        ).padding(16.dp),
            ) {
                Text(
                    text = "Content",
                    style = h4Normal(),
                    fontWeight = FontWeight.Bold,
                )
                Column(
                    modifier =
                        Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                ) {
                    Text(
                        text =
                            newsDetailScreenConfiguration.newsModel.content
                                .plus(
                                    "\n${newsDetailScreenConfiguration.newsModel.content}",
                                ).plus(
                                    "\n${newsDetailScreenConfiguration.newsModel.content}",
                                ),
                        style = h4Normal(),
                        color = tertiaryDark(),
                    )
                }
            }
        }
    }
}
