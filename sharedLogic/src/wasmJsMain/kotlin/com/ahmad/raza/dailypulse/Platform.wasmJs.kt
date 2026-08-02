package com.ahmad.raza.dailypulse

@Suppress(names = ["EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING"])
actual class Platform {
    actual val osName: String
        get() = "Web"
    actual val osVersion: String
        get() = "Web"
    actual val deviceModel: String
        get() = "Web"
    actual val density: Int
        get() = 0

    actual fun logSystemInfo() {
        println("($osName, $osVersion, $deviceModel, $density)")
    }
}