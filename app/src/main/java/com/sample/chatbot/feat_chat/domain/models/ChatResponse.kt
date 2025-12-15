package com.sample.chatbot.feat_chat.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class ChatResponse(
    val summary:String?
)
