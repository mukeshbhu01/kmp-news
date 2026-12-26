package com.mobile.news.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import presentation.feed.screen.NewsFeedScreen
import presentation.summary.screen.NewsSummaryScreen

@Composable
fun NewsNavigation() {
    val backStack = rememberNavBackStack(config, NewsFeed)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<NewsFeed> {
                NewsFeedScreen { storyUrl ->
                    backStack.add(NewsSummary(storyUrl = storyUrl))
                }
            }
            entry<NewsSummary> { key ->
                NewsSummaryScreen(key.storyUrl, onStoryBack = { backStack.removeLastOrNull() })
            }
        }
    )
}