package kot.gin.retrofit.aria2.parameter.method

import kot.gin.retrofit.aria2.parameter.RequestParam
import kot.gin.retrofit.aria2.response.DownloadTask

/**
 * @author BX-Gin
 * @since 2025/2/19 15:47
 * @param keys 属性名，从 [DownloadTask] 的字段名中选择
 * @constructor
 */
data class TellActiveParam(
    val keys: List<String>? = null,
) : RequestParam() {
    override fun build() = mutableListOf<Any>().apply { if (!keys.isNullOrEmpty()) add(keys) }
}