package com.mobile.news.di

import com.mobile.news.feed.domain.di.domainModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.includes
import presentation.feed.di.presentationModule

fun initKoin(config: KoinAppDeclaration? = null) {    startKoin {
        modules(
            presentationModule,
            domainModule,
            dataModule
        )
    }
}