package com.sample.chatbot.feat_chat.data.remote.dto.chat_response


import androidx.annotation.Keep
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class Result(
    val _id: String, // 69258b872cb194a7ff31c646
    val amount: Float, // 68160
    val createdAt: String, // 2025-11-25T10:57:11.356Z
    val description: String, // xyz
    val quantity: Int, // 8000
    val rate: Double, // 8.52
    val round: Int, // 1
    val uom: String, // kg
    val vendorId: String // 690c3761a5ccd9bd31ffc320
)