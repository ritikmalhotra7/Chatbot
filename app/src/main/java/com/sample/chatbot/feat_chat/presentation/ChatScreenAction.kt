package com.sample.chatbot.feat_chat.presentation

sealed interface ChatScreenAction {
    data object OnSendQuery: ChatScreenAction
}