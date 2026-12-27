package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.WorkType
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.result.IllustSeriesResult
import kot.gin.retrofit.pixiv.response.result.NovelSeriesContentResult
import kot.gin.retrofit.pixiv.response.result.WatchListResult
import kot.gin.retrofit.pixiv.response.work.novel.NovelSeries
import kot.gin.retrofit.pixiv.response.work.novel.NovelTitle
import retrofit2.http.*

/**
 * 作品系列相关接口
 * @author BX-Gin
 * @since 2025/2/7 17:19
 */
interface SeriesApi {
    /**
     * 查询漫画系列自身信息
     * @param id 系列ID
     * @param page 页码
     * @return PixivCall<IllustSeriesResult>
     */
    @GET("$AJAX_PREFIX/series/{id}")
    fun illust(@Path("id") id: Int, @Query("p") page: Int = 1): PixivCall<IllustSeriesResult>

    /**
     * 查询小说系列自身信息
     * @param id 系列ID
     * @return PixivCall<NovelSeries>
     */
    @GET("$NOVEL_PREFIX/{id}")
    fun novel(@Path("id") id: Int): PixivCall<NovelSeries>

    /**
     * 查询小说系列中章节标题
     * @param id 系列ID
     * @return PixivCall<NovelTitle>
     */
    @GET("$NOVEL_PREFIX/{id}/content_titles")
    fun titles(@Path("id") id: Int): PixivCall<List<NovelTitle>>

    /**
     * 查询小说系列中章节信息
     * @param id 系列ID
     * @param offset Int
     * @param limit 每页条数
     * @param orderBy 排序方式，可选 asc, desc
     * @return PixivCall<NovelSeriesContentResult>
     */
    @GET("${NOVEL_PREFIX}_content/{id}")
    fun content(
        @Path("id") id: Int,
        @Query("last_order") offset: Int = 0,
        @Query("limit") limit: Int = 30,
        @Query("order_by") orderBy: String = "asc",
    ): PixivCall<NovelSeriesContentResult>

    /**
     * 追更系列
     * @param id 系列ID
     * @param type 作品类型
     * @param body 无需传值
     * @return PixivCall<Void>
     */
    @POST("$TYPE_PREFIX/{id}/watch")
    fun watch(
        @Path("type") type: WorkType,
        @Path("id") id: Int,
        @Body body: Map<String, String> = hashMapOf()
    ): PixivCall<Void>

    /**
     * 取消追更系列
     * @param type 作品类型
     * @param id 系列ID
     * @param body 无需传值
     * @return PixivCall<Void>
     */
    @POST("$TYPE_PREFIX/{id}/unwatch")
    fun unwatch(
        @Path("type") type: WorkType,
        @Path("id") id: Int,
        @Body body: Map<String, String> = hashMapOf()
    ): PixivCall<Void>

    /**
     * 查询漫画追更列表
     * @param page 页码
     * @return PixivCall<WatchListResult>
     */
    @GET("$WATCH_LIST_PREFIX/manga")
    fun watchListManga(@Query("p") page: Int = 1): PixivCall<WatchListResult>

    /**
     * 查询小说追更列表
     * @param page 页码
     * @return PixivCall<WatchListResult>
     */
    @GET("$WATCH_LIST_PREFIX/novel")
    fun watchListNovel(@Query("p") page: Int = 1): PixivCall<WatchListResult>

    /**
     * 开启追更通知
     * @param type WorkType
     * @param id 系列ID
     * @param body 无需传值
     * @return PixivCall<Void>
     */
    @POST("$NOTIFICATION_PREFIX/turn_on")
    fun notificationOn(
        @Path("type") type: WorkType,
        @Path("id") id: Int,
        @Body body: Map<String, String> = hashMapOf()
    ): PixivCall<Void>

    /**
     * 关闭追更通知
     * @param type WorkType
     * @param id 系列ID
     * @param body 无需传值
     * @return PixivCall<Void>
     */
    @POST("$NOTIFICATION_PREFIX/turn_off")
    fun notificationOff(
        @Path("type") type: WorkType,
        @Path("id") id: Int,
        @Body body: Map<String, String> = hashMapOf()
    ): PixivCall<Void>

    companion object {
        const val TYPE_PREFIX = "$AJAX_PREFIX/{type}/series"
        const val NOVEL_PREFIX = "$AJAX_PREFIX/novel/series"
        const val NOTIFICATION_PREFIX = "$AJAX_PREFIX/{type}/series/{id}/watchlist/notification"
        const val WATCH_LIST_PREFIX = "$AJAX_PREFIX/watch_list"
    }
}