package com.sample.chatbot.feat_core.utils.helper

import com.sample.chatbot.feat_core.utils.ResultState
import com.sample.chatbot.feat_core.utils.error.DataError
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.ensureActive
import kotlin.coroutines.coroutineContext

suspend inline fun <reified T> responseToResult(response: HttpResponse): ResultState<T, DataError.Remote> {
    return when (response.status.value) {
        in 200..299 -> {
            try {
                ResultState.Success(response.body<T>())
            } catch (e: NoTransformationFoundException) {
                ResultState.Error(DataError.Remote.SERIALIZATION_ERROR)
            }
        }

        408 -> ResultState.Error(DataError.Remote.REQUEST_TIME_OUT)
        429 -> ResultState.Error(DataError.Remote.TOO_MANY_REQUESTS)
        in 500..599 -> ResultState.Error(DataError.Remote.SERVER_ERROR)
        else -> ResultState.Error(DataError.Remote.UNKNOWN_ERROR)
    }
}

suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse
): ResultState<T, DataError.Remote> {
    val response = try {
        execute()
    } catch (e: Exception) {
        println("error: "+ e.toString())
        return ResultState.Error(
            when (e) {
                is SocketTimeoutException -> DataError.Remote.REQUEST_TIME_OUT
                is UnresolvedAddressException -> DataError.Remote.NO_INTERNET
                else -> {
                    coroutineContext.ensureActive()
                    DataError.Remote.UNKNOWN_ERROR
                }
            }
        )
    }
    return responseToResult(response)
}