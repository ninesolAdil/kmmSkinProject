package com.example.kmmapplication.data.remote.model.routine


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
//use multiple
@Serializable
data class NewProduct(
    @SerialName("description")
    val description: String,
    @SerialName("_id")
    val id: String,
    @SerialName("image")
    val image: String,
    @SerialName("name")
    val name: String
)