package com.kmp.newsapp.screens.bookmarkScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import h4SemiBold
import h5Normal
import model.NewsModel
import secondaryMedium
import tertiaryMedium


@Composable
fun MinimalNewsItem(
    newsModel: NewsModel,
    onClick: (NewsModel) -> Unit = {}
) {
    Row(
        modifier = Modifier.clickable {
            onClick(newsModel)  // Trigger the click action with the newsModel
        },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = rememberAsyncImagePainter(newsModel.urlToImage),
            contentDescription = "Top Headlines",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(96.dp)
                .height(96.dp)
                .clip(RoundedCornerShape(16.dp))
        )
        Box(
            modifier = Modifier
                .padding(start = 16.dp)
        )
        Column {
            Text(
                newsModel.category,
                style = h5Normal(),
                color = tertiaryMedium()
            )
            Box(modifier = Modifier.padding(top = 8.dp))
            Text(
                newsModel.title,
                style = h4SemiBold(),
                color = secondaryMedium()
            )
        }
    }
}