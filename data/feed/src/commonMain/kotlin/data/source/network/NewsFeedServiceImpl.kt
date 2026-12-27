package data.source.network

import data.source.dto.LatestNewsResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.http.URLProtocol
import io.ktor.http.appendPathSegments
import io.ktor.http.buildUrl
import io.ktor.http.isSuccess
import org.koin.core.logger.Logger

class NewsFeedServiceImpl(
    private val httpClient: HttpClient,
) : NewsFeedService {
    override suspend fun getLatestNews(country: String): Result<LatestNewsResponse> {
        val queryUrl = buildUrl {
            protocol = URLProtocol.HTTPS
            host = BASE_URL
            appendPathSegments("v2", "top-headlines")
            parameters.append("apiKey", API_KEY)
            parameters.append("country", country)
        }

        return try {
            val response: HttpResponse = httpClient.get(queryUrl)
            if (response.status.isSuccess()) {
                Result.success(response.body<LatestNewsResponse>())
            } else {
                Result.failure(Exception("Something went wrong"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private companion object {
        const val BASE_URL = "newsapi.org"
        const val API_KEY = "df5ecad77d1f43a7910091f432eb6a9c"
    }
}