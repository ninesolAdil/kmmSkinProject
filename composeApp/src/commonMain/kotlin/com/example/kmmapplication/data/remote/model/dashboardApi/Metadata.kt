package com.example.kmmapplication.data.remote.model.dashboardApi


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Metadata(
    @SerialName("title")
    val title: String? =null
)