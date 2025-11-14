package com.example.kmmapplication.data.remote.model.routine


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


/*@Serializable
class GetRoutine : ArrayList<GetRoutineItem>()*/

typealias GetRoutine = List<GetRoutineItem>

@Serializable
data class GetRoutineItem(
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
    @SerialName("repeatDays")
    val repeatDays: RepeatDays? = null,
    @SerialName("routineImage")
    val routineImage: String,
    @SerialName("routineType")
    val routineType: String,
    @SerialName("steps")
    val steps: List<Step>,
    @SerialName("type")
    val type: String,
    @SerialName("user")
    val user: String,
    @SerialName("__v")
    val v: Int,
    @SerialName("weeklyDay")
    val weeklyDay: String? = null


)