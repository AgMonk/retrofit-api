package kot.gin.retrofit.github.repository

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.github.api.ReleasesApi
import okhttp3.OkHttpClient

/**
 * @author Gin
 * @since 2025/2/15 01:15
 */
class GithubApiRepository(
    client: OkHttpClient = defaultClient(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = HOST,
        client = client,
        objectMapper = JacksonUtils.defaultMapper().apply {
            // 设置属性命名策略为蛇形命名法
            setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
        },
        logInterceptor = logInterceptor,
    ).build()
) {
    val releasesApi = create(ReleasesApi::class.java)

    companion object {
        const val HOST = "https://api.github.com"
    }
}