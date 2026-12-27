package kot.gin.retrofit.aria2.parameter.request

import kot.gin.retrofit.aria2.enums.Aria2Method
import kot.gin.retrofit.aria2.parameter.RequestParam
import kot.gin.retrofit.aria2.response.Aria2Response
import java.util.*

/**
 * Aria2请求Body
 * @author BX-Gin
 * @since 2025/2/19 14:53
 * @param method 操作方法名, 以"aria2."开头, 见 [官方文档](https://aria2.github.io/manual/en/html/aria2c.html#methods)
 * @param params 操作参数
 * @param id 自定义请求ID，操作成功后会在 [Aria2Response.id] 原样返回, 用以标记请求和响应的对应关系
 * @property jsonrpc 固定值
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
data class Aria2Request(
    val method: String,
    val params: List<Any> = listOf(),
    val id: String = UUID.randomUUID().toString(),
) {
    val jsonrpc = "2.0"

    constructor(
        method: Aria2Method<*>,
        params: List<Any> = listOf(),
        id: String = UUID.randomUUID().toString(),
    ) : this(method.name, params, id)

    constructor(
        method: Aria2Method<*>,
        params: RequestParam,
        id: String = UUID.randomUUID().toString(),
    ) : this(method.name, params.build(), id)


}