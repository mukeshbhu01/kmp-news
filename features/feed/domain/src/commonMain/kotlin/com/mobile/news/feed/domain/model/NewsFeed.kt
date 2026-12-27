package com.mobile.news.feed.domain.model

sealed interface NewsFeed {
    data class Data(
        val articles: List<NewsArticle>
    ) : NewsFeed

    data class Error(
        val errorCode: String,
        val message: String
    ) : NewsFeed
}

data class NewsArticle(
    val source: NewsSource,
    val author: String,
    val title: String,
    val description: String,
    val url: String,
    val urlToImage: String,
    val publishedAt: String,
    val content: String
)

data class NewsSource(
    val id: String,
    val name: String
)