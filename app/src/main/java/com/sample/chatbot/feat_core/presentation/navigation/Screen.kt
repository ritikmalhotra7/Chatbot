package com.sample.chatbot.feat_core.presentation.navigation

sealed class Screen(val route:String){
    data object SplashScreen:Screen(route = "splash_screen")
    data object LoginScreen:Screen(route = "login_screen")
    data object ChatScreen:Screen("chat_screen")
}