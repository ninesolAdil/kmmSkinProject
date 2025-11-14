package com.example.kmmapplication.domain.appModels

import androidx.compose.ui.graphics.Color

data class SkinReportDetail(
    val strokeColor: Color,
    val image: Int,
    val title:SkinReportTypeName,
    val desc: Long?,
    val type:String?
)


enum class SkinReportTypeName(val type: String){
    Empty(""),
    AGE("Skin age"),
    ACNE_INDEX("Acne index"),
    HYDRATION("Hydration"),
    WRINKLES("Wrinkles")
}