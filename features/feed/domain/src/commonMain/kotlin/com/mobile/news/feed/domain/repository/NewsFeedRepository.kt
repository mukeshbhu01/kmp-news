package com.mobile.news.feed.domain.repository

import com.mobile.news.feed.domain.model.NewsFeed

interface NewsFeedRepository {
    suspend fun getLatestNews(countryCode: String): NewsFeed
}