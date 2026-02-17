package net_hchg.ejercicio4iadwindowsstate

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "ejercicio4iadwindowsstate",
    ) {
        App()
    }
}