package kot.gin.retrofit.fanbox.api

import kot.gin.retrofit.fanbox.FanboxCall
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * 创作者API
 * @author BX-Gin
 * @since 2025/2/17 14:11
 */
interface CreatorApi {
    // 查询创作者信息
    @GET("$PREFIX.get")
    fun get(@Query("creatorId") creatorId: String): FanboxCall<Any>

    // 获取推荐创作者
    @GET("$PREFIX.listRecommended")
    fun listRecommended(@Query("limit") limit: Int = 8): FanboxCall<Any>

    // 查询相关创作者
    @GET("$PREFIX.listRelated")
    fun listRelated(
        @Query("userId") userId: Int,
        @Query("limit") limit: Int = 8,
        @Query("method") method: String = "diverse",
    ): FanboxCall<Any>

    companion object {
        const val PREFIX = "creator"
    }
}