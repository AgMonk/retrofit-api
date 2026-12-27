package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.IllustIdParam
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.recommend.RecommendBody
import kot.gin.retrofit.pixiv.response.recommend.RecommendInitBody
import kot.gin.retrofit.pixiv.response.work.LikeBody
import kot.gin.retrofit.pixiv.response.work.illust.IllustDetail
import kot.gin.retrofit.pixiv.response.work.illust.IllustPage
import kot.gin.retrofit.pixiv.response.work.illust.UgoiraMeta
import retrofit2.http.*

/**
 * 绘画作品API
 * @author BX-Gin
 * @since 2025/2/5 16:32
 */
interface IllustApi {
    /**
     * 查询绘画详情
     * @param id Int
     * @return PixivCall<IllustDetail>
     */
    @GET("$PREFIX/{id}")
    fun detail(@Path("id") id: Int): PixivCall<IllustDetail>

    /**
     * 根据一个作品ID推荐其他作品
     */
    @GET("$PREFIX/{id}/recommend/init")
    fun recommend(@Path("id") id: Int, @Query("limit") limit: Int? = 20): PixivCall<RecommendInitBody>

    /**
     * 查询给定ID的绘画信息，可用于 [recommend] 返回结果中的  nextIds 字段
     * @param id Set<Long>
     * @return PixivCall<RecommendBody>
     */
    @GET("$PREFIX/recommend/illusts")
    fun recommends(@Query("illust_ids[]") id: Set<Long>): PixivCall<RecommendBody>

    /**
     * 喜欢绘画
     * @param param 参数
     * @return PixivCall<LikeBody>
     */
    @POST("ajax/illusts/like")
    fun like(@Body param: IllustIdParam): PixivCall<LikeBody>

    /**
     * 查询动图的元数据
     * @param id ID
     * @return PixivCall<UgoiraMeta>
     */
    @GET("$PREFIX/{id}/ugoira_meta")
    fun ugoiraMeta(@Path("id") id: Int): PixivCall<UgoiraMeta>

    /**
     * 查询绘画的各页地址
     */
    @GET("$PREFIX/{id}/pages")
    fun pages(@Path("id") id: Int): PixivCall<List<IllustPage>>

    companion object {
        const val PREFIX = "$AJAX_PREFIX/illust"
    }
}