package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.common.retrofit.annotation.SQuery
import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.WorkTypes
import kot.gin.retrofit.pixiv.parameter.bookmark.AddBookmarkTagsParam
import kot.gin.retrofit.pixiv.parameter.bookmark.RenameTagEstimateParam
import kot.gin.retrofit.pixiv.parameter.bookmark.RenameTagParam
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.bookmark.tag.BookmarkTagBody
import kot.gin.retrofit.pixiv.response.bookmark.tag.BookmarkTags
import kot.gin.retrofit.pixiv.response.bookmark.tag.RenameTagEstimate
import kot.gin.retrofit.pixiv.response.bookmark.tag.RenameTagProgress
import retrofit2.Call
import retrofit2.http.*

/**
 * 收藏标签相关API
 * @author BX-Gin
 * @since 2025/2/6 12:12
 */
interface BookmarkTagApi {
    /**
     * 查询用户已使用收藏标签
     * @param type 艺术作品类型
     * @param userId 用户ID
     * @return PixivCall<BookmarkTagBody>
     */
    @GET("$AJAX_PREFIX/user/{userId}/{type}/bookmark/tags")
    fun tags(@Path("type") type: WorkTypes, @Path("userId") userId: Int): PixivCall<BookmarkTagBody>

    /**
     * 查询绘画作品已使用的收藏标签
     * - 仅能对自己使用
     * @param id Int
     * @return Call<BookmarkTags>
     */
    @GET("bookmark_add.php")
    @SQuery("type", "illust")
    fun illust(@Query("illust_id") id: Int): Call<BookmarkTags>

    /**
     * 查询小说已使用的收藏标签
     * - 仅能对自己使用
     * @param id Int
     * @return Call<BookmarkTags>
     */
    @GET("novel/bookmark_add.php")
    fun novel(@Query("id") id: Int): Call<BookmarkTags>

    /**
     * 批量为收藏作品添加收藏标签
     * - 仅能对自己使用
     * @param type 艺术作品类型
     * @param param 参数
     * @return PixivCall<Void>
     */
    @POST("$PREFIX/add_tags")
    fun addTags(@Path("type") type: WorkTypes, @Body param: AddBookmarkTagsParam): PixivCall<Void>

    /**
     * 重命名标签
     * - 仅能对自己使用
     * @param type 艺术作品类型
     * @param param 参数
     * @return PixivCall<Void>
     */
    @POST("$PREFIX/rename_tag")
    fun rename(@Path("type") type: WorkTypes, @Body param: RenameTagParam): PixivCall<Void>

    /**
     * 预估重命名收藏标签需要的时长
     * - 仅能对自己使用
     * @param type 艺术作品类型
     * @param param 参数
     * @return PixivCall<RenameTagEstimate>
     */
    @POST("$PREFIX/rename_tag_estimate")
    fun renameEstimate(@Path("type") type: WorkTypes, @Body param: RenameTagEstimateParam): PixivCall<RenameTagEstimate>

    /**
     * 查询重命名收藏标签的进度
     * - 仅能对自己使用
     * @param type 艺术作品类型
     * @return PixivCall<RenameTagProgress>
     */
    @GET("$PREFIX/rename_tag_progress")
    fun renameProgress(@Path("type") type: WorkTypes): PixivCall<RenameTagProgress>

    companion object {
        const val PREFIX = "$AJAX_PREFIX/{type}/bookmarks"
    }
}