package com.example.kmmapplication.data.remote.model.routine


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

//use multiple
@Serializable
data class Step(
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("description")
    val description: String,
    @SerialName("_id")
    val id: String,
    @SerialName("image")
    val image: String,
    @SerialName("isCompleted")
    val isCompleted: Boolean,
    @SerialName("newProduct")
    val newProduct: List<NewProduct>,
    @SerialName("order")
    val order: Int,
    @SerialName("product")
    val product: String,
    @SerialName("productImage")
    val productImage: String,
    @SerialName("productName")
    val productName: String,
    @SerialName("productType")
    val productType: String,
    @SerialName("routine")
    val routine: String,
    @SerialName("stepType")
    val stepType: String,   //stepname
    @SerialName("__v")
    val v: Int
)