package  kot.gin.retrofit.pixiv.response

/**
 * @author BX-Gin
 * @since 2025/2/5 16:44
 */
class PixivResponse<T> {
    var error = false
    var message = ""
    var body: T? = null
}