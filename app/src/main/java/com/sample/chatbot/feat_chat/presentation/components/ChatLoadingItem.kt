package com.sample.chatbot.feat_chat.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ChatLoadingItem(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth().alpha(0.6f),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Outlined.SmartToy,
            contentDescription = "bot icon"
        )
        Text(modifier = Modifier.padding(horizontal = 8.dp), text = "Getting Data...", style = androidx.compose.ui.text.TextStyle(fontSize = 14.sp))
        CircularProgressIndicator(
            modifier = Modifier.size(12.dp),
            strokeWidth = 0.5.dp
        )
    }
}