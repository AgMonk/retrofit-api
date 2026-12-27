package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.common.retrofit.annotation.SField
import kot.gin.retrofit.common.retrofit.annotation.SFields
import kot.gin.retrofit.common.retrofit.annotation.SQuery
import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.PixivRest
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.enums.Restrict
import kot.gin.retrofit.pixiv.response.user.FollowingDetail
import kot.gin.retrofit.pixiv.response.user.UserFollowing
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.*

/**
 * 用户关注相关API
 * @author BX-Gin
 * @since 2025/2/7 14:43
 */
interface UserFollowApi {

    /**
     * 取关一个用户
     * @param userId 用户ID
     * @return PixivCall<Void>
     */
    @FormUrlEncoded
    @POST("rpc_group_setting.php")
    @SFields(
        [
            SField("mode", "del"),
            SField("type", "bookuser"),
        ]
    )
    fun unfollow(@Field("id") userId: Int): PixivCall<Void>

    /**
     * 关注一个用户
     * @param userId 用户ID
     * @param restrict 是否公开
     * @return Call<ResponseBody>
     */
    @FormUrlEncoded
    @POST("bookmark_add.php")
    @SFields(
        [
            SField("mode", "add"),
            SField("type", "user"),
            SField("format", "json"),
            SField("tag", ""),
        ]
    )
    fun follow(
        @Field("user_id") userId: Int,
        @Field("restrict") restrict: Restrict = Restrict.PUBLIC,
    ): Call<ResponseBody>

    /**
     * 查询用户关注列表
     * @param userId 用户ID
     * @param offset 偏移量
     * @param limit 每页条数
     * @param rest 是否公开
     * @param acceptingRequests 仅显示开放约稿的用户 1=true 0=false
     * @return PixivCall<UserFollowing.Body>
     */
    @GET("$AJAX_PREFIX/user/{userId}/following")
    @SQuery("tag", "")
    fun following(
        @Path("userId") userId: Int,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 24,
        @Query("rest") rest: PixivRest = PixivRest.SHOW,
        @Query("acceptingRequests") acceptingRequests: Int = 0,
    ): PixivCall<UserFollowing.Body>

    /**
     * 查询关注详情
     * @param userId 用户ID
     * @return PixivCall<FollowingDetail>
     */
    @GET("$FOLLOWING_PREFIX/details")
    fun details(@Query("user_id") userId: Int): PixivCall<FollowingDetail>

    /**
     * 修改关注的公开性
     * @param userId 用户ID
     * @param restrict 公开性
     * @return PixivCall<Void>
     */
    @FormUrlEncoded
    @POST("$FOLLOWING_PREFIX/restrict_change")
    fun restrict(
        @Field("user_id") userId: Int,
        @Field("restrict") restrict: Restrict = Restrict.PUBLIC,
    ): PixivCall<Void>

    companion object {
        const val FOLLOWING_PREFIX = "$AJAX_PREFIX/following/user"
    }
}