package kot.gin.retrofit.fanbox.repository

import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.interceptor.CsrfTokenInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.fanbox.api.CreatorApi
import kot.gin.retrofit.fanbox.api.FollowApi
import kot.gin.retrofit.fanbox.api.MetadataApi
import kot.gin.retrofit.fanbox.api.PostApi
import kot.gin.retrofit.fanbox.factory.FanboxConverterFactory
import kot.gin.retrofit.fanbox.interceptor.CookieInterceptor
import kot.gin.retrofit.fanbox.interceptor.RefererInterceptor
import kot.gin.retrofit.fanbox.response.Metadata
import okhttp3.OkHttpClient

/**
 * @author BX-Gin
 * @since 2025/2/17 14:06
 * @param sessId cookie中的 FANBOXSESSID 字段
 * @param token 来自 [Metadata.csrfToken]
 * @param client 客户端
 * @param logInterceptor 日志拦截器
 * @property creatorApi 创作者API
 * @property postApi 作品API
 * @property metadataApi 元数据API
 * @property followApi 关注API
 * @constructor
 */
class FanboxApiRepository(
    sessId: String,
    token: String? = null,
    client: OkHttpClient = OkHttpClient(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = HOST,
        client = client.newBuilder()
            .also { if (token != null) it.addInterceptor(CsrfTokenInterceptor(token)) }
            .addInterceptor(CookieInterceptor(sessId))
            .addInterceptor(RefererInterceptor())
            .build(),
        logInterceptor = logInterceptor,
        factory = FanboxConverterFactory(),
    ).build()
) {
    val creatorApi = create(CreatorApi::class.java)
    val postApi = create(PostApi::class.java)
    val metadataApi = create(MetadataApi::class.java)
    val followApi = create(FollowApi::class.java)

    companion object {
        const val HOST = "https://api.fanbox.cc"
    }
}