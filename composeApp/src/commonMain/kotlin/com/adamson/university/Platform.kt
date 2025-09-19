package com.adamson.university

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform