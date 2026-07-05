package com.lmcoding.monsolde

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform