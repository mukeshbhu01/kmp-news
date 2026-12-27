package com.mobile.news.feed.domain.di

import com.mobile.news.feed.domain.usecase.GetFeedUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetFeedUseCase(get()) }
}