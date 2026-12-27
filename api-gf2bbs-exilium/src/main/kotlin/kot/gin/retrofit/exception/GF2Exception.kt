package kot.gin.retrofit.exception

/**
 * @author hjg71
 * @since 2026/4/29 16:40
 * @property code 错误码, 如果http响应码非200，则为http响应码，否则为body中的错误码，如果非Http错误则为-1
 * @property message 错误信息, 如果http响应码非200，则为http响应码对应的错误信息，否则为body中的错误信息，如果非Http错误则为异常错误信息
 */
class GF2Exception(val code: Int, message: String? = null, cause: Throwable? = null) : RuntimeException(message, cause)