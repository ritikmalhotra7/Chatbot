package com.sample.chatbot.feat_chat.domain.usecases

import com.sample.chatbot.feat_chat.domain.models.ChatResponse
import com.sample.chatbot.feat_chat.domain.repsitory.ChatRepository
import com.sample.chatbot.feat_chat.utils.ChatError
import com.sample.chatbot.feat_core.utils.ResultState
import com.sample.chatbot.feat_core.utils.error.MainError

class ChatResponseUsecase(private val repo: ChatRepository) {
    suspend operator fun invoke(query:String): ResultState<ChatResponse, MainError>{
        if(query.isNullOrBlank()) return ResultState.Error(ChatError.EMPTY_QUERY)
        return repo.chatResponse(query)
    }
}