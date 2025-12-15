package com.sample.chatbot.feat_chat.utils

import com.sample.chatbot.feat_core.utils.error.MainError

enum class ChatError(override val message: String): MainError {
    EMPTY_QUERY("Query cannot be empty"),
    NO_RESPONSE("Something went wrong"),
    UNKNOWN_ERROR("Something Went Wrong")
}