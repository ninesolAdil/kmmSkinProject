package com.example.kmmapplication.data.remote.model.routine

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateRoutineRequest(
    @SerialName("frequency")
    val frequency: String,
    @SerialName("name")
    val name: String,
    @SerialName("routineImage")
    val routineImage: String?,
    @SerialName("startDate")
    val startDate: String="2025-09-22",
    @SerialName("endDate")
    val endDate: String="2025-09-25",
    @SerialName("reminderTime")
    val reminderTime: String,
    @SerialName("repeatDays")
    val repeatDays: RepeatDays? = null, // ✅ Daily only
    @SerialName("weeklyDay")
    val weeklyDay: String? = null,      // ✅ Weekly only
    @SerialName("dayOfMonth")
    val dayOfMonth: Int? = null,        // ✅ Monthly only
    @SerialName("routineType")
    val routineType: String,
    @SerialName("stepType")
    val stepType: String,
    @SerialName("steps")
    val steps: List<StepReq>
)
/*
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
)*/

@Serializable
data class StepReq(
    @SerialName("description")
    val description: String,
    @SerialName("order")
    val order: Int,
    @SerialName("stepProductImage")
    val stepProductImage: String?,
    @SerialName("image")
    val stepProductImageUrl: String?,
    @SerialName("stepProductName")
    val stepProductName: String,
    @SerialName("stepType")
    val stepType: String
)