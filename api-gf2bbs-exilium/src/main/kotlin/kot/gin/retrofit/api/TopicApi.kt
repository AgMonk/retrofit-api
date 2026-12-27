package kot.gin.retrofit.api

import kot.gin.retrofit.common.retrofit.annotation.SQueries
import kot.gin.retrofit.common.retrofit.annotation.SQuery
import kot.gin.retrofit.enums.TopicSortType
import kot.gin.retrofit.parameter.complaint.ComplaintForm
import kot.gin.retrofit.parameter.topic.TopicAiForm
import kot.gin.retrofit.parameter.topic.TopicLikesForm
import kot.gin.retrofit.parameter.topic.TopicResetThemeForm
import kot.gin.retrofit.parameter.topic.TopicSilentForm
import kot.gin.retrofit.parameter.vote.VoteForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.base.PageData
import kot.gin.retrofit.response.topic.*
import kot.gin.retrofit.response.vote.VoteSubmitResult
import retrofit2.http.*

/**
 * 主题接口
 * @author Gin
 * @since 2026/4/11 22:36
 */
interface TopicApi {
    /**
     * 获取置顶主题
     * @param categoryId 分类id，来自：[kot.gin.retrofit.response.index.TopicCategory.id]
     */
    @GET("/community/top")
    fun top(@Query("category_id") categoryId: Int): GF2Call<List<TopicTopped>>

    /**
     * 查询关注用户发布的主题，用户首页“关注”
     * @param lastTid 来自上一次请求结果，默认为0
     * @param pubTime 来自上一次请求结果，默认为0
     */
    @GET("/community/topic/list")
    @SQuery("query_type", "3")
    fun listByFollow(
        @Query("last_tid") lastTid: Long = 0,
        @Query("pub_time") pubTime: Long = 0,
        @Query("sort_type") sortType: TopicSortType = TopicSortType.DEFAULT,
        @Query("category_id") categoryId: Int = 100,
        @Query("reply_time") replyTime: Long = 0,
        @Query("hot_value") hotValue: Long = 0,
        @Query("update_time") updateTime: Long = 0,
        @Query("is_new_mark") isNewMark: Int = 0,
    ): GF2Call<TopicInfoPage>

    /**
     * 查询分类（版面）下的主题，用于除”关注“外所有版面
     * @param categoryId 分类id，来自：[kot.gin.retrofit.response.index.TopicCategory.id]
     * @param sortType 排序方式
     * @param lastTid 来自上一次请求结果，默认为0
     * @param pubTime 来自上一次请求结果，默认为0
     * @param replyTime 来自上一次请求结果，默认为0
     * @param hotValue 来自上一次请求结果，默认为0
     */
    @GET("/community/topic/list")
    @SQuery("query_type", "1")
    fun listByCategory(
        @Query("category_id") categoryId: Int,
        @Query("sort_type") sortType: TopicSortType = TopicSortType.DEFAULT,
        @Query("last_tid") lastTid: Long = 0,
        @Query("pub_time") pubTime: Long = 0,
        @Query("reply_time") replyTime: Long = 0,
        @Query("hot_value") hotValue: Long = 0,
        @Query("update_time") updateTime: Long = 0,
        @Query("is_new_mark") isNewMark: Int = 0,
        @Query("category_sub_id") categorySubId: Int? = null,
    ): GF2Call<TopicInfoPage>

    @GET("/community/topic/list")
    @SQueries(
        [
            SQuery("query_type", "6"),
            SQuery("category_id", "5"),
        ]
    )
    fun listByOfficial(
        @Query("sort_type") sortType: TopicSortType = TopicSortType.DEFAULT,
        @Query("last_tid") lastTid: Long = 0,
        @Query("pub_time") pubTime: Long = 0,
        @Query("reply_time") replyTime: Long = 0,
        @Query("hot_value") hotValue: Long = 0,
        @Query("category_sub_id") categorySubId: Int? = null,
        @Query("update_time") updateTime: Long = 0,
        @Query("is_new_mark") isNewMark: Int = 0,
    ): GF2Call<TopicInfoPage>

    /**
     * 查询用户收藏的主题
     * @param sortType 排序方式
     * @param userId 用户id, 传0表示自己
     * @param pageNum 页数
     * @param pageSize 页大小
     */
    @GET("/community/topic/list")
    @SQuery("query_type", "2")
    fun listUserFavor(
        @Query("user_id") userId: Int = 0,
        @Query("page_num") pageNum: Int = 1,
        @Query("page_size") pageSize: Int = 20,
        @Query("sort_type") sortType: TopicSortType = TopicSortType.DEFAULT,
        @Query("category_id") categoryId: Int = 100,
    ): GF2Call<PageData<TopicInfo>>

    /**
     * 查询用户发布的主题
     * @param sortType 排序方式
     * @param userId 用户id, 传0表示自己
     * @param lastTid 来自上最后一次请求结果，默认为0
     * @param pubTime 来自上最后一次请求结果，默认为0
     */
    @GET("/community/topic/list")
    @SQuery("query_type", "4")
    fun listByUser(
        @Query("user_id") userId: Int = 0,
        @Query("last_tid") lastTid: Long = 0,
        @Query("pub_time") pubTime: Long = 0,
        @Query("sort_type") sortType: TopicSortType = TopicSortType.DEFAULT,
        @Query("category_id") categoryId: Int = 100,
        @Query("reply_time") replyTime: Long = 0,
        @Query("hot_value") hotValue: Long = 0,
        @Query("update_time") updateTime: Long = 0,
        @Query("is_new_mark") isNewMark: Int = 0,
    ): GF2Call<TopicInfoPage>

    /**
     * 查询话题下主题
     */
    @GET("/community/topic/list")
    @SQuery("query_type", "5")
    fun listByTheme(
        @Query("theme_id") themeId: Int = 0,
        @Query("sort_type") sortType: TopicSortType = TopicSortType.DEFAULT,
        @Query("reply_time") replyTime: Long = 0,
        @Query("hot_value") hotValue: Long = 0,
        @Query("category_id") categoryId: Int = 100,
        @Query("last_tid") lastTid: Long = 0,
        @Query("pub_time") pubTime: Long = 0,
        @Query("update_time") updateTime: Long = 0,
        @Query("is_new_mark") isNewMark: Int = 0,
    ): GF2Call<TopicInfoPage>

    /**
     * 查询主题详情
     */
    @GET("/community/topic/{id}")
    fun detail(@Path("id") id: Int): GF2Call<TopicDetail>

    /**
     * 分享主题(用于完成日常任务)
     */
    @GET("/community/topic/share/{id}")
    fun share(@Path("id") id: Int): GF2Call<ShareResult>

    /**
     * 查询主题的点赞用户列表, 主题详情页"最近赞过的人"
     */
    @POST("/community/topic/likes")
    fun likes(@Body form: TopicLikesForm): GF2Call<PageData<TopicLikeUser>>

    /**
     * 点赞主题，再次执行或执行点踩则取消
     */
    @GET("/community/topic/like/{id}")
    fun like(@Path("id") id: Int): GF2Call<Void>

    /**
     * 点踩主题,再次执行或执行点赞则取消
     */
    @GET("/community/topic/bad/{id}")
    fun bad(@Path("id") id: Int): GF2Call<Void>

    /**
     * 收藏主题，再次执行则取消
     */
    @GET("/community/topic/favor/{id}")
    fun favor(@Path("id") id: Int): GF2Call<Void>

    /**
     * 举报主题
     */
    @POST("/community/topic/complaint")
    fun complaint(@Body form: ComplaintForm): GF2Call<Void>

    /**
     * 删除主题
     */
    @GET("/community/topic/remove/{id}")
    fun remove(@Path("id") id: Int): GF2Call<Void>

    /**
     * 提交投票
     */
    @POST("/community/topic/vote_submit")
    fun voteSubmit(@Body form: VoteForm): GF2Call<VoteSubmitResult>

    /**
     * 移动主题到其他版面（管理员）
     */
    @GET("/community/topic/switch")
    fun switchTopic(
        @Query("topic_id") topicId: Int,
        @Query("category_id") categoryId: Int,
    ): GF2Call<Void>

    /**
     * 设置主题显示状态（管理员）
     */
    @POST("/community/topic/set_silent")
    fun setSilent(@Body form: TopicSilentForm): GF2Call<Void>

    /**
     * 设置主题是否为 AI 内容（管理员）
     */
    @POST("/community/topic/set_ai")
    fun setAi(@Body form: TopicAiForm): GF2Call<Void>

    /**
     * 重置主题关联话题（管理员）
     */
    @POST("/community/topic/reset_theme")
    fun resetTheme(@Body form: TopicResetThemeForm): GF2Call<Void>
}