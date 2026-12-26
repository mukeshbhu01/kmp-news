package com.mobile.news.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Serializable
data object NewsFeed : NavKey

@Serializable
data class NewsSummary(val storyUrl: String) : NavKey

internal val config = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(NewsFeed::class, NewsFeed.serializer())
            subclass(NewsSummary::class, NewsSummary.serializer())
        }
    }
}