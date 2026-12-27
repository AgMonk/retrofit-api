package kot.gin.retrofit.aria2.parameter.method

import kot.gin.retrofit.aria2.parameter.RequestParam
import kot.gin.retrofit.aria2.parameter.TaskOption

/**
 * @author BX-Gin
 * @since 2025/2/20 10:42
 */
@Suppress("MemberVisibilityCanBePrivate")
class ChangeOptionParam(
    val gid: String,
    val options: TaskOption,
) : RequestParam() {
    override fun build() = mutableListOf<Any>(gid, options)
}