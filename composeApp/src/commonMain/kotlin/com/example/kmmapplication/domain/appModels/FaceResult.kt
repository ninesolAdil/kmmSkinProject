package com.example.kmmapplication.domain.appModels



import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size

data class FaceResult(
    val faceVisible: Boolean = false,
    val faceNeutralExpression: Boolean = false,
    val leftEyeOpen: Boolean = false,
    val rightEyeOpen: Boolean = false,
    val headPosition: HeadPosition = HeadPosition(),
    val onFacesDetected: List<Pair<Rect, Size>>  = emptyList()

) {
    val requirementsMeet: Boolean
        get() = faceVisible && faceNeutralExpression && leftEyeOpen
                && rightEyeOpen && headPosition.isValid
}
