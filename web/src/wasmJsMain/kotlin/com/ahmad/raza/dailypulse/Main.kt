package com.ahmad.raza.dailypulse

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.ComposeViewport
import com.ahmad.raza.dailypulse.di.initKoin
import org.jetbrains.skiko.wasm.onWasmReady

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    initKoin()

    onWasmReady {
        ComposeViewport("DailyPulse") {
            Surface(modifier = Modifier.fillMaxSize()) {
                ComposeMultiplatformApp()
            }
        }
    }
}