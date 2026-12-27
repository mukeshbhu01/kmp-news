package presentation.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mobile.news.feed.domain.model.NewsArticle
import com.mobile.news.feed.domain.model.NewsFeed
import com.mobile.news.feed.domain.usecase.GetFeedUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NewsViewModel(
    private val feedUseCase: GetFeedUseCase
) : ViewModel() {

    private val _uiState: MutableStateFlow<NewsUiState> = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    internal fun fetchLatestNews() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            when (val news = feedUseCase("us")) {
                is NewsFeed.Data -> handleLatestArticle(news.articles)
                is NewsFeed.Error -> handleNewsError()
            }
        }
    }

    private fun handleLatestArticle(articles: List<NewsArticle>) {
        _uiState.update {
            it.copy(isLoading = false, articles = articles)
        }
    }

    private fun handleNewsError() {
        _uiState.update {
            it.copy(isLoading = false, shouldShowError = true)
        }
    }
}

data class NewsUiState(
    val isLoading: Boolean = false,
    val articles: List<NewsArticle> = emptyList(),
    val shouldShowError: Boolean = false
)