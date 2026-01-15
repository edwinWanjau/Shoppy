package com.devmugo.shoppy

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform