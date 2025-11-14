package com.example.skincarecompose.data.remote.model.dashboardApi


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ScoreComparison(
    @SerialName("currentScore")
    val currentScore: Int? = null,
    @SerialName("points")
    val points: Int? = null,
    @SerialName("previousScore")
    val previousScore: Int? = null,
    @SerialName("status")
    val status: String? = null
)