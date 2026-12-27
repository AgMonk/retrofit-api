package  kot.gin.retrofit.pixiv.interceptor

import kot.gin.retrofit.pixiv.repository.PixivApiRepository
import okhttp3.Interceptor
import okhttp3.Response

/**
 * Referer拦截器，添加 Referer header
 * @author BX-Gin
 * @since 2025/2/5 16:17
 */
class RefererInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        return chain.proceed(chain.request().newBuilder().header("referer", PixivApiRepository.HOST).build())
    }
}