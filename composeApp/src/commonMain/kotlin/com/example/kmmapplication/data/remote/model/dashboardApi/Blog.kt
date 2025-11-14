package com.example.kmmapplication.data.remote.model.dashboardApi


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Blog(
    @SerialName("blogImage")
    val blogImage: String? =null,
    @SerialName("content")
    val content: String? =null,
    @SerialName("createdAt")
    val createdAt: String? =null,
    @SerialName("description")
    val description: String? =null,
    @SerialName("_id")
    val id: String? =null,
    @SerialName("isPublished")
    val isPublished: Boolean? =null,
    @SerialName("iv")
    val iv: String? =null,
    @SerialName("metadata")
    val metadata: Metadata? =null,
    @SerialName("title")
    val title: String? =null,
    @SerialName("updatedAt")
    val updatedAt: String? =null,
    @SerialName("__v")
    val v: Int? =null
)