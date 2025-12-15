package com.sample.chatbot.feat_chat.data.remote.dto.chat_response.chat_request

import kotlinx.serialization.Serializable

@Serializable
data class ChatRequestDto(
    val query:String
)
