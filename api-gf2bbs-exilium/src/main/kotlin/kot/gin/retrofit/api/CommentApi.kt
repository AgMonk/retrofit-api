package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.comment.CommentFloorForm
import kot.gin.retrofit.parameter.comment.CommentListForm
import kot.gin.retrofit.parameter.comment.UserCommentForm
import kot.gin.retrofit.parameter.complaint.ComplaintForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.comment.CommentInfo
import kot.gin.retrofit.response.comment.UserComment
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * 回复接口
 * @author Gin
 * @since 2026/4/11 22:35
 */
interface CommentApi {
    /**
     * 查询回复列表
     */
    @POST("/community/comment/list")
    fun list(@Body form: CommentListForm): GF2Call<CommentInfo.Page>

    /**
     * 查询单个楼层
     */
    @POST("/community/comment/floor_info")
    fun floorInfo(@Body form: CommentFloorForm): GF2Call<CommentInfo>

    /**
     * 查询单个楼层
     */
    @POST("/community/comment/detail")
    fun detail(@Body form: CommentFloorForm): GF2Call<CommentInfo>

    /**
     * 查询用户发布的回复, 在用户中心使用
     */
    @POST("/community/comment/user_own_list")
    fun userComments(@Body form: UserCommentForm): GF2Call<UserComment.Page>

    /**
     * 点赞
     */
    @POST("/community/comment/like")
    fun like(@Body form: CommentFloorForm): GF2Call<Void>

    /**
     * 点踩
     */
    @POST("/community/comment/bad")
    fun bad(@Body form: CommentFloorForm): GF2Call<Void>

    /**
     * 举报回复
     */
    @POST("/community/comment/complaint")
    fun complaint(@Body form: ComplaintForm): GF2Call<Void>

    /**
     * 删除回复
     */
    @GET("/community/comment/remove")
    fun remove(@Query("topic_id") topicId: Int, @Query("comment_id") commentId: Int): GF2Call<Void>
}