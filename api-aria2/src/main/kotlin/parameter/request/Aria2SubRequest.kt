package kot.gin.retrofit.aria2.parameter.request

import kot.gin.retrofit.aria2.enums.Aria2Method
import kot.gin.retrofit.aria2.parameter.RequestParam

/**
 * [Aria2MultiCallRequest] 使用的子请求
 */
@Suppress("MemberVisibilityCanBePrivate")
data class Aria2SubRequest(
    val methodName: String,
    val params: List<Any> = listOf(),
) {
    constructor(
        method: Aria2Method<*>,
        params: List<Any> = listOf(),
    ) : this(method.name, params)

    constructor(
        method: Aria2Method<*>,
        params: RequestParam,
    ) : this(method.name, params.build())
}