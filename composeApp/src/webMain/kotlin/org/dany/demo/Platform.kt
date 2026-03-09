package org.dany.demo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform