package com.sample.chatbot.feat_chat.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.sharp.Send
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sample.chatbot.feat_chat.domain.models.Message
import com.sample.chatbot.feat_chat.presentation.ChatScreenAction
import com.sample.chatbot.feat_chat.presentation.components.ChatLoadingItem
import com.sample.chatbot.feat_chat.presentation.viewModel.ChatScreenState
import com.sample.chatbot.feat_chat.presentation.viewModel.ChatScreenViewModel
import com.sample.chatbot.ui.theme.PurpleGrey80

@Composable
fun ChatScreenRoot(viewModel: ChatScreenViewModel) {
    val chatScreenState by viewModel.state.collectAsStateWithLifecycle()

    ChatScreen(
        modifier = Modifier.fillMaxSize(),
        state = chatScreenState,
        onTypedMessageChange = { viewModel.onTypedMessageChanged(it) },
        action = { viewModel.onAction(it) }
    )
}

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    state: ChatScreenState,
    onTypedMessageChange: (String) -> Unit = {},
    action: (ChatScreenAction) -> Unit
) {
    Column(
        modifier = modifier
    ) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp)
        ) {
            itemsIndexed(state.messages) { index, message ->
                if (message.isSender) CurrentUserChatBubble(message)
                else OppositeUserChatBubble(message)
            }
            if (state.isLoadingMessaged) {
                item {
                    ChatLoadingItem(modifier = Modifier.padding(8.dp))
                }
            }
        }
        OutlinedTextField(
            value = state.typedMessage,
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 32.dp)
                .padding(horizontal = 16.dp),
            onValueChange = { onTypedMessageChange.invoke(it) },
            trailingIcon = {
                Icon(
                    modifier = Modifier.clickable(
                        onClick = {
                            action(ChatScreenAction.OnSendQuery)
                        }
                    ),
                    imageVector = Icons.AutoMirrored.Sharp.Send,
                    contentDescription = "Username Icon",
                )
            },
            label = { Text("Ask a Query!") },
        )
    }
}

@Composable
fun CurrentUserChatBubble(message: Message) {
    Column(modifier = Modifier.padding(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            SentTimeText(message.sentTime)
            UsernameText(message.username)
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "person icon"
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp)
                .background(PurpleGrey80, shape = RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Text(
                text = message.text,
                fontSize = 14.sp,
                color = Color.Black,
                textAlign = TextAlign.Start
            )
        }
    }
}

@Composable
fun OppositeUserChatBubble(message: Message) {
    Column(modifier = Modifier.padding(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(
                imageVector = Icons.Outlined.SmartToy,
                contentDescription = "bot icon"
            )
            UsernameText(message.username)
            SentTimeText(message.sentTime)
        }
        Text(
            text = message.text,
            fontSize = 14.sp,
            color = Color.Black,
            textAlign = TextAlign.Start,
            modifier = Modifier
                .fillMaxWidth()
        )
    }
}

@Composable
fun SentTimeText(time: String, modifier: Modifier = Modifier) {
    Text(
        text = time,
        fontSize = 12.sp,
        color = Color.Black,
        modifier = modifier.padding(horizontal = 4.dp)
    )
}

@Composable
fun UsernameText(username: String, modifier: Modifier = Modifier) {
    Text(
        text = username,
        fontSize = 12.sp,
        color = Color.Black,
        modifier = modifier.padding(horizontal = 4.dp)
    )
}