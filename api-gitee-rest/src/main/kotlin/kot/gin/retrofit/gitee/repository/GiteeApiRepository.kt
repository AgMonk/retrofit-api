package kot.gin.retrofit.gitee.repository

import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.gitee.api.ReleaseApi
import okhttp3.OkHttpClient

/**
 * @author Gin
 * @since 2026/5/7 01:19
 */
class GiteeApiRepository(
    baseUrl: String = HOST,
    client: OkHttpClient = OkHttpClient(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = baseUrl,
        objectMapper = JacksonUtils.defaultMapper(),
        client = client.newBuilder()
            .build(),
        logInterceptor = logInterceptor,
    ).build()
)  {
    val releaseApi = create(ReleaseApi::class.java)

    companion object {
        /**
         * 官方API
         */
        const val HOST = "https://gitee.com/api/v5/"
    }
}