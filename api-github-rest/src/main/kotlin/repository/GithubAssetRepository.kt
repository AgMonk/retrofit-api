package kot.gin.retrofit.github.repository

import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.github.api.AssetApi
import kot.gin.retrofit.github.repository.GithubAssetRepository.Companion.PROXY_HOST
import okhttp3.OkHttpClient

/**
 * GitHub Asset Repository
 * @author Gin
 * @since 2025/2/16 01:13
 * @param baseUrl 域名前缀，可填写代理域名，如: [PROXY_HOST]
 */
class GithubAssetRepository(
    baseUrl: String = HOST,
    client: OkHttpClient = OkHttpClient(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = baseUrl,
        client = client,
        logInterceptor = logInterceptor,
    ).build()
) {
    val assetApi = create(AssetApi::class.java)

    companion object {
        const val HOST = "https://github.com"
        const val PROXY_HOST = "https://ghfast.top/github.com/"
    }
}