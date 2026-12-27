package kot.gin.retrofit.iwara.api

import kot.gin.retrofit.common.retrofit.TodoField
import kot.gin.retrofit.iwara.parameter.LoginForm
import kot.gin.retrofit.iwara.response.IwaraToken
import kot.gin.retrofit.iwara.response.PageData
import kot.gin.retrofit.iwara.response.user.*
import retrofit2.Call
import retrofit2.http.*

/**
 * 登录API
 * @author BX-Gin
 * @since 2025/2/17 16:01
 */
interface UserApi {
    /**
     * 登录，获取刷新令牌
     * @param form LoginForm
     * @return Call<IwaraToken>
     */
    @POST("$PREFIX_USER/login")
    fun login(@Body form: LoginForm): Call<IwaraToken>

    /**
     * 使用刷新令牌获取访问令牌
     * @return Call<IwaraToken>
     */
    @POST("$PREFIX_USER/token")
    fun accessToken(): Call<IwaraToken>

    /**
     * 查询自己的用户信息
     * @return Call<UserInfoFull>
     */
    @GET(PREFIX_USER)
    fun info(): Call<UserInfoFull>

    /**
     * 提醒消息计数
     * @return Call<UserCounts>
     */
    @GET("$PREFIX_USER/counts")
    fun counts(): Call<UserCounts>

    /**
     * 查询用户的关注列表
     * @param userId [IwaraUser.id]
     * @param limit 每页数量
     * @param page 页码
     * @return Call<PageData<IwaraUser>>
     */
    @GET("$PREFIX_USER/{id}/following")
    fun following(
        @Path("id") userId: String,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
    ): Call<PageData<UserInteraction>>

    /**
     * 查询用户的粉丝列表
     * @param userId [IwaraUser.id]
     * @param limit 每页数量
     * @param page 页码
     * @return Call<PageData<IwaraUser>>
     */
    @GET("$PREFIX_USER/{id}/followers")
    fun followers(
        @Path("id") userId: String,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
    ): Call<PageData<UserInteraction>>

    /**
     * 用户概况
     * @param username String
     * @return Call<UserProfile>
     */
    @GET("$PREFIX_PROFILE/{username}")
    fun profile(@Path("username") username: String): Call<UserProfile>

    @GET("config")
    fun config(): Call<TodoField>

    companion object {
        const val PREFIX_USER = "user"
        const val PREFIX_PROFILE = "profile"
    }
}