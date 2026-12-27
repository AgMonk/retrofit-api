package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.TagParam
import kot.gin.retrofit.pixiv.parameter.WorkType
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.tag.CandidateTag
import kot.gin.retrofit.pixiv.response.tag.TagInfo
import kot.gin.retrofit.pixiv.response.tag.WorkTagBody
import retrofit2.http.*

/**
 * 作品标签相关接口
 * @author BX-Gin
 * @since 2025/2/7 10:31
 */
interface WorkTagApi {
    /**
     * 查询指定标签信息
     * @param tag 标签
     * @return PixivCall<TagInfo>
     */
    @GET("$AJAX_PREFIX/tag/info")
    fun info(@Query("tag") tag: String): PixivCall<TagInfo>

    /**
     * 查询指定作品已有标签
     * @param type 艺术作品类型
     * @param id 作品ID
     * @return PixivCall<WorkTagBody>
     */
    @GET("$TYPE_PREFIX/{id}")
    fun tags(@Path("type") type: WorkType, @Path("id") id: Int): PixivCall<WorkTagBody>

    /**
     * 为指定作品删除标签
     * @param type 艺术作品类型
     * @param id 作品ID
     * @param param 参数
     * @return PixivCall<Void>
     */
    @POST("$TYPE_PREFIX/{id}/delete")
    fun delete(@Path("type") type: WorkType, @Path("id") id: Int, @Body param: TagParam): PixivCall<Void>

    /**
     * 为指定作品添加标签
     * @param type 艺术作品类型
     * @param id 作品ID
     * @param param 参数
     * @return PixivCall<Void>
     */
    @POST("$TYPE_PREFIX/{id}/add")
    fun add(@Path("type") type: WorkType, @Path("id") id: Int, @Body param: TagParam): PixivCall<WorkTagBody>

    /**
     * 根据关键字查询相关的标签
     * @param keyword 关键字
     * @param type 查询的作品类型，默认为所有作品类型
     * @return PixivCall<CandidateTag.Body>
     */
    @GET("$TAGS_PREFIX/suggest_by_word")
    fun suggest(
        @Query("word") keyword: String,
        @Query("content_types_to_count[]") type: Set<String> = WorkType.entries.map { it.parameterValue() }.toSet(),
    ): PixivCall<CandidateTag.Body>

    companion object {
        const val TAGS_PREFIX = "$AJAX_PREFIX/tags"
        const val TYPE_PREFIX = "$TAGS_PREFIX/{type}"
    }
}