package cz.eidam.pardubice_mhd

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "PardubiceMHD",
    ) {
        App()
    }
}