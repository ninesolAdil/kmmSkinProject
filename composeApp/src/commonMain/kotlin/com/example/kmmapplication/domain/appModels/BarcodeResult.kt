package com.example.kmmapplication.domain.appModels

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size

data class BarcodeResult(
    val boundingBox: Rect?=null,
    val imageSize: Size?=null,
    val barcodeValue:  String? =null
)
