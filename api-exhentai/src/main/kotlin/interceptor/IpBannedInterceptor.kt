package kot.gin.retrofit.exhentai.interceptor

import kot.gin.retrofit.exhentai.exception.IpBannedException
import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.jsoup.Jsoup

/**
 * @author BX-Gin
 * @since 2025/2/14 09:37
 */
class IpBannedInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())
        val responseBody = response.body
        val document = Jsoup.parse(responseBody.string())
        val bodyTag = document.selectFirst("body")
        if (bodyTag?.text()?.contains("This IP address has been temporarily banned") == true) {
            // 如果包含，抛出IpBannedException异常
            throw IpBannedException(bodyTag.text())
        }
        return response.newBuilder().body(document.toString().toResponseBody(responseBody.contentType())).build()
    }
}