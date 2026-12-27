package kot.gin.retrofit.common.retrofit.repository

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit

/**
 * API仓库
 * @property retrofit retrofit实例，需通过 [RetrofitUtils.builder] 创建
 * @author BX-Gin
 * @since 2025/2/5 14:32
 */
open class ApiRepository(private val retrofit: Retrofit) {
    /**
     * 构造api
     * @param T Any?
     * @param service Class<T>
     * @return T!
     */
    fun <T> create(service: Class<T>): T = retrofit.create(service)

    companion object {
        fun defaultClient() = OkHttpClient().newBuilder()
            .callTimeout(1, TimeUnit.MINUTES)
            .connectTimeout(1, TimeUnit.MINUTES)
            .readTimeout(1, TimeUnit.MINUTES).build()
    }
}