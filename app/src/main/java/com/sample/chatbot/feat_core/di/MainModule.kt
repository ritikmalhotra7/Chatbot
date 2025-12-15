package com.sample.chatbot.feat_core.di

import com.sample.chatbot.feat_auth.presentation.viewModel.LoginScreenViewModel
import com.sample.chatbot.feat_auth.presentation.viewModel.SplashScreenViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module{
    single{
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                    isLenient = true
                    encodeDefaults = true
                })
            }
            install(HttpTimeout){
                socketTimeoutMillis = 20000L
                requestTimeoutMillis = 20000L
            }
            install(Logging){
                logger = object: Logger {
                    override fun log(message: String) {
                        println(prettyOrRaw(message))
                    }
                }
                level = LogLevel.ALL
            }
            defaultRequest {
                contentType(ContentType.Application.Json)
            }
        }
    }
    viewModel { SplashScreenViewModel() }
    viewModel { LoginScreenViewModel() }
}
private fun prettyOrRaw(text: String): String {
    return try {
        Json { prettyPrint = true }.encodeToString(
            Json.parseToJsonElement(text)
        )
    } catch (e: Exception) {
        text // fallback (request/response info)
    }
}
