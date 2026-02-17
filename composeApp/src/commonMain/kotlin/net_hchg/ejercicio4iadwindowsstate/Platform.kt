package net_hchg.ejercicio4iadwindowsstate

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform