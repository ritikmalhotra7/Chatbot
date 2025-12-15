package com.sample.chatbot.feat_core.utils.error

sealed interface DataError: MainError {
    enum class Remote(override val message:String): DataError{
        REQUEST_TIME_OUT("Request Time Out"),
        NO_INTERNET("No Internet"),
        TOO_MANY_REQUESTS("Too Many Requests"),
        SERVER_ERROR("Server Error"),
        SERIALIZATION_ERROR("Serilization Error"),
        UNKNOWN_ERROR("Something Went Wrong")
    }
    enum class Local(override val message: String): DataError{
        DISK_FULL("Disk Full"),
        UNKNOWN_ERROR("Something Went Wrong")
    }
}