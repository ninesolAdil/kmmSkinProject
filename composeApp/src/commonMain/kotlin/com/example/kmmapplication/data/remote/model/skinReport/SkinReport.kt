package com.example.kmmapplication.data.remote.model.skinReport



import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class SkinReportDetails(
    @SerialName("age_prediction")
    val agePrediction: AgePrediction? = null,
    @SerialName("skin_score")
    val skinScore: SkinScore? = null,
    @SerialName("imageUrl")
    val imageUrl: String? = null
)

@Serializable
data class AgePrediction(
    @SerialName("predicted_age")
    val predictedAge: Long? = null
)

@Serializable
data class SkinScore(
    @SerialName("Skin_Health_Score")
    val skinHealthScore: String? = null,

    @SerialName("Skin_Hydration_Score")
    val skinHydrationScore: Long? = null,

    @SerialName("Acne_Index_Score")
    val acneIndexScore: Long? = null,

    @SerialName("Avg_Wrinkle_Score")
    val avgWrinkleScore: Long? = null,

    @SerialName("Details")
    val details: Details? = null,

    @SerialName("General_Recommendations")
     val generalRecommendations: List<String>? = null,

    @SerialName("Focus_area")
    val focusArea: String? = null
)


@Serializable
data class Details(
    @SerialName("Skin_Age")
    val skinAge: AcneIndex? = null,

    @SerialName("Acne_index")
    val acneIndex: AcneIndex? = null,

    @SerialName("Hydration")
    val hydration: AcneIndex? = null,

    @SerialName("Wrinkles")
    val wrinkles: AcneIndex? = null
)


@Serializable
data class AcneIndex(
    @SerialName("Type")
    val type: String? = null,

    @SerialName("Statement")
    val statement: String? = null,

    val description: String? = null,

    @SerialName("Recommendation")
    val recommendation: List<String>? = null
)
