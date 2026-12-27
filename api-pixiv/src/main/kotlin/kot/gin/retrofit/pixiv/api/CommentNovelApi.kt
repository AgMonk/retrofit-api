package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.CommentType
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.comment.WorkComment
import kot.gin.retrofit.pixiv.response.setting.StampItem
import response.comment.PublishComment
import retrofit2.http.*

/**
 * 作品评论区相关API：小说
 * @author BX-Gin
 * @since 2025/2/8 11:44
 */
interface CommentNovelApi {
    /**
     * 查询根评论列表
     * @param id 作品ID
     * @param offset 偏移量
     * @param limit 每页条数
     * @return PixivCall<WorkComment.Body>
     */
    @GET("$PREFIX/roots")
    fun roots(
        @Query(ID_KEY) id: Int,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 50
    ): PixivCall<WorkComment.Body>

    /**
     * 查询评论楼中楼
     * @param id 根评论ID
     * @param page 页码
     * @return PixivCall<WorkComment.Body>
     */
    @GET("$PREFIX/replies")
    fun replies(@Query("comment_id") id: Int, @Query("page") page: Int = 1): PixivCall<WorkComment.Body>

    /**
     * 删除评论
     * @param id 作品id
     * @param commentId 评论id
     * @return PixivCall<Void>
     */
    @FormUrlEncoded
    @POST("novel/rpc_delete_comment.php")
    fun delete(@Field("i_id") id: Int, @Field("del_id") commentId: Int): PixivCall<Void>

    /**
     * 发布评论
     * @param type 评论类型
     * @param id 作品ID
     * @param parentId 父评论ID
     * @param content 评论正文, 当 type 选择 [CommentType.COMMENT] 时填写
     * @param stamp 表情评论, 当 type 选择 [CommentType.STAMP] 时填写
     * @return PixivCall<PublishComment>
     */
    @FormUrlEncoded
    @POST("novel/rpc/post_comment.php")
    fun publish(
        @Field("type") type: CommentType,
        @Field(ID_KEY) id: Int,
        @Field("parent_id") parentId: Int? = null,
        @Field("comment") content: String? = null,
        @Field("stamp_id") stamp: StampItem? = null,
    ): PixivCall<PublishComment>


    companion object {
        const val PREFIX = "$AJAX_PREFIX/novels/comments"
        const val ID_KEY = "novel_id"
    }
}