package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.publish.CommentForm
import kot.gin.retrofit.parameter.publish.DraftForm
import kot.gin.retrofit.parameter.publish.DraftIdForm
import kot.gin.retrofit.parameter.publish.TopicPublishForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.draft.DraftDetail
import kot.gin.retrofit.response.draft.DraftId
import kot.gin.retrofit.response.draft.DraftInfo
import kot.gin.retrofit.response.index.TopicCategory
import kot.gin.retrofit.response.publish.EmojiGroup
import kot.gin.retrofit.response.publish.UploadSignature
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Url

/**
 * 主题发布相关接口，包括：草稿、发布、上传，查询表情列表等
 * @author Gin
 * @since 2026/4/11 22:39
 */
interface PublishApi {
    /**
     * 获取草稿列表
     */
    @POST("/community/draft/list")
    fun draftList(): GF2Call<DraftInfo.P>

    /**
     * 获取草稿详情
     */
    @POST("/community/draft/detail")
    fun draftDetail(@Body param: DraftIdForm): GF2Call<DraftDetail>

    /**
     * 新增或修改草稿
     */
    @POST("/community/draft/edit")
    fun draftSave(@Body param: DraftForm): GF2Call<DraftId>

    /**
     * 删除草稿
     */
    @POST("/community/draft/remove")
    fun draftRemove(@Body param: DraftIdForm): GF2Call<Void>

    /**
     * 发布主题, 不会返回主题ID，建议通过 [TopicApi.listByUser] 查询后跳转
     */
    @POST("/community/topic/publish")
    fun topicPublish(@Body param: TopicPublishForm): GF2Call<Void>

    /**
     * 修改主题
     */
    @POST("/community/topic/update")
    fun topicUpdate(@Body param: TopicPublishForm): GF2Call<Void>

    /**
     * 发表回复
     */
    @POST("/community/comment/reply")
    fun commentReply(@Body param: CommentForm): GF2Call<Void>

    /**
     * 获取表情列表
     */
    @GET("/community/emoji")
    fun emojiList(): GF2Call<EmojiGroup.P>

    /**
     * 查询可发布主题的版面
     */
    @GET("/community/publish_category")
    fun publishCategory(): GF2Call<TopicCategory.P>

    /**
     * 获取上传图片时使用的签名
     */
    @POST("/community/signature")
    fun uploadSignature(): GF2Call<UploadSignature>

    /**
     * 刷新图形验证码, 发帖/回复触发风控(响应码 1008)时调用, 返回 base64 图片
     */
    @POST("/community/refresh_graphic_code")
    fun refreshGraphicCode(): GF2Call<String>

    /**
     * 上传图片, 上传成功后图片地址为: https://community-cdn.exiliumgf.com/prod/文件名
     * @param host 图片上传的域名, 来自 [UploadSignature.host]
     * @param body 图片上传的参数, 来自 [UploadSignature.buildBody]
     */
    @POST
    fun upload(@Url host: String, @Body body: MultipartBody): Call<ResponseBody>
}