package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.*
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.search.SearchResult
import kot.gin.retrofit.pixiv.response.search.SearchSuggestion
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * 搜索相关API
 * @author BX-Gin
 * @since 2025/2/6 09:41
 */
interface SearchApi {
    /**
     * 搜索建议
     * @return PixivCall<SearchSuggestion>
     */
    @GET("$PREFIX/suggestion")
    fun suggestion(): PixivCall<SearchSuggestion>

    /**
     * 搜索绘画作品
     * @param keywords 关键字
     * @param page 页码
     * @param order 排序方式
     * @param mode 搜索模式
     * @param dateStart 开始日期
     * @param dateEnd 结束日期
     * @param blockAi 如果需要屏蔽AI作品，填1
     * @param searchScope 检索范围
     * @param illustType 绘画类型
     * @return PixivCall<SearchResult>
     */
    @GET("$PREFIX/illustrations/{keywords}")
    fun illustrations(
        // 公共参数
        @Path("keywords") keywords: String,
        @Query("p") page: Int = 1,
        @Query("order") order: SearchOrder = SearchOrder.DESC,
        @Query("mode") mode: SearchMode = SearchMode.ALL,
        @Query("scd") dateStart: String? = null,
        @Query("ecd") dateEnd: String? = null,
        @Query("ai_type") blockAi: Int? = null,
        // 专门参数
        @Query("s_mode") searchScope: SearchScope.Illust = SearchScope.Illust.S_TAG,
        @Query("type") illustType: IllustType? = null,
    ): PixivCall<SearchResult>

    /**
     * 搜索小说作品
     * @param keywords 关键字
     * @param keywords 关键字
     * @param page 页码
     * @param order 排序方式
     * @param mode 搜索模式
     * @param dateStart 开始日期
     * @param dateEnd 结束日期
     * @param blockAi 如果需要屏蔽AI作品，填1
     * @param searchScope 检索范围
     * @param novelLanguage 小说的写作语言
     * @return PixivCall<SearchResult>
     */
    @GET("$PREFIX/novels/{keywords}")
    fun novels(
        // 公共参数
        @Path("keywords") keywords: String,
        @Query("p") page: Int = 1,
        @Query("order") order: SearchOrder = SearchOrder.DESC,
        @Query("mode") mode: SearchMode = SearchMode.ALL,
        @Query("scd") dateStart: String? = null,
        @Query("ecd") dateEnd: String? = null,
        @Query("ai_type") blockAi: Int? = null,
        // 专门参数
        @Query("s_mode") searchScope: SearchScope.Novel = SearchScope.Novel.S_TAG,
        @Query("work_lang") novelLanguage: NovelLanguage? = null,
    ): PixivCall<SearchResult>


    companion object {
        const val PREFIX = "$AJAX_PREFIX/search"
    }
}