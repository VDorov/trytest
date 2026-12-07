package org.example.trytest

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
