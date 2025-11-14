package com.example.kmmapplication.data.remote.model.routine

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateRoutineResponse(
    @SerialName("data")
    val data: Data,
    @SerialName("message")
    val message: String,
    @SerialName("success")
    val success: Boolean
)

@Serializable
data class Data(
    @SerialName("routine")
    val routine: Routine,
    @SerialName("steps")
    val steps: List<Step>
)

@Serializable
data class Routine(
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("frequency")
    val frequency: String,
    @SerialName("_id")
    val id: String,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("name")
    val name: String,
    @SerialName("reminderTime")
    val reminderTime: String,
    @SerialName("routineImage")
    val routineImage: String,
    @SerialName("routineType")
    val routineType: String,
    @SerialName("steps")
    val steps: List<String>,
    @SerialName("type")
    val type: String,
    @SerialName("user")
    val user: String,
    @SerialName("__v")
    val v: Int,
    @SerialName("repeatDays")
    val repeatDays: RepeatDays?=null,


    )



