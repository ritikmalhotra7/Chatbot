package com.sample.chatbot.feat_chat.di

import com.sample.chatbot.feat_chat.data.remote.ChatApiService
import com.sample.chatbot.feat_chat.data.remote.ChatApiServiceImpl
import com.sample.chatbot.feat_chat.data.repository.ChatRepositoryImpl
import com.sample.chatbot.feat_chat.domain.repsitory.ChatRepository
import com.sample.chatbot.feat_chat.domain.usecases.ChatResponseUsecase
import com.sample.chatbot.feat_chat.presentation.viewModel.ChatScreenViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val chatModule = module{
    single<ChatApiService> { ChatApiServiceImpl(client = get()) }
    single<ChatRepository> { ChatRepositoryImpl(chatService = get()) }
    single<ChatResponseUsecase> { ChatResponseUsecase(repo = get()) }
    viewModel { ChatScreenViewModel(chatResponseUsecase = get()) }
}