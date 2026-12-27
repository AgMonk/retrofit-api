package kot.gin.retrofit.repository

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import kot.gin.retrofit.api.*
import kot.gin.retrofit.callback.GF2Callback
import kot.gin.retrofit.callback.GF2Callback.Companion.handleResponse
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.interceptor.AuthorizationInterceptor
import kot.gin.retrofit.response.base.GF2Res
import okhttp3.OkHttpClient
import retrofit2.Call

/**
 * @param token 登录令牌 ，由登录操作获得，有效期3天，不提供时可以使用部分GET接口
 * @param client 创建的OkHttpClient
 * @author hjg71
 * @since 2026/4/9 14:50
 */
class GF2BbsApiRepository(
    token: String? = null,
    baseUrl: String = HOST,
    client: OkHttpClient = OkHttpClient(),
    logInterceptor: AbstractLogInterceptor? = null,
)  : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = baseUrl,
        objectMapper = JacksonUtils.defaultMapper()
            // 默认命名策略: 蛇形
            .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE),
        client = client.newBuilder()
            .addInterceptor(AuthorizationInterceptor(token))
            .build(),
        logInterceptor = logInterceptor,
    ).build()
) {
    val loginApi = create(LoginApi::class.java)
    val itemApi = create(ExchangeableItemApi::class.java)
    val taskApi = create(TaskApi::class.java)
    val indexApi = create(IndexApi::class.java)
    val messageApi = create(MessageApi::class.java)
    val searchApi = create(SearchApi::class.java)
    val strategyApi = create(StrategyApi::class.java)
    val themeApi = create(ThemeApi::class.java)
    val commentApi = create(CommentApi::class.java)
    val topicApi = create(TopicApi::class.java)
    val userApi = create(UserApi::class.java)
    val gameDataApi = create(GameDataApi::class.java)
    val publishApi = create(PublishApi::class.java)
    val configApi = create(ConfigApi::class.java)

    companion object {
        /**
         * 官方API
         */
        const val HOST = "https://gf2-bbs-api.exiliumgf.com"
    }
}
typealias GF2Call<T> = Call<GF2Res<T>>

/**
 * 异步请求
 */
fun <T> GF2Call<T>.async(callback: GF2Callback<T>) = enqueue(callback)

/**
 * 同步请求
 */
fun <T> GF2Call<T>.await() = handleResponse(execute())

