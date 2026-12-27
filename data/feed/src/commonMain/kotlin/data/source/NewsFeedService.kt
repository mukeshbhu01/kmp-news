package data.source.network

import data.source.dto.LatestNewsResponse

interface NewsFeedService {
    suspend fun getLatestNews(country: String): Result<LatestNewsResponse>
}