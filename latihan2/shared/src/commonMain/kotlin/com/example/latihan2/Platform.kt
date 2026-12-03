package com.example.latihan2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
