package presentation.summary.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import core.ui.DrawScaffold
import news.features.summary.generated.resources.Res
import news.features.summary.generated.resources.page_title_news_summary
import org.jetbrains.compose.resources.stringResource

@Composable
fun NewsSummaryScreen(
    storyUrl: String,
    onStoryBack: () -> Unit
) {
    SummaryScreenContent()
}


@Composable
private fun SummaryScreenContent() {
    DrawScaffold(
        title = stringResource(Res.string.page_title_news_summary)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {

        }
    }
}