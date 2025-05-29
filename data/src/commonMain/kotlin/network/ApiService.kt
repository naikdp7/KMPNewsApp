package network

import com.example.newsnode.data.network.response.NewsListResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ApiService(private val client: HttpClient) {
    suspend fun getNews(category:String): NewsListResponse {
        return safeCall<NewsListResponse> {
            client.get("top-headlines"){
                parameter("country", "us")
                parameter("apiKey", "cd3c30d957064a079aeccc3206dcd8d1")
                parameter("category",category )
            }
        }
    }
}