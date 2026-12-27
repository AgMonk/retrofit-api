package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.PixivRest
import kot.gin.retrofit.pixiv.parameter.WorkType
import kot.gin.retrofit.pixiv.parameter.WorkTypes
import kot.gin.retrofit.pixiv.parameter.bookmark.AddBookmarkParam
import kot.gin.retrofit.pixiv.parameter.bookmark.RemoveBookmarkParam
import kot.gin.retrofit.pixiv.parameter.bookmark.RestrictBookmarkParam
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.bookmark.BookmarkAddBody
import kot.gin.retrofit.pixiv.response.bookmark.BookmarkDataBody
import kot.gin.retrofit.pixiv.response.bookmark.UserBookmark
import kot.gin.retrofit.pixiv.response.bookmark.tag.BookmarkTagBody
import kot.gin.retrofit.pixiv.response.work.illust.IllustThumbnail
import kot.gin.retrofit.pixiv.response.work.novel.NovelThumbnail
import retrofit2.http.*

/**
 * 收藏作品相关API
 * @author BX-Gin
 * @since 2025/2/6 12:12
 */
interface BookmarkApi {
    /**
     * 查询用户收藏的绘画作品
     * @param userId 用户ID
     * @param rest 收藏可见性
     * @param offset 偏移量
     * @param limit 每页数量，上限60
     * @param tag 收藏标签，查询未分类作品时填写 [BookmarkTagBody.private] 或 [BookmarkTagBody.public] 的最后一个标签名
     * @return PixivCall<UserBookmark<IllustThumbnail>>
     */
    @GET("$USER_PREFIX/illusts/bookmarks")
    fun illusts(
        @Path("userId") userId: Int,
        @Query("rest") rest: PixivRest = PixivRest.SHOW,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 60,
        @Query("tag") tag: String = "",
    ): PixivCall<UserBookmark<IllustThumbnail>>

    /**
     * 查询用户收藏的小说
     * @param userId 用户ID
     * @param rest 收藏可见性
     * @param offset 偏移量
     * @param limit 每页数量，上限60
     * @param tag 收藏标签，查询未分类作品时填写 [BookmarkTagBody.private] 或 [BookmarkTagBody.public] 的最后一个标签名
     * @return PixivCall<UserBookmark<NovelThumbnail>>
     */
    @GET("$USER_PREFIX/novels/bookmarks")
    fun novels(
        @Path("userId") userId: Int,
        @Query("rest") rest: PixivRest = PixivRest.SHOW,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 60,
        @Query("tag") tag: String = "",
    ): PixivCall<UserBookmark<NovelThumbnail>>


    /**
     * 查询作品的收藏状态
     * @param id ID
     * @return PixivCall<BookmarkDataBody>
     */
    @GET("$AJAX_PREFIX/{type}/{id}/bookmarkData")
    fun data(@Path("type") type: WorkType, @Path("id") id: Int): PixivCall<BookmarkDataBody>

    /**
     * 添加绘画收藏 / 修改收藏标签
     * @param param [AddBookmarkParam.Illust]
     * @return PixivCall<BookmarkAddBody>
     */
    @POST("$AJAX_PREFIX/illusts/bookmarks/add")
    fun addIllust(@Body param: AddBookmarkParam.Illust): PixivCall<BookmarkAddBody>

    /**
     * 添加小说收藏 / 修改收藏标签
     * @param param [AddBookmarkParam.Novel]
     * @return PixivCall<Long>
     */
    @POST("$AJAX_PREFIX/novels/bookmarks/add")
    fun addNovel(@Body param: AddBookmarkParam.Novel): PixivCall<Long>

    /**
     * 批量删除收藏
     * @param type 艺术作品类型
     * @param param 参数
     * @return PixivCall<Void>
     */
    @POST("$BOOKMARKS_PREFIX/remove")
    fun remove(@Path("type") type: WorkTypes, @Body param: RemoveBookmarkParam): PixivCall<Void>

    /**
     * 批量修改收藏作品的公开性
     * @param type 艺术作品类型
     * @param param 参数
     * @return PixivCall<Void>
     */
    @POST("$BOOKMARKS_PREFIX/edit_restrict")
    fun restrict(@Path("type") type: WorkTypes, @Body param: RestrictBookmarkParam): PixivCall<Void>

    companion object {
        const val PREFIX = "$AJAX_PREFIX/user"
        const val USER_PREFIX = "$AJAX_PREFIX/user/{userId}"
        const val BOOKMARKS_PREFIX = "$AJAX_PREFIX/{type}/bookmarks"
    }
}