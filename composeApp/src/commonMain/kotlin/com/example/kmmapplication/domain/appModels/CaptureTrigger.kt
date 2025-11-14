package com.example.kmmapplication.domain.appModels


data class CaptureTrigger(val state: Boolean = false, val button: ButtonName? = null)
enum class ButtonName( button: String?) {
    CameraBtn("Camera"),
    InvalidFaceBtn("InvalidFace"),
    ApiBtn("Api"),
    PhotoPickerBtn("PhotoPicker"),
    HitApiNow("HitApiNow"),

//    HitApiNow("HitApiNow")
}
