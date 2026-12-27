package kot.gin.retrofit.aria2.interceptor

import com.fasterxml.jackson.core.type.TypeReference
import kot.gin.retrofit.aria2.response.Aria2Response
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import okhttp3.Interceptor
import okhttp3.Response

/**
 * @author BX-Gin
 * @since 2025/2/19 16:23
 */
class Aria2ExceptionInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())
        if (response.isSuccessful) return response
        throw JacksonUtils.defaultMapper().readValue(response.body.string(), object : TypeReference<Aria2Response<Void>>() {}).error!!
    }
}