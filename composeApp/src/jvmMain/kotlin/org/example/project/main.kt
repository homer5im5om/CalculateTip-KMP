package org.example.project

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import ui.TipCalculatorScreen

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Calculate Tip Desktop"
    ) {
        TipCalculatorScreen()
    }
}