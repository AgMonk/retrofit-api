package kot.gin.retrofit.aria2.repository

import kot.gin.retrofit.aria2.api.Aria2Api
import kot.gin.retrofit.aria2.api.MultiCallApi
import kot.gin.retrofit.aria2.interceptor.Aria2ExceptionInterceptor
import kot.gin.retrofit.aria2.interceptor.SecretInterceptor
import kot.gin.retrofit.aria2.repository.Aria2ApiRepository.Companion.HOST
import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import okhttp3.OkHttpClient

/**
 * Aria2 API Repository
 * - [官方文档](https://aria2.github.io/manual/en/html/aria2c.html)
 * @author BX-Gin
 * @since 2025/2/19 14:05
 * @param baseUrl Aria2接口地址，默认为 [HOST]
 * @param secret Aria2启动配置的 `--rpc-secret` 参数，无需包含前缀
 * @param debug debug模式，开启时请求前会打印 Body
 * @param client OkHttpClient
 * @param logInterceptor 日志拦截器
 * @property api Aria2Api
 * @constructor
 */
class Aria2ApiRepository(
    baseUrl: String = HOST,
    secret: String? = null,
    debug: Boolean = false,
    client: OkHttpClient = defaultClient(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = baseUrl,
        client = client.newBuilder()
            .addInterceptor(SecretInterceptor(secret, debug))
            .addInterceptor(Aria2ExceptionInterceptor())
            .build(),
        logInterceptor = logInterceptor,
    ).build()
) {
    val api = create(Aria2Api::class.java)
    val multiCallApi = create(MultiCallApi::class.java)

    companion object {
        const val HOST = "http://localhost:6800"
        const val DEFAULT_PATH = "jsonrpc"
    }
}