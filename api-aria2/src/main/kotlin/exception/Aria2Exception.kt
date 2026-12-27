package kot.gin.retrofit.aria2.exception

/**
 * @author BX-Gin
 * @since 2025/2/19 16:23
 */
class Aria2Exception : Exception() {
    var code: Int = 0
    override var message: String = ""
}