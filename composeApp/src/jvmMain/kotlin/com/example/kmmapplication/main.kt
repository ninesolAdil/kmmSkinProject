package com.example.kmmapplication

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.Lifecycle
import com.arkivanov.essenty.lifecycle.LifecycleOwner
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.example.kmmapplication.ui.navigation.RootComponent

fun main() = application {

    val root = remember { RootComponent(DefaultComponentContext(LifecycleRegistry())) }
    Window(
        onCloseRequest = ::exitApplication,
        title = "KmmApplication",
    ) {
        App(root)
    }
}
