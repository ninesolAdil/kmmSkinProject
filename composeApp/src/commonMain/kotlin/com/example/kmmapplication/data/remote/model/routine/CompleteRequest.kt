package com.example.kmmapplication.data.remote.model.routine

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CompleteRequest(
    @SerialName("isActive")
    val isActive: Boolean
)
