package com.example.kmmapplication.data.remote.model.searchProduct


import com.example.kmmapplication.data.remote.model.productReport.ProductRecommendation
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement


@Serializable
data class JsonProductParserWrapper(
    @SerialName("request_id")
    val requestId: String?=null,
    @SerialName("data")
    val data: JsonProductData?=null,
    @SerialName("status")
    val status: String?=null
)

@Serializable
data class JsonProductData(
    @SerialName("filters")
    val filters: List<Filter>?=null,
    @SerialName("products")
    val productRecommendations: List<ProductRecommendation>? = null,
    @SerialName("q")
    val q: String?=null,
    @SerialName("sponsored_products")
    val sponsoredProducts: List<JsonElement?>?=null
)

@Serializable
data class Filter(
    @SerialName("multivalue")
    val multivalue: Boolean?=null,
    @SerialName("title")
    val title: String?=null,
    @SerialName("values")
    val values: List<Value>?=null
)

@Serializable
data class Value(
    @SerialName("q")
    val q: String?=null,
    @SerialName("shoprs")
    val shoprs: String?=null,
    @SerialName("title")
    val title: String?=null
)