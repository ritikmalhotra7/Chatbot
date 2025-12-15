package com.sample.chatbot.feat_chat.data.mappers

import com.sample.chatbot.feat_chat.data.remote.dto.chat_response.ChatResponseDto
import com.sample.chatbot.feat_chat.domain.models.ChatResponse

fun ChatResponseDto.toModel(): ChatResponse{
    return ChatResponse(
        summary = summary
    )
}