package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.NovelIdParam
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.recommend.RecommendBody
import kot.gin.retrofit.pixiv.response.recommend.RecommendInitBody
import kot.gin.retrofit.pixiv.response.work.LikeBody
import kot.gin.retrofit.pixiv.response.work.novel.NovelDetail
import retrofit2.http.*

/**
 * 绘画作品API
 * @author BX-Gin
 * @since 2025/2/5 16:32
 */
interface NovelApi {
    @GET("$PREFIX/{id}")
    fun detail(@Path("id") id: Int): PixivCall<NovelDetail>

    /**
     * 根据一个作品ID推荐其他作品
     */
    @GET("$PREFIX/{id}/recommend/init")
    fun recommend(@Path("id") id: Int, @Query("limit") limit: Int? = 20): PixivCall<RecommendInitBody>

    /**
     * 查询给定ID的小说快照，可用于 [recommend] 返回结果中的  nextIds 字段
     * @param id Set<Long>
     * @return PixivCall<RecommendBody>
     */
    @GET("$PREFIX/recommend/novels")
    fun recommends(@Query("novelIds[]") id: Set<Long>): PixivCall<RecommendBody>

    /**
     * 喜欢小说
     * @param param 小说ID参数
     * @return PixivCall<LikeBody>
     */
    @POST("ajax/novels/like")
    fun like(@Body param: NovelIdParam): PixivCall<LikeBody>

    companion object {
        const val PREFIX = "$AJAX_PREFIX/novel"
    }
}