package com.bigong.subdiet

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform