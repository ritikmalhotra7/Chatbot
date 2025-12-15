package com.sample.chatbot.feat_auth.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sample.chatbot.feat_core.utils.Event
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginScreenState(
    val username: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val usernameError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false
)

sealed interface LoginEvents:Event{
    data object OnLoginSuccess :LoginEvents
}

class LoginScreenViewModel :ViewModel() {
    private val viewModelScopeContext =
        Dispatchers.IO + CoroutineExceptionHandler { coroutineContext, throwable -> throwable.printStackTrace() }

    private val _loginState = MutableStateFlow(LoginScreenState())
    val loginState = _loginState.asStateFlow()

    private val _eventFlow = MutableSharedFlow<Event>()
    val eventFLow get() = _eventFlow

    fun onUsernameChanged(username:String) =
        _loginState.update {
            it.copy(username = username)
        }

    fun onPasswordChanged(password:String) =
        _loginState.update {
            it.copy(password = password)
        }

    fun onTogglePassVisibility() {
        _loginState.update {
            it.copy(isPasswordVisible = !it.isPasswordVisible)
        }
    }

    fun onLogin() = viewModelScope.launch(viewModelScopeContext){
        _loginState.update {
            it.copy(isLoading = true)
        }
        delay(1000)
        _eventFlow.emit(LoginEvents.OnLoginSuccess)
        _loginState.update {
            it.copy(isLoading = false)
        }
    }
}