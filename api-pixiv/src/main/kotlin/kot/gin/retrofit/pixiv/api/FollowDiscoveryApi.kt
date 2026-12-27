package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.SearchMode
import kot.gin.retrofit.pixiv.parameter.WorkType
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.result.DiscoveryResult
import kot.gin.retrofit.pixiv.response.result.LatestResult
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * 关注和发现API
 * @author BX-Gin
 * @since 2025/2/6 17:17
 */
interface FollowDiscoveryApi {
    /**
     * 发现绘画
     * @param sampleId 参考作品ID
     * @param limit 每页数量
     * @param mode 搜索模式
     * @return PixivCall<DiscoveryResult>
     */
    @GET("$DISCOVERY_PREFIX/artworks")
    fun discoverIllusts(
        @Query("sampleIllustId") sampleId: Int? = null,
        @Query("limit") limit: Int = 20,
        @Query("mode") mode: SearchMode = SearchMode.ALL,
    ): PixivCall<DiscoveryResult>

    /**
     * 发现小说
     * @param sampleId 参考作品ID
     * @param limit 每页数量
     * @param mode 搜索模式
     * @return PixivCall<DiscoveryResult>
     */
    @GET("$DISCOVERY_PREFIX/novels")
    fun discoverNovels(
        @Query("sampleNovelId") sampleId: Int? = null,
        @Query("limit") limit: Int = 20,
        @Query("mode") mode: SearchMode = SearchMode.ALL,
    ): PixivCall<DiscoveryResult>

    /**
     * 获取关注作者最新作品
     * @param page 页数
     * @param mode 搜索模式
     * @return PixivCall<LatestResult>
     */
    @GET("$AJAX_PREFIX/follow_latest/{type}")
    fun latest(
        @Path("type") type: WorkType,
        @Query("p") page: Int? = 1,
        @Query("mode") mode: SearchMode = SearchMode.ALL,
    ): PixivCall<LatestResult>


    companion object {
        const val DISCOVERY_PREFIX = "$AJAX_PREFIX/discovery"
    }
}