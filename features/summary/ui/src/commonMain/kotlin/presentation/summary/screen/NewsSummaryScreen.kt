package presentation.summary.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import core.ui.DrawScaffold
import news.features.summary.ui.generated.resources.Res
import news.features.summary.ui.generated.resources.page_title_news_summary
import org.jetbrains.compose.resources.stringResource

@Composable
fun NewsSummaryScreen(
    storyUrl: String,
    onStoryBack: () -> Unit
) {
    SummaryScreenContent(storyUrl, onStoryBack)
}

@Composable
private fun SummaryScreenContent(storyUrl: String, onStoryBack: () -> Unit) {
    DrawScaffold(
        title = stringResource(Res.string.page_title_news_summary),
        enableBack = true,
        onNavigateUp = onStoryBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            NewsWebView(
                url = storyUrl
            )
        }
    }
}