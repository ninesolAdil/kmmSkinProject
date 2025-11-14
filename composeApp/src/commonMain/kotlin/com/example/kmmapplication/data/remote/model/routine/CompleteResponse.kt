package com.example.kmmapplication.data.remote.model.routine


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CompleteResponse(
    @SerialName("message")
    val message: String,
    @SerialName("success")
    val success: Boolean,
    @SerialName("routine")
    val routine: Complete,
)

@Serializable
data class Complete(
    @SerialName("_id")
    val id: String,
    @SerialName("isActive")
    val isActive: Boolean,
)