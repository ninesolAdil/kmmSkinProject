package com.example.kmmapplication.data.remote.model.chat


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LikeDislikeReq(
    @SerialName("action")
    val action: String,
    @SerialName("chatId")
    val chatId: String,
    @SerialName("promptId")
    val promptId: String,
    @SerialName("reason")
    val reason: String
)