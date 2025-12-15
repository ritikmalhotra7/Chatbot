package com.sample.chatbot.feat_chat.data.remote

import com.sample.chatbot.BuildConfig
import com.sample.chatbot.feat_chat.data.remote.dto.chat_response.ChatResponseDto
import com.sample.chatbot.feat_chat.data.remote.dto.chat_response.chat_request.ChatRequestDto
import com.sample.chatbot.feat_core.utils.ResultState
import com.sample.chatbot.feat_core.utils.error.DataError
import com.sample.chatbot.feat_core.utils.helper.safeCall
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class ChatApiServiceImpl(private val client: HttpClient) : ChatApiService {
    override suspend fun getResponse(query: String): ResultState<ChatResponseDto, DataError> {
        return safeCall {
            client.post(urlString = BuildConfig.BASE_URL.plus("/message")){
                setBody(ChatRequestDto(query))
            }
        }
    }
}