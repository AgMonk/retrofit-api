package kot.gin.retrofit.aria2.parameter

/**
 * 请求参数
 * @author BX-Gin
 * @since 2025/2/19 15:35
 */
abstract class RequestParam {
    abstract fun build(): List<Any>
}