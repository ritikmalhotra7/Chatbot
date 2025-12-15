package com.sample.chatbot.feat_core.utils

import com.sample.chatbot.feat_core.utils.error.MainError

sealed interface ResultState<out T,out E: MainError> {
    data class Success<out T>(val data: T): ResultState<T,Nothing>
    data class Error<out E: com.sample.chatbot.feat_core.utils.error.MainError>(val error: E): ResultState<Nothing,E>
}

inline fun <T, E: MainError, R> ResultState<T, E>.map(map: (T) -> R): ResultState<R, E> {
    return when(this) {
        is ResultState.Error -> ResultState.Error(error)
        is ResultState.Success -> ResultState.Success(map(data))
    }
}

fun <T, E: MainError> ResultState<T, E>.asEmptyDataResult(): EmptyResult<E> {
    return map {  }
}

inline fun <T, E: MainError> ResultState<T, E>. onSuccess(action: (T) -> Unit):ResultState<T, E> {
    return when(this) {
        is ResultState.Error -> this
        is ResultState.Success -> {
            action(data)
            this
        }
    }
}
inline fun <T, E: MainError> ResultState<T, E>.onError(action: (E) -> Unit): ResultState<T, E> {
    return when(this) {
        is ResultState.Error -> {
            action(error)
            this
        }
        is ResultState.Success -> this
    }
}

typealias EmptyResult<E> = ResultState<Unit, E>