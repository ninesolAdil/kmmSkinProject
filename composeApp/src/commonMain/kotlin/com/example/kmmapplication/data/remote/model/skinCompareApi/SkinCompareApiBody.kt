package com.example.kmmapplication.data.remote.model.skinCompareApi

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class SkinCompareApiBody(
    @SerialName("MedicalDermatologicalHistory") val medicalDermatologicalHistory: String? = null,
    @SerialName("ProductDetail") val productDetail: String? = null,
)
