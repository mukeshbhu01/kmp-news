package com.mobile.news.feed.domain.usecase

import com.mobile.news.feed.domain.model.NewsFeed
import com.mobile.news.feed.domain.repository.NewsFeedRepository

class GetFeedUseCase(
    private val newsFeedRepository: NewsFeedRepository
) {
    suspend operator fun invoke(countryCode: String): NewsFeed {
        return newsFeedRepository.getLatestNews(countryCode = countryCode)
    }
}