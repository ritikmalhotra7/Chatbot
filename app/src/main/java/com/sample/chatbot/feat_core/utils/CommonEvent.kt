package com.sample.chatbot.feat_core.utils

sealed interface CommonEvent:Event {
    data object OnNavigateBack: CommonEvent
}