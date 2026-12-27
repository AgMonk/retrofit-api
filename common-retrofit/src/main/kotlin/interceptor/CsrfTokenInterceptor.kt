package kot.gin.retrofit.common.retrofit.interceptor

import okhttp3.Interceptor
import okhttp3.Response

/**
 * x-csrf-token 拦截器，在所有POST请求中添加 x-csrf-token header
 * @author BX-Gin
 * @since 2025/2/6 14:42
 */
class CsrfTokenInterceptor(private val token: String) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        if (request.method.lowercase() == "post") {
            return chain.proceed(request.newBuilder().addHeader("x-csrf-token", token).build())
        }
        return chain.proceed(request)
    }
}