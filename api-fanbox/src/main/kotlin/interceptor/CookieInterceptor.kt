package  kot.gin.retrofit.fanbox.interceptor

import okhttp3.Interceptor
import okhttp3.Response

/**
 * Cookie拦截器，添加 PHPSESSID cookie
 * @property phpSessId phpSessId
 * @author BX-Gin
 * @since 2025/2/5 16:28
 */
class CookieInterceptor(private val phpSessId: String) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        return chain.proceed(
            chain.request().newBuilder()
                .header("cookie", "$COOKIE_KEY=$phpSessId").build()
        )
    }

    companion object {
        const val COOKIE_KEY = "FANBOXSESSID"
    }
}