package repository

import kotlinx.coroutines.flow.Flow
import model.NewsModel

abstract class NewsRepository {
    abstract suspend fun getNews(category:String): List<NewsModel>
    abstract suspend fun updateBookMark(newsModel: NewsModel): NewsModel
    abstract fun getAllBookMarks(): Flow<List<NewsModel>>
    abstract suspend fun getUpdatedNews(category: String): List<NewsModel>
    abstract suspend fun getRecommendedNews(category:String): List<NewsModel>
}