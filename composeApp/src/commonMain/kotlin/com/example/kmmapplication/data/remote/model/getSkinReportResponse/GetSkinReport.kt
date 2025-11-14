package com.example.kmmapplication.data.remote.model.getSkinReportResponse


import com.example.kmmapplication.data.remote.model.productReport.ProductRecommendation
import com.example.kmmapplication.data.remote.model.skinReport.SkinReportDetails
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement


@Serializable
data class GetSkinReport(

    @SerialName("data")
    val `data`: JsonElement? = null,
    @SerialName("status")
    val status: Boolean? = null
)


@Serializable
data class SkinReportData(
    @SerialName("__v") val v: Int? = null,
    @SerialName("createdAt")
    val createdAt: String? = null,
    @SerialName("_id")
    val id: String? = null,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    @SerialName("product_recommendations")
    val productRecommendations: List<ProductRecommendation>? = null,
    @SerialName("scoreComparison")
    val scoreComparison: ScoreComparison? = null,
    @SerialName("skinReport")
    val skinReport: SkinReportDetails? = null,
    @SerialName("skinScore")
    val skinScore: Int? = null,
    @SerialName("streak")
    val streak: Int? = null,
    @SerialName("updatedAt")
    val updatedAt: String? = null,
    @SerialName("userId")
    val userId: String? = null,

    )

@Serializable
data class ScoreComparison(
    @SerialName("currentScore")
    val currentScore: Int,
    @SerialName("points")
    val points: Int,
    @SerialName("previousScore")
    val previousScore: Int,
    @SerialName("status")
    val status: String
)