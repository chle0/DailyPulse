package com.ahmad.raza.dailypulse

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController =
    ComposeUIViewController {
        ComposeMultiplatformApp()
    }