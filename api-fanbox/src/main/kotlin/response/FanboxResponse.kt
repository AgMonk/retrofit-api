package kot.gin.retrofit.fanbox.response

/**
 * @author BX-Gin
 * @since 2025/2/17 14:03
 */
class FanboxResponse<T> {
    var body: T? = null
    var error: String? = null
}