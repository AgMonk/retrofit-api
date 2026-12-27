package kot.gin.retrofit.iwara.api

import kot.gin.retrofit.common.retrofit.annotation.Join
import kot.gin.retrofit.common.retrofit.annotation.SQuery
import kot.gin.retrofit.iwara.enums.Rating
import kot.gin.retrofit.iwara.enums.Sort
import kot.gin.retrofit.iwara.parameter.CommentForm
import kot.gin.retrofit.iwara.response.PageData
import kot.gin.retrofit.iwara.response.comment.IwaraComment
import kot.gin.retrofit.iwara.response.file.VideoFile
import kot.gin.retrofit.iwara.response.user.IwaraUser
import kot.gin.retrofit.iwara.response.user.UserInteraction
import kot.gin.retrofit.iwara.response.video.IwaraVideo
import retrofit2.Call
import retrofit2.http.*

/**
 * @author BX-Gin
 * @since 2025/2/18 14:00
 */
interface VideoApi {
    /**
     * 分页查询视频
     * @param rating 分级
     * @param sort 排序
     * @param limit 每页条数
     * @param page 页数
     * @param tags 包含标签，多个为 "且" 关系
     * @param date 日期，格式为：yyyy 或 yyyy-M
     * @param userId 用户ID, [IwaraUser.id]
     * @param exclude 排除视频ID [IwaraVideo.id] ,一般用于配合 userId 查询该用户的其他作品
     * @param subscribed 是否订阅
     * @return Call<PageData<IwaraVideo>>
     */
    @GET("${PREFIX_VIDEO}s")
    fun page(
        @Query("rating") rating: Rating = Rating.ALL,
        @Query("sort") sort: Sort = Sort.DATE,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("tags") @Join tags: List<String>? = null,
        @Query("date") date: String? = null,
        @Query("user") userId: String? = null,
        @Query("exclude") exclude: String? = null,
        @Query("subscribed") subscribed: Boolean? = null,
    ): Call<PageData<IwaraVideo>>

    /**
     * 搜索视频
     * @param limit 每页条数
     * @param page 页数
     * @param query 搜索关键字
     * @return Call<PageData<IwaraVideo>>
     */
    @GET("search")
    @SQuery("type", "video")
    fun search(
        @Query("query") query: String,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
    ): Call<PageData<IwaraVideo>>

    /**
     * 查询视频详情
     * @param videoId [IwaraVideo.id]
     * @return Call<IwaraVideo>
     */
    @GET("$PREFIX_VIDEO/{id}")
    fun detail(@Path("id") videoId: String): Call<IwaraVideo>

    /**
     * 查询视频文件列表
     * @param url 来自: [IwaraVideo.fileUrl]
     * @param xVersion 来自 [IwaraVideo.xVersion]
     * @return Call<List<VideoFile>>
     */
    @GET
    fun files(@Url url: String, @Header("X-version") xVersion: String? = null): Call<List<VideoFile>>

    /**
     * 查询视频点赞名单
     * @param videoId [IwaraVideo.id]
     * @param limit 每页条数
     * @param page 页码
     * @return Call<PageData<UserInteraction>>
     */
    @GET("$PREFIX_VIDEO/{id}/likes")
    fun likes(
        @Path("id") videoId: String,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
    ): Call<PageData<UserInteraction>>

    /**
     * 查询相似视频
     * @param videoId [IwaraVideo.id]
     * @param limit 每页条数
     * @param page 页码
     * @return Call<PageData<IwaraVideo>>
     */
    @GET("$PREFIX_VIDEO/{id}/related")
    fun related(
        @Path("id") videoId: String,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
    ): Call<PageData<IwaraVideo>>

    /**
     * 查询视频评论区
     * @param videoId [IwaraVideo.id]
     * @param page 页码
     * @param limit 每页条数
     * @param parent 父评论ID
     * @return Call<PageData<IwaraComment>>
     */
    @GET("$PREFIX_VIDEO/{id}/comments")
    fun comments(
        @Path("id") videoId: String,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("parent") parent: String? = null,
    ): Call<PageData<IwaraComment>>

    @POST("$PREFIX_VIDEO/{id}/comments")
    fun commentsPost(@Path("id") videoId: String, @Body form: CommentForm): Call<IwaraComment>

    companion object {
        const val PREFIX_VIDEO = "video"
    }
}