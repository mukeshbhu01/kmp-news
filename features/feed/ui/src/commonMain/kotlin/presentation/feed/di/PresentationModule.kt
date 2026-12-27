package presentation.feed.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import presentation.feed.NewsViewModel

val presentationModule = module {
    viewModelOf(::NewsViewModel)
}