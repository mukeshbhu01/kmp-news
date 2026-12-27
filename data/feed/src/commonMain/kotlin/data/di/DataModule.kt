package data.di

import com.mobile.news.feed.domain.repository.NewsFeedRepository
import data.NewsFeedRepositoryImpl
import data.source.network.NewsFeedService
import data.source.network.NewsFeedServiceImpl
import network.buildHttpClient
import org.koin.dsl.module
import org.koin.core.module.Module

val feedDataModule = module {
    factory<NewsFeedRepository> { NewsFeedRepositoryImpl(apiService = get()) }
    factory<NewsFeedService> { NewsFeedServiceImpl(buildHttpClient()) }
}