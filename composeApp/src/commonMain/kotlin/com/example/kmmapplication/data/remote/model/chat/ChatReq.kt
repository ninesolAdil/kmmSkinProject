package com.example.kmmapplication.data.remote.model.chat


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChatReq(
    @SerialName("prompt")
    val prompt: String
)