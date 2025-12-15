package com.sample.chatbot.feat_chat.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sample.chatbot.feat_chat.domain.models.Message
import com.sample.chatbot.feat_chat.domain.usecases.ChatResponseUsecase
import com.sample.chatbot.feat_chat.presentation.ChatScreenAction
import com.sample.chatbot.feat_chat.utils.ChatError
import com.sample.chatbot.feat_core.utils.onError
import com.sample.chatbot.feat_core.utils.onSuccess
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ChatScreenState(
    val typedMessage: String = "",
    val messages: List<Message> = listOf(
        Message(
            text = "Hello User, Welcome Back!",
            username = "BOT",
            sentTime = "",
            isSender = false
        )
    ),
    val username: String = "Unknown",
    val isLoadingMessaged: Boolean = false
)

class ChatScreenViewModel(
    private val chatResponseUsecase: ChatResponseUsecase
) : ViewModel() {
    private val viewModelScopeContext =
        Dispatchers.IO + CoroutineExceptionHandler { coroutineContext, throwable -> throwable.printStackTrace() }

    private val mState = MutableStateFlow(ChatScreenState())
    val state = mState.asStateFlow()

    fun onTypedMessageChanged(message: String) {
        mState.value = mState.value.copy(typedMessage = message)
    }

    fun onAction(action: ChatScreenAction) {
        when (action) {
            is ChatScreenAction.OnSendQuery -> {
                val timestampMillis: Long = System.currentTimeMillis()
                val instant = java.time.Instant.ofEpochMilli(timestampMillis)
                val desiredTimeZone = java.time.ZoneId.systemDefault()
                val zonedDateTime = instant.atZone(desiredTimeZone)
                val formatter = java.time.format.DateTimeFormatter
                    .ofLocalizedDateTime(java.time.format.FormatStyle.MEDIUM)
                    .withLocale(java.util.Locale.getDefault())
                val readableDateTime = zonedDateTime.format(formatter)
                val query = Message(
                    text = state.value.typedMessage,
                    username = "User1",
                    sentTime = readableDateTime,
                    isSender = true
                )
                getResponse(state.value.typedMessage)
                mState.update {
                    it.copy(
                        messages = it.messages.toMutableList().apply { add(query) },
                        typedMessage = "",
                        isLoadingMessaged = true
                    )
                }
            }
        }
    }

    private fun getResponse(query: String) = viewModelScope.launch(viewModelScopeContext){
        chatResponseUsecase(query).onSuccess {
            val summary = it.summary
            val response = Message(
                text = summary?: ChatError.UNKNOWN_ERROR.message,
                username = "BOT",
                sentTime = "",
                isSender = false
            )
            mState.update{
                it.copy(
                    messages = it.messages.toMutableList().apply { add(response) },
                    isLoadingMessaged = false
                )
            }
        }.onError {
            val response = Message(
                text = it.message,
                username = "BOT",
                sentTime = "",
                isSender = false
            )
            mState.update{
                it.copy(
                    messages = it.messages.toMutableList().apply { add(response) },
                    isLoadingMessaged = false
                )
            }
        }
    }
}