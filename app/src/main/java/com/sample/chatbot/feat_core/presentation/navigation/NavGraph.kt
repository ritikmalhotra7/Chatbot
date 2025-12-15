package com.sample.chatbot.feat_core.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sample.chatbot.feat_auth.presentation.screens.LoginScreen
import com.sample.chatbot.feat_auth.presentation.screens.SplashScreen
import com.sample.chatbot.feat_chat.presentation.screen.ChatScreenRoot
import com.sample.chatbot.feat_chat.presentation.viewModel.ChatScreenViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.SplashScreen.route,
        modifier = modifier
    ) {
        composable(Screen.SplashScreen.route) {
            SplashScreen(
                onNavigateToNextScreen = {
                    navController.navigate(Screen.LoginScreen.route) {
                        popUpTo(Screen.SplashScreen.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.LoginScreen.route) {
            LoginScreen(
                onLogin = {
                    navController.navigate(Screen.ChatScreen.route) {
                        popUpTo(Screen.LoginScreen.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.ChatScreen.route) {
            val viewModel = koinViewModel<ChatScreenViewModel>()
            ChatScreenRoot(viewModel)
        }
    }
}