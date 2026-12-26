package com.mobile.news

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.mobile.news.navigation.NewsNavigation

@Composable
fun NewsApp() {
    MaterialTheme {
        NewsNavigation()
    }
}