package com.varas.shopapp.data.remote

import com.varas.shopapp.BuildConfig

/**
 * Convierte la ruta relativa que ShopAPI devuelve en `image_url` / `avatar_url`
 * ("/media/products/x.jpg") en una URL absoluta que Coil pueda descargar.
 */
fun resolveMediaUrl(path: String?): String? {
    if (path.isNullOrBlank()) return null
    if (path.startsWith("http://") || path.startsWith("https://")) return path

    val origin = BuildConfig.API_BASE_URL.trimEnd('/').removeSuffix("/api")
    return origin + if (path.startsWith("/")) path else "/$path"
}
