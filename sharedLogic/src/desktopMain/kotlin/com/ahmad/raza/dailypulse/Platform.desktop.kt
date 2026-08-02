package com.ahmad.raza.dailypulse

@Suppress(names = ["EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING"])
actual class Platform {
    actual val osName: String
        get() = System.getProperty("os.name") ?: "Desktop"
    actual val osVersion: String
        get() = System.getProperty("os.version") ?: "---"
    actual val deviceModel: String
        get() = "${System.getProperty("os.arch")} (${hostname()})"
    actual val density: Int
        get() = java.awt.Toolkit.getDefaultToolkit().screenResolution

    actual fun logSystemInfo() {
        println("($osName, $osVersion, $deviceModel, $density)")
    }

    private fun hostname(): String = try {
        java.net.InetAddress.getLocalHost().hostName
    } catch (_: Exception) {
        "Unknown"
    }
}