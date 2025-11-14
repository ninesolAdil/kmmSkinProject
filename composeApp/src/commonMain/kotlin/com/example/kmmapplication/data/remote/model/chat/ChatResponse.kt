package com.example.kmmapplication.data.remote.model.chat


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChatResponse(
    @SerialName("data")
    val data: Data? = null,
    @SerialName("message")
    val message: String,
    @SerialName("success")
    val success: Boolean
)

@Serializable
data class Data(
    @SerialName("chatId")
    val chatId: String,
    @SerialName("prompts")
    val prompts: List<Prompt>
)

@Serializable
data class Prompt(
    @SerialName("createdAt")
    val createdAt: Int,
    @SerialName("dislikes")
    val dislikes: Int,
    @SerialName("_id")
    val id: String,
    @SerialName("likes")
    val likes: Int,
    @SerialName("prompt")
    val prompt: String,
    @SerialName("reason")
    val reason: String,
    @SerialName("response")
    val response: String,
    @SerialName("updatedAt")
    val updatedAt: Int,

    val hasAnimated: Boolean = false // flag for controlling typing during reComposition not from Api response
)