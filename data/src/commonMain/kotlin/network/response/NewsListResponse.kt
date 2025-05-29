package com.example.newsnode.data.network.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsListResponse(
    @SerialName("status") val status: String?=null,
    @SerialName("totalResults") val totalResults: Int?=0,
    @SerialName("articles") val articles: List<NewsResponse>?=null,
)