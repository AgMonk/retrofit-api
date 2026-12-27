package kot.gin.retrofit.pixiv.interceptor

import kot.gin.retrofit.pixiv.response.auth.NextData
import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

/**
 * x-csrf-token 拦截器，在所有POST请求中添加 x-csrf-token header
 * @author BX-Gin
 * @since 2025/2/6 14:42
 */
class PixivCsrfTokenInterceptor(var token: String? = null) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val tt = token ?: ""

        val request = chain.request()
        if (request.method.lowercase() == "post" && tt.isNotEmpty()) {
            return chain.proceed(request.newBuilder().addHeader("x-csrf-token", tt).build())
        }
        val response = chain.proceed(request)
        if (response.header("content-type")?.startsWith("text") == true) {
            val html = response.body.string()
            token = NextData.parseFromHtml(html)?.token ?: token
            return response.newBuilder().body(html.toResponseBody(response.body.contentType())).build()
        }

        return response
    }
}