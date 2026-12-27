package kot.gin.retrofit.aria2.parameter.method

import kot.gin.retrofit.aria2.parameter.RequestParam
import kot.gin.retrofit.aria2.response.DownloadTask

/**
 * @author BX-Gin
 * @since 2025/2/19 15:47
 * @param offset 偏移量
 * @param num 一次获取的条数
 * @param keys 属性名，从 [DownloadTask] 的字段名中选择
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
data class TellWaitingParam(
    val offset: Int = -1,
    val num: Int = 1000,
    val keys: List<String>? = null,
) : RequestParam() {
    override fun build() = mutableListOf<Any>(offset, num).apply { if (!keys.isNullOrEmpty()) add(keys) }
}