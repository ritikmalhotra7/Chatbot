package com.sample.chatbot.feat_auth.presentation.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sample.chatbot.feat_auth.presentation.viewModel.SplashScreenViewModel
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToNextScreen: () -> Unit) {
    val viewModel: SplashScreenViewModel =viewModel()
    val isUserLoggedIn = false

    val isVisible = remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue = if (isVisible.value) 1f else 0f,
        animationSpec = tween(durationMillis = 1000)
    )

    LaunchedEffect(key1 = true) {
        isVisible.value  = true
        delay(1500)
        onNavigateToNextScreen()
    }

    Icon(
        imageVector = Icons.Outlined.SmartToy,
        contentDescription = "Splash Screen Icon",
        modifier = Modifier.fillMaxSize().graphicsLayer(alpha = alpha).padding(32.dp)
    )
}