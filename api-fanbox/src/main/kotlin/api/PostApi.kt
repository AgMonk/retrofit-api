package kot.gin.retrofit.fanbox.api

import kot.gin.retrofit.fanbox.FanboxCall
import retrofit2.http.GET
import retrofit2.http.Query
import java.time.LocalDateTime

/**
 * 作品API
 * @author BX-Gin
 * @since 2025/2/17 14:11
 */
interface PostApi {
    // 分页查询创建者作品
    @GET("$PREFIX.listCreator")
    fun listCreator(
        @Query("creatorId") creatorId: String,
        @Query("limit") limit: Int = 10,
        @Query("maxId") maxId: Int? = null,
        @Query("maxPublishedDatetime") maxPublishedDatetime: LocalDateTime? = null,
    ): FanboxCall<Any>

    // 查询创作者作品分页链接
    @GET("$PREFIX.paginateCreator")
    fun paginateCreator(@Query("creatorId") creatorId: String): FanboxCall<List<String>>


    companion object {
        const val PREFIX = "post"
    }
}