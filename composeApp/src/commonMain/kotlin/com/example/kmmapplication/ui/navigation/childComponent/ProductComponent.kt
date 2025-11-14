package com.example.kmmapplication.ui.navigation.childComponent

import com.arkivanov.decompose.ComponentContext

class ProductComponent (
    componentContext: ComponentContext,
    private val onFinished: () -> Unit
) : ComponentContext by componentContext {
    fun navigateNext() = onFinished()
}
