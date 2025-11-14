package com.example.kmmapplication.data.remote.model.authApi

import kotlinx.serialization.Serializable


@Serializable
data class AuthTokenApiBody(
    val deviceId: String,
    val deviceType: String ="android"
)