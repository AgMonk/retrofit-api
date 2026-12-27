package kot.gin.retrofit.fanbox.api

import kot.gin.retrofit.fanbox.FanboxCall
import kot.gin.retrofit.fanbox.parameter.CreatorUserIdParam
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * @author BX-Gin
 * @since 2025/2/17 15:21
 */
interface FollowApi {
    /**
     * 关注创作者
     * @param param 参数
     * @return FanboxCall<Void>
     */
    @POST("$PREFIX.create")
    fun create(@Body param: CreatorUserIdParam): FanboxCall<Void>

    /**
     * 取关创作者
     * @param param 参数
     * @return FanboxCall<Void>
     */
    @POST("$PREFIX.delete")
    fun delete(@Body param: CreatorUserIdParam): FanboxCall<Void>

    companion object {
        const val PREFIX = "follow"
    }
}