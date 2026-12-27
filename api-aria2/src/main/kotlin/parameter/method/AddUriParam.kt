package kot.gin.retrofit.aria2.parameter.method

import kot.gin.retrofit.aria2.parameter.RequestParam
import kot.gin.retrofit.aria2.parameter.TaskOption

/**
 * @author BX-Gin
 * @since 2025/2/19 15:31
 */
data class AddUriParam(
    val uris: List<String>,
    val options: TaskOption? = null,
    val position: Int? = null,
) : RequestParam() {
    override fun build() = mutableListOf<Any>(uris).apply {
        if (options != null) add(options)
        if (position != null) add(position)
    }
}