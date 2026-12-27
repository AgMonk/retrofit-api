package kot.gin.retrofit.pixiv.repository

import com.fasterxml.jackson.databind.ObjectMapper
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.common.retrofit.interceptor.AbstractLogInterceptor
import kot.gin.retrofit.common.retrofit.repository.ApiRepository
import kot.gin.retrofit.common.retrofit.utils.RetrofitUtils
import kot.gin.retrofit.pixiv.api.*
import kot.gin.retrofit.pixiv.factory.PixivConverterFactory
import kot.gin.retrofit.pixiv.interceptor.CookieInterceptor
import kot.gin.retrofit.pixiv.interceptor.LanguageInterceptor
import kot.gin.retrofit.pixiv.interceptor.PixivCsrfTokenInterceptor
import kot.gin.retrofit.pixiv.interceptor.RefererInterceptor
import kot.gin.retrofit.pixiv.parameter.Language
import kot.gin.retrofit.pixiv.response.PixivResponse
import okhttp3.OkHttpClient
import retrofit2.Call

/**
 * Pixiv Api 仓库
 * @author BX-Gin
 * @since 2025/2/5 16:19
 * @param phpSessId Cookie中的PHPSESSID字段
 * @param token POST请求需要的token ，可以通过 [SettingApi.account] 获取并保存，与phpSessId一对一配对
 * @param client 请求客户端
 * @param language 每个请求均会带上此参数
 * @param logInterceptor 日志拦截器
 * @property illustApi [IllustApi]
 * @property novelApi [NovelApi]
 * @property followDiscoveryApi [FollowDiscoveryApi]
 * @property searchApi [SearchApi]
 * @property bookmarkTagApi [BookmarkTagApi]
 * @property settingApi [SettingApi]
 * @property bookmarkApi [BookmarkApi]
 * @property workTagApi [WorkTagApi]
 * @property userApi [UserApi]
 * @property userFollowApi [UserFollowApi]
 * @property userWorkApi [UserWorkApi]
 * @property seriesApi [SeriesApi]
 * @property userCommissionApi [UserCommissionApi]
 * @property rankingApi [RankingApi]
 * @property userProfileApi [UserProfileApi]
 * @property commentIllustApi [CommentIllustApi]
 * @property commentNovelApi [CommentNovelApi]
 * @constructor
 */
class PixivApiRepository(
    phpSessId: String,
    token: String? = null,
    client: OkHttpClient = defaultClient(),
    language: Language = Language.ZH,
    objectMapper: ObjectMapper = JacksonUtils.defaultMapper(),
    logInterceptor: AbstractLogInterceptor? = null,
) : ApiRepository(
    RetrofitUtils.builder(
        baseUrl = HOST,
        client = client.newBuilder()
            .addInterceptor(PixivCsrfTokenInterceptor(token))
            .addInterceptor(CookieInterceptor(phpSessId))
            .addInterceptor(LanguageInterceptor(language))
            .addInterceptor(RefererInterceptor())
            .build(),
        objectMapper = objectMapper,
        logInterceptor = logInterceptor,
        factory = PixivConverterFactory()
    )
        .build()
) {
    val illustApi = create(IllustApi::class.java)
    val novelApi = create(NovelApi::class.java)
    val followDiscoveryApi = create(FollowDiscoveryApi::class.java)
    val searchApi = create(SearchApi::class.java)
    val bookmarkTagApi = create(BookmarkTagApi::class.java)
    val settingApi = create(SettingApi::class.java)
    val bookmarkApi = create(BookmarkApi::class.java)
    val workTagApi = create(WorkTagApi::class.java)
    val userApi = create(UserApi::class.java)
    val userFollowApi = create(UserFollowApi::class.java)
    val userWorkApi = create(UserWorkApi::class.java)
    val seriesApi = create(SeriesApi::class.java)
    val userCommissionApi = create(UserCommissionApi::class.java)
    val rankingApi = create(RankingApi::class.java)
    val userProfileApi = create(UserProfileApi::class.java)
    val commentIllustApi = create(CommentIllustApi::class.java)
    val commentNovelApi = create(CommentNovelApi::class.java)
    val index = create(Index::class.java)

    companion object {
        const val HOST = "https://www.pixiv.net"
        const val AJAX_PREFIX = "ajax"

        fun <T> Call<PixivResponse<T>>.findBody(): T {
            val res = this.execute()
            if (!res.isSuccessful) {
                throw RuntimeException("${res.code()}: ${res.message()}")
            }
            val pixivRes = res.body() ?: throw RuntimeException("Pixiv响应为空")

            if (pixivRes.error) throw RuntimeException(pixivRes.message)

            return pixivRes.body ?: throw RuntimeException("Pixiv数据为空")
        }
    }
}