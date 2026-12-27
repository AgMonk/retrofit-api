package kot.gin.retrofit.aria2.parameter.method

import kot.gin.retrofit.aria2.enums.Aria2How
import kot.gin.retrofit.aria2.parameter.RequestParam

/**
 * 改变下载任务的位置参数
 * @author BX-Gin
 * @since 2025/2/20 10:27
 * @param gid String
 * @param position 位置
 * @param how 位置表示的相对位置
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ChangePositionParam(
    val gid: String,
    val position: Int,
    val how: Aria2How,
) : RequestParam() {
    override fun build() = mutableListOf<Any>(gid, position, how)
}
