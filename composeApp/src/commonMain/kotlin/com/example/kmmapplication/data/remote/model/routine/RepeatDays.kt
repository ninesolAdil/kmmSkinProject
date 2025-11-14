package com.example.kmmapplication.data.remote.model.routine


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
//use multiple
@Serializable
data class RepeatDays(
    @SerialName("friday")
    val friday: Boolean,
    @SerialName("monday")
    val monday: Boolean,
    @SerialName("saturday")
    val saturday: Boolean,
    @SerialName("sunday")
    val sunday: Boolean,
    @SerialName("thursday")
    val thursday: Boolean,
    @SerialName("tuesday")
    val tuesday: Boolean,
    @SerialName("wednesday")
    val wednesday: Boolean
)