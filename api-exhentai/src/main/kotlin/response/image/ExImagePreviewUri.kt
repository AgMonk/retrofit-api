package kot.gin.retrofit.exhentai.response.image

import okhttp3.HttpUrl.Companion.toHttpUrl

/**
 * @author BX-Gin
 * @since 2025/2/14 10:51
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExImagePreviewUri() {
    var url = ""
    var token = ""
    var id = ""

    constructor(url: String) : this() {
        this.url = url
        url.toHttpUrl().encodedPathSegments.also {
            if (it.size >= 3) {
                token = it[1]
                id = it[2]
            }
        }
    }

}