package com.sample.chatbot.feat_chat.data.remote

import com.sample.chatbot.feat_chat.data.remote.dto.chat_response.ChatResponseDto
import com.sample.chatbot.feat_core.utils.ResultState
import com.sample.chatbot.feat_core.utils.error.DataError

interface ChatApiService {
    suspend fun getResponse(query:String): ResultState<ChatResponseDto, DataError>
}