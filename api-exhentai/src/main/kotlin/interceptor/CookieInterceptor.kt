package kot.gin.retrofit.exhentai.interceptor

import okhttp3.Interceptor
import okhttp3.Response

/**
 * @author BX-Gin
 * @since 2025/2/12 15:20
 */
class CookieInterceptor(private val cookie: ExCookie) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .addHeader("Cookie", cookie.toString())
            .build()

        return chain.proceed(request)
    }
}


/**
 * ExHentai登录需要的Cookie字段
 * @property memberId 对应cookie中的 `ipb_member_id`
 * @property passHash 对应cookie中的 `ipb_pass_hash`
 * @property igneous 对应cookie中的 `igneous`
 * @property sk 对应cookie中的 `sk`
 * @constructor
 */
@Suppress("MemberVisibilityCanBePrivate")
class ExCookie {
    var memberId = 0
    var passHash = ""
    var igneous = ""
    var sk = ""

    override fun toString(): String {
        return "ipb_member_id=${memberId}; ipb_pass_hash=${passHash}; igneous=${igneous}; sk=${sk}"
    }
}