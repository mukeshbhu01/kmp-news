package presentation.feed.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import core.ui.DrawScaffold
import news.features.feed.ui.generated.resources.Res
import news.features.feed.ui.generated.resources.page_title_news_feed
import org.jetbrains.compose.resources.stringResource

@Composable
fun NewsFeedScreen(
    onNewsSummary: (storyUrl: String) -> Unit
) {
    FeedScreenContent(){
        onNewsSummary(it)
    }
}

@Composable
private fun FeedScreenContent(
    onNewsSummary: (storyUrl: String) -> Unit
) {
    DrawScaffold(
        title = stringResource(Res.string.page_title_news_feed)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {

            Button(
                onClick = {
                    onNewsSummary("summary")
                }
            ){
                Text("Go to Summary")
            }
        }
    }
}