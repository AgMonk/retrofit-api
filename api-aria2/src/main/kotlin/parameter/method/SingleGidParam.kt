package kot.gin.retrofit.aria2.parameter.method

import kot.gin.retrofit.aria2.parameter.RequestParam

/**
 * @author BX-Gin
 * @since 2025/2/19 16:53
 */
data class SingleGidParam(
    val gid: String,
) : RequestParam() {
    override fun build() = mutableListOf<Any>(gid)
}
