package com.sample.chatbot.feat_core.presentation

import android.app.Application
import com.sample.chatbot.feat_chat.di.chatModule
import com.sample.chatbot.feat_core.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class App:Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@App)
            modules(appModule,chatModule)
        }
    }
}