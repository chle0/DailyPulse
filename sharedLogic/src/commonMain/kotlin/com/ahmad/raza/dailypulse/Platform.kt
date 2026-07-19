package com.ahmad.raza.dailypulse

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform