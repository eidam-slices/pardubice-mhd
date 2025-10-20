package cz.eidam.pardubice_mhd

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform