package kot.gin.retrofit.exhentai.response.gallery

import okhttp3.HttpUrl.Companion.toHttpUrl

/**
 * @author BX-Gin
 * @since 2025/2/14 11:58
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExGalleryUri() {
    var gid = 0
    var token = ""
    val url: String
        get() = "https://exhentai.org/g/$gid/$token"

    constructor(url: String) : this() {
        val path = url.toHttpUrl().encodedPathSegments
        this.gid = path[1].toInt()
        this.token = path[2]
    }
}