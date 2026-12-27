package kot.gin.retrofit.aria2.interceptor

import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import kot.gin.retrofit.aria2.parameter.request.Aria2MultiCallRequest.Companion.SYSTEM_MULTICALL
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import okhttp3.Interceptor
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okio.Buffer

/**
 * Secret拦截器，为所有请求添加secret参数，对应Aria2的启动配置 `--rpc-secret`
 * @author BX-Gin
 * @since 2025/2/21 10:09
 * @param secret 对应Aria2的启动配置 `--rpc-secret`
 * @param debug debug模式，为true时打印请求参数
 * @param objectMapper ObjectMapper
 * @constructor
 */
class SecretInterceptor(
    private val secret: String? = null,
    private val debug: Boolean = false,
    private val objectMapper: ObjectMapper = JacksonUtils.defaultMapper(),
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val requestBody = request.body ?: return chain.proceed(request)

        val map = Buffer().let {
            requestBody.writeTo(it)
            objectMapper.readValue(it.readUtf8(), object : TypeReference<HashMap<String, Any>>() {})
        }
        val method = map["method"] as? String ?: return chain.proceed(request)

        @Suppress("UNCHECKED_CAST")
        val params = map["params"] as? MutableList<Any>

        if (!secret.isNullOrEmpty() && params != null) {
            val tokenText = "token:$secret"
            if (method == SYSTEM_MULTICALL) {
                @Suppress("UNCHECKED_CAST")
                (params[0] as? MutableList<Any>)?.forEach { el ->
                    (el as? LinkedHashMap<String, *>).apply {
                        (this?.get("params") as? MutableList<Any>)?.add(0, tokenText)
                    }
                }
            } else {
                params.add(0, tokenText)
            }
        }

        if (debug) map.printJson()

        val newBody = objectMapper.writeValueAsString(map).toRequestBody(requestBody.contentType())
        val newRequest = request.newBuilder().method(request.method, newBody).build()
        return chain.proceed(newRequest)
    }
}