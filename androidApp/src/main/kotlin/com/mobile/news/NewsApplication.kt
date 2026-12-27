package com.mobile.news

import android.app.Application
import com.mobile.news.di.initKoin
import org.koin.android.ext.koin.androidContext

class NewsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@NewsApplication)
        }
    }
}