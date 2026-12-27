package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.user.BlockUserForm
import kot.gin.retrofit.parameter.user.ComplaintUserForm
import kot.gin.retrofit.parameter.user.FeedbackForm
import kot.gin.retrofit.parameter.user.LockUserForm
import kot.gin.retrofit.parameter.user.SetPlayingShowForm
import kot.gin.retrofit.parameter.user.UserDetailForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.base.PageData
import kot.gin.retrofit.response.user.UserDetail
import kot.gin.retrofit.response.user.UserFollowed
import kot.gin.retrofit.response.user.UserRecommend
import retrofit2.http.*

/**
 * @author Gin
 * @since 2026/4/11 22:39
 */
interface UserApi {
    /**
     * 查询用户详情信息, 用于用户中心
     */
    @POST("/community/member/info")
    fun detail(@Body form: UserDetailForm = UserDetailForm()): GF2Call<UserDetail.P>

    /**
     * 关注用户
     */
    @GET("/community/member/follow/{id}")
    fun follow(@Path("id") id: Int): GF2Call<Void>

    /**
     * 查询用户关注列表
     * @param uid 用户ID 0表示当前用户
     */
    @GET("/community/member/follows")
    fun follows(
        @Query("uid") uid: Int = 0,
        @Query("page_num") page: Int = 1,
        @Query("page_size") size: Int = 10,
    ): GF2Call<PageData<UserFollowed>>

    /**
     * 查询用户粉丝列表
     */
    @GET("/community/member/fans")
    fun fans(
        @Query("uid") uid: Int = 0,
        @Query("page_num") page: Int = 1,
        @Query("page_size") size: Int = 10,
    ): GF2Call<PageData<UserFollowed>>

    /**
     * 查询可能感兴趣的人
     */
    @GET("/community/user_recommend")
    fun recommend(): GF2Call<List<UserRecommend>>

    /**
     * 屏蔽用户，再次执行则取消
     */
    @POST("/community/member/block")
    fun block(@Body form: BlockUserForm): GF2Call<Void>

    /**
     * 举报用户
     */
    @POST("/community/member/complaint")
    fun complaint(@Body form: ComplaintUserForm): GF2Call<Void>

    /**
     * 设置个人主页展示的战绩类型
     */
    @POST("/community/member/set_playing_show")
    fun setPlayingShow(@Body form: SetPlayingShowForm): GF2Call<Void>

    /**
     * 封禁/禁言用户（管理员）
     */
    @POST("/community/member/lock")
    fun lock(@Body form: LockUserForm): GF2Call<Void>

    /**
     * 拉黑/解黑用户
     */
     @POST("/community/member/black")
    fun black(@Body form: UserDetailForm): GF2Call<Void>

    /**
     * 提交用户反馈
     */
    @POST("/community/member/feedback")
    fun feedback(@Body form: FeedbackForm): GF2Call<Void>


}