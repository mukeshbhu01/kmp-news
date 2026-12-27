package network

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttpConfig
import io.ktor.client.engine.okhttp.OkHttpEngine

actual fun httpClientEngin(): HttpClientEngine {
    return OkHttpEngine(OkHttpConfig())
}