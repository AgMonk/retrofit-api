package kot.gin.retrofit.aria2.parameter.request

import kot.gin.retrofit.aria2.enums.Aria2Method
import java.util.*

/**
 * 多操作请求
 * @author BX-Gin
 * @since 2025/2/20 12:18
 * @param params 子请求列表，建议使用 [Aria2Method.toSubRequest] 方法构造
 * @param id String
 * @property jsonrpc String
 * @property method String
 * @property params List<MutableList<Any>>
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
open class Aria2MultiCallRequest(params: List<Aria2SubRequest>, val id: String = UUID.randomUUID().toString()) {
    val jsonrpc = "2.0"
    val method = SYSTEM_MULTICALL
    val params = listOf(params)

    companion object {
        const val SYSTEM_MULTICALL = "system.multicall"
    }
}