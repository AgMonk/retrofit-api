package kot.gin.retrofit.common.retrofit.utils

import com.fasterxml.jackson.databind.ObjectMapper
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.jackson.utils.JacksonUtils.Companion.printJson
import kot.gin.retrofit.common.retrofit.converter.ConverterFactory
import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.interceptor.JoinInterceptor
import kot.gin.retrofit.common.retrofit.interceptor.SFieldInterceptor
import kot.gin.retrofit.common.retrofit.interceptor.SQueryInterceptor
import okhttp3.OkHttpClient
import retrofit2.Call
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.jackson.JacksonConverterFactory
import java.net.InetSocketAddress
import java.net.Proxy

/**
 * @author BX-Gin
 * @since 2025/2/5 12:26
 */
class RetrofitUtils {
    companion object {
        /**
         * 代理设置
         * @param hostname String
         * @param port Int
         * @return Proxy
         */
        fun proxy(hostname: String = "localhost", port: Int = 10809) = Proxy(Proxy.Type.HTTP, InetSocketAddress(hostname, port))

        /**
         * 打印Call请求的响应体，用于测试
         * @param T Any?
         * @receiver Call<T>
         * @return Unit
         */
        fun <T : Any?> Call<T>.printBody() {
            this.execute().apply {
                if (isSuccessful) {
                    body().printJson()
                } else {
                    println("=".repeat(30) + " error: ${code()} " + "=".repeat(30))
                    println(errorBody()?.string())
                }
            }
        }

        /**
         * 构造 [Retrofit.Builder]
         * @param baseUrl String
         * @param client OkHttpClient
         * @param objectMapper ObjectMapper
         * @param logInterceptor AbstractLogInterceptor?
         * @param factory 自定义转换器工厂
         * @return Retrofit.Builder
         */
        fun builder(
            baseUrl: String,
            client: OkHttpClient = OkHttpClient(),
            objectMapper: ObjectMapper = JacksonUtils.defaultMapper(),
            logInterceptor: AbstractLogInterceptor? = null,
            factory: Converter.Factory? = null,
        ): Retrofit.Builder = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(
                // 添加拦截器
                client.newBuilder()
                    .addInterceptor(JoinInterceptor())
                    .addInterceptor(SFieldInterceptor())
                    .addInterceptor(SQueryInterceptor())
                    // 添加日志拦截器
                    .also { if (logInterceptor != null) it.addInterceptor(logInterceptor) }
                    .build()
            )
            .also { if (factory != null) it.addConverterFactory(factory) }
            // 配置转换器工厂
            .addConverterFactory(ConverterFactory())
            // 配置mapper
            .addConverterFactory(JacksonConverterFactory.create(objectMapper))
    }
}