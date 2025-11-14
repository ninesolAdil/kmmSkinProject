package com.example.kmmapplication.data.remote.model.authApi

import com.example.kmmapplication.data.remote.model.onboardingResponse.OnBoardingData
import kotlinx.serialization.Serializable

@Serializable
data class AuthTokenApiResponse(
    val `data`: AuthTokenData
)

@Serializable
data class AuthTokenData(
    val isOnBoarded: Boolean,
    val message: String,
    val success: Boolean,
    val userId: String? = null,
    val token: String,
    val deviveId: String?=null,
    val onboarding: OnBoardingData? = null
)