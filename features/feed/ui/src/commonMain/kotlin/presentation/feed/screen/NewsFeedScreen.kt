package presentation.feed.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.style.Fill
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.mobile.news.feed.domain.model.NewsArticle
import core.ui.DrawScaffold
import core.ui.ShowProgressLoader
import news.features.feed.ui.generated.resources.Res
import news.features.feed.ui.generated.resources.news_author_name
import news.features.feed.ui.generated.resources.page_title_news_feed
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import presentation.feed.NewsUiState
import presentation.feed.NewsViewModel

@Composable
fun NewsFeedScreen(
    viewModel: NewsViewModel = koinViewModel(),
    onNewsSummary: (storyUrl: String) -> Unit
) {
    val uiState: NewsUiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.fetchLatestNews()
    }
    FeedScreenContent(uiState, onNewsSummary)
}

@Composable
private fun FeedScreenContent(
    uiState: NewsUiState,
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
            if (uiState.isLoading) {
                ShowProgressLoader()
            } else {
                if (uiState.shouldShowError) {
                    ShowNewError()
                } else {
                    LatestNews(uiState.articles, onNewsSummary)
                }
            }
        }
    }
}

@Composable
private fun LatestNews(articles: List<NewsArticle>, onNewsSummary: (String) -> Unit) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        LazyColumn {
            items(articles) { article ->
                NewsContent(article) {
                    onNewsSummary(article.url)
                }
            }
        }
    }
}

@Composable
private fun NewsContent(article: NewsArticle, onOpenStory: () -> Unit) {
    Column(
        modifier = Modifier
            .padding(12.dp)
            .background(color = MaterialTheme.colorScheme.onBackground, RoundedCornerShape(12.dp))
            .clickable(onClick = {
                onOpenStory()
            })
    ) {
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            text = article.title,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) {
            AsyncImage(
                modifier = Modifier.fillMaxWidth(),
                model = article.urlToImage,
                contentDescription = article.content,
                contentScale = ContentScale.FillWidth,
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Text(
                text = article.description,
                fontSize = 16.sp,
                color = Color.White,
                maxLines = 5
            )
            Spacer(modifier = Modifier.height(12.dp))
            if (article.author.isNotEmpty()) {
                Text(
                    text = stringResource(Res.string.news_author_name, article.author),
                    color = Color.White,
                    fontSize = 12.sp,
                )
            }
            if (article.publishedAt.isNotEmpty()) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth(),
                    text = article.publishedAt,
                    fontSize = 12.sp,
                    color = Color.White
                )
            }
        }
    }
}