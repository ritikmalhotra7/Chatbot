package com.sample.chatbot.feat_chat.domain.models

import java.util.UUID

data class Message(
    val id:String = UUID.randomUUID().toString(),
    val text: String,
    val username: String,
    val sentTime: String,
    val isSender :Boolean = true
)
