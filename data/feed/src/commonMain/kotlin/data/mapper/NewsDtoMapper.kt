package data.mapper

import com.mobile.news.feed.domain.model.NewsArticle
import com.mobile.news.feed.domain.model.NewsSource
import data.source.dto.Article
import data.source.dto.Source

internal fun Article.toNewsArticle() = NewsArticle(
    source = source.toNewsSource(),
    author = author.orEmpty(),
    title = title.orEmpty(),
    description = description.orEmpty(),
    url = url.orEmpty(),
    urlToImage = urlToImage.orEmpty(),
    publishedAt = publishedAt.orEmpty(),
    content = content.orEmpty()
)

internal fun Source.toNewsSource() = NewsSource(
    id = id.orEmpty(),
    name = name.orEmpty()
)