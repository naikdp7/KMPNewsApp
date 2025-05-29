package com.example.newsnode.data.network.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import model.NewsModel

@Serializable
data class NewsResponse(
    @SerialName("author") val author: String? = null,
    @SerialName("title") val title: String? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("url") val url: String? = null,
    @SerialName("urlToImage") val urlToImage: String? = null,
    @SerialName("publishedAt") val publishedAt: String? = null,
    @SerialName("content") val content: String? = null,
)