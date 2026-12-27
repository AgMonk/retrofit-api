package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.common.retrofit.annotation.SQueries
import kot.gin.retrofit.common.retrofit.annotation.SQuery
import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.FullWorkType
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.profile.ProfileAll
import kot.gin.retrofit.pixiv.response.profile.ProfileTop
import kot.gin.retrofit.pixiv.response.work.UserLatest
import kot.gin.retrofit.pixiv.response.work.UserWork
import kot.gin.retrofit.pixiv.response.work.tag.UserWorkTag
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * 用户作品API
 * @author BX-Gin
 * @since 2025/2/7 15:31
 */
interface UserWorkApi {
    /**
     * 查询用户作品完整概况
     * @param userId Long
     * @return PixivCall<ProfileAll>
     */

    @GET("$PROFILE_PREFIX/all")
    fun all(@Path("userId") userId: Int): PixivCall<ProfileAll>

    /**
     * 查询用户首页概况
     * @param userId Int
     * @return PixivCall<ProfileTop>
     */
    @GET("$PROFILE_PREFIX/top")
    fun top(@Path("userId") userId: Int): PixivCall<ProfileTop>

    /**
     * 查询用户发布的绘画作品(插画和漫画）
     * @param userId Int
     * @param ids Set<Int>
     * @return PixivCall<UserWork>
     */
    @GET("$PROFILE_PREFIX/illusts")
    @SQueries(
        [
            SQuery("is_first_page", "1"),
            SQuery("work_category", "illustManga"),
        ]
    )
    fun illusts(@Path("userId") userId: Int, @Query("ids[]") ids: Set<Int>): PixivCall<UserWork>

    /**
     * 查询用户发布的小说
     * @param userId Int
     * @param ids Set<Int>
     * @return PixivCall<UserWork>
     */
    @GET("$PROFILE_PREFIX/novels")
    fun novels(@Path("userId") userId: Int, @Query("ids[]") ids: Set<Int>): PixivCall<UserWork>


    /**
     * 查询用户作品中使用的标签
     * @param type 作品类型
     * @param userId 用户ID
     * @return PixivCall<List<UserWorkTag>>
     */
    @GET("$WORK_PREFIX/tags")
    fun tags(@Path("userId") userId: Int, @Path("type") type: FullWorkType): PixivCall<List<UserWorkTag>>

    /**
     * 查询含有指定标签的用户作品
     * @param userId 用户ID
     * @param type 作品类型
     * @param tag 标签
     * @param offset 偏移量
     * @param limit 每页条数
     * @return PixivCall<UserWork>
     */
    @GET("$WORK_PREFIX/tag")
    fun tagWorks(
        @Path("userId") userId: Int,
        @Path("type") type: FullWorkType,
        @Query("tag") tag: String,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 24,
    ): PixivCall<UserWork>

    /**
     * 查询用户最新作品
     * @param userId Int
     * @return PixivCall<RecommendBody>
     */
    @GET("$PREFIX/works/latest")
    fun latest(@Path("userId") userId: Int): PixivCall<UserLatest>

    companion object {
        private const val PREFIX = "$AJAX_PREFIX/user/{userId}"
        const val PROFILE_PREFIX = "$PREFIX/profile"
        const val WORK_PREFIX = "$PREFIX/{type}"
    }
}