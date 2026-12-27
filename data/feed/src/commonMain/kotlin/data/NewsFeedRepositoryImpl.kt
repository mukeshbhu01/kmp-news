package data

import com.mobile.news.feed.domain.model.NewsFeed
import com.mobile.news.feed.domain.repository.NewsFeedRepository
import data.mapper.toNewsArticle
import data.source.network.NewsFeedService

class NewsFeedRepositoryImpl(
    private val apiService: NewsFeedService
) : NewsFeedRepository {
    override suspend fun getLatestNews(countryCode: String): NewsFeed {
        return apiService.getLatestNews(countryCode).fold(
            onSuccess = {
                if (it.status.equals("ok", ignoreCase = true)) {
                    val newsArticles = it.articles.map { article -> article.toNewsArticle() }
                    NewsFeed.Data(newsArticles)
                } else {
                    NewsFeed.Error("E_101", "News articles not available")
                }
            },
            onFailure = { NewsFeed.Error("E_100", "Something went wrong") }
        )
    }
}