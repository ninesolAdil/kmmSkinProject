package com.example.kmmapplication.data.remote.model.onboardingResponse


import com.example.kmmapplication.data.remote.model.skinReport.SkinReportDetails
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class OnBoardingApiResponse(
    val status: Boolean? = null,
    val message: String? = null,
    val data: OnBoardingData? = null
)




@Serializable
data class OnBoardingData(
     val v: Long? = null,
    @SerialName("_id")
    val id: String? = null,

    @SerialName("userId")
    val userID: String? = null,

    val gender: String? = null,
    val isPregnant: String? = null,
    val ageBracket: String? = null,
    val ethnicity: List<String>? = null,
    val skinConcerns: List<String>? = null,
    val skinSensitivity: String? = null,
    val sunExposure: String? = null,
    val routinePreference: String? = null,
    val ingredientsToAvoid: List<String>? = null,
    val effortLevel: String? = null,
    val benefitsDesired: List<String>? = null,
    val skinTodayConcerns: List<String>? = null,
    val skinTodaySensitivity: String? = null,
    val skinTodayTiredness: String? = null,
    val skinTodayStressLevel: String? = null,
    val skinScore: Long? = null,
    val skinReport: SkinReportDetails? = null,
    val completedAt: String? = null,
    val createdAt: String? = null,
    val updatedAt: String? = null,


    )








