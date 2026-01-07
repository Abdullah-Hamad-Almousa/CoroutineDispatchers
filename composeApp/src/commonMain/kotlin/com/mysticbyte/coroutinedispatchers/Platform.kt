package com.mysticbyte.coroutinedispatchers

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform