package kot.gin.retrofit.common.retrofit.interceptor

import okhttp3.HttpUrl
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import okio.Buffer
import retrofit2.Invocation
import java.lang.reflect.Method
import java.nio.charset.Charset


/**
 * 抽象的日志拦截器
 * @author BX-Gin
 * @since 2025/2/5 12:44
 */
abstract class AbstractLogInterceptor : Interceptor {
    abstract fun onBefore(method: Method?, url: HttpUrl, request: Request)
    abstract fun onAfter(method: Method?,url: HttpUrl, request: Request, response: Response, timeCost: Long)

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val method = request.tag(Invocation::class.java)?.method()
        val t0 = System.currentTimeMillis()
        val url = request.url
        onBefore(method,url, request)
        val response = chain.proceed(request)
        val t1 = System.currentTimeMillis()
        onAfter(method,url, request, response, t1 - t0)
        return response
    }

    companion object{
        /**
         * 从请求体中提取字符串
         */
        fun findRequestBodyString(request: Request) = request.body?.let { body ->
            val buffer = Buffer()
            body.writeTo(buffer)
            val charset = body.contentType()?.charset() ?: Charset.forName("UTF-8")
            buffer.readString(charset)
        }
    }
}