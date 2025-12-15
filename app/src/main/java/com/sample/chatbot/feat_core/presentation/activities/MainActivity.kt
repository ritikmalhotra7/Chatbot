package com.sample.chatbot.feat_core.presentation.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarHost
import androidx.compose.material.SnackbarHostState
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.sample.chatbot.feat_core.presentation.navigation.NavGraph
import com.sample.chatbot.ui.theme.ChatbotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val scaffoldState = rememberScaffoldState()
            val snackbarHostState = remember{SnackbarHostState()}
            val scope = rememberCoroutineScope()

            ChatbotTheme {
                Scaffold(
                    scaffoldState = scaffoldState,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState)},
                    modifier = Modifier.fillMaxSize().systemBarsPadding()
                ) {padding ->
                    NavGraph(navController = navController,modifier = Modifier.padding(padding))
                }
            }
        }
    }
}