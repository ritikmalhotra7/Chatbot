package com.sample.chatbot.feat_chat.domain.repsitory

import com.sample.chatbot.feat_chat.domain.models.ChatResponse
import com.sample.chatbot.feat_core.utils.ResultState
import com.sample.chatbot.feat_core.utils.error.DataError

interface ChatRepository {
    suspend fun chatResponse(query:String): ResultState<ChatResponse, DataError>
}