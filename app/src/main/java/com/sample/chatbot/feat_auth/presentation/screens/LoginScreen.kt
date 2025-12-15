package com.sample.chatbot.feat_auth.presentation.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sample.chatbot.feat_auth.presentation.viewModel.LoginEvents
import com.sample.chatbot.feat_auth.presentation.viewModel.LoginScreenViewModel
import com.sample.chatbot.ui.theme.PurpleGrey80

@Composable
fun LoginScreen(onLogin:() -> Unit) {
    val viewModel: LoginScreenViewModel = viewModel()
    val focusManager = LocalFocusManager.current

    val loginScreenState by viewModel.loginState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        viewModel.eventFLow.collect{state->
            when(state){
                LoginEvents.OnLoginSuccess-> onLogin()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            modifier = Modifier
                .fillMaxWidth()
                .height(88.dp),
            imageVector = Icons.Outlined.SmartToy,
            contentDescription = "App Logo"
        )
        Text(
            text = "Welcome To Login",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier
                .padding(8.dp)
        )
        Spacer(modifier = Modifier.height(80.dp))
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 40.dp),
            value = loginScreenState.username,
            onValueChange = viewModel::onUsernameChanged,
            label = { Text("Username") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person, // Email icon
                    contentDescription = "Username Icon"
                )
            },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Next // Shows the "Next" button on the keyboard
            ),
            keyboardActions = KeyboardActions(
                onNext = {
                    focusManager.moveFocus(FocusDirection.Down)
                }
            )
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 40.dp),
            value = loginScreenState.password,
            onValueChange = viewModel::onPasswordChanged,
            label = { Text("Password") },
            visualTransformation = if (loginScreenState.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Lock, // Email icon
                    contentDescription = "Email Icon"
                )
            },
            trailingIcon = {
                val icon =
                    if (loginScreenState.isPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility
                val description = if (loginScreenState.isPasswordVisible) "Hide Password" else "Show Password"
                Icon(imageVector = icon, contentDescription = description,
                    modifier = Modifier.clickable {
                        viewModel.onTogglePassVisibility()
                    }
                )
            },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done // Shows the "Next" button on the keyboard
            ),
            keyboardActions = KeyboardActions(
                onNext = {
                    focusManager.clearFocus()
                }
            )
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = viewModel::onLogin,
            modifier = Modifier
                .height(48.dp).animateContentSize().align(Alignment.End),
            shape = RoundedCornerShape(8.dp),
            enabled = !loginScreenState.isLoading,
        ) {
            Text(text = "LOGIN", fontSize = 20.sp, textAlign = TextAlign.Center)
            if(loginScreenState.isLoading) {
                Spacer(modifier = Modifier.width(16.dp))
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = PurpleGrey80
                )
            }
        }
    }
}