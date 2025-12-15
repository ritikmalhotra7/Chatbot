package com.sample.chatbot.feat_chat.data.repository

import com.sample.chatbot.feat_chat.data.mappers.toModel
import com.sample.chatbot.feat_chat.data.remote.ChatApiService
import com.sample.chatbot.feat_chat.domain.models.ChatResponse
import com.sample.chatbot.feat_chat.domain.repsitory.ChatRepository
import com.sample.chatbot.feat_core.utils.ResultState
import com.sample.chatbot.feat_core.utils.error.DataError
import com.sample.chatbot.feat_core.utils.map

class ChatRepositoryImpl(private val chatService: ChatApiService) : ChatRepository{
    override suspend fun chatResponse(query: String): ResultState<ChatResponse, DataError> {
        return chatService.getResponse(query).map{
            it.toModel()
        }
    }
}