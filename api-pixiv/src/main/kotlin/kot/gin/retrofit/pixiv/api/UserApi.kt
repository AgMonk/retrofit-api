package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.result.RecommendUserResult
import kot.gin.retrofit.pixiv.response.user.UserInfo
import kot.gin.retrofit.pixiv.response.user.UserInfoFull
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * @author BX-Gin
 * @since 2025/2/7 14:08
 */
interface UserApi {
    /**
     * 查询用户信息
     * @param userId 用户ID
     * @param fullData 是否请求完整信息, 1 = true，不传时响应内容为 [UserInfo]
     * @return PixivCall<UserInfoFull>
     */
    @GET(PREFIX)
    fun info(@Path("userId") userId: Int, @Query("full") fullData: Int? = null): PixivCall<UserInfoFull>

    /**
     * 根据一个用户推荐其他用户和他们的作品
     * @param userId 用户ID
     * @param userNum 推荐数量
     * @param workNum 附带作品数量
     * @param isR18 是否包括R18作品
     * @return PixivCall<RecommendUserResult>
     */
    @GET("$PREFIX/recommends")
    fun recommend(
        @Path("userId") userId: Int,
        @Query("userNum") userNum: Int = 20,
        @Query("workNum") workNum: Int = 3,
        @Query("isR18") isR18: Boolean = true,
    ): PixivCall<RecommendUserResult>


    companion object {
        const val PREFIX = "$AJAX_PREFIX/user/{userId}"
    }
}