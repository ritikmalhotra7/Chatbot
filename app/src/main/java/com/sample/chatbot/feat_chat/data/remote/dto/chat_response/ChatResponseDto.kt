package com.sample.chatbot.feat_chat.data.remote.dto.chat_response


import androidx.annotation.Keep
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class ChatResponseDto(
    val collection: String, // boqvendorbiddings
    val result_count: Int, // 3
    val results: List<Result>,
    val summary: String, // The analysis of the provided data is as follows:The highest bid amount is ₹68,160 from vendor "690c3761a5ccd9bd31ffc320", and the lowest bid amount is ₹47,200 from vendor "690b40f6a5ccd9bd31fe4c4b". The total number of participants in this round is 3.
    val type: String, // aggregate
    val userQuery: String // find me all the bids for round 1 of RFQ00062 with vendor name?
)