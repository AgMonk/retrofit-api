package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.config.PrivacyForm
import kot.gin.retrofit.parameter.config.UserModifyForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.config.AvatarFrame
import kot.gin.retrofit.response.config.AvatarInfo
import kot.gin.retrofit.response.config.PrivacyProperty
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * 个人配置接口
 * @author Gin
 * @since 2026/4/11 22:39
 */
interface ConfigApi {
    /**
     * 查询当前账号隐私设置
     */
    @POST("/community/member/privacy")
    fun privacy(): GF2Call<PrivacyProperty.P>

    /**
     * 修改隐私设置
     */
    @POST("/community/member/set_privacy")
    fun setPrivacy(@Body form: PrivacyForm): GF2Call<Void>

    /**
     * 修改个人资料
     */
    @POST("/community/member/modify")
    fun modify(@Body form: UserModifyForm): GF2Call<Void>

    /**
     * 查询备选的头像列表
     */
    @GET("/community/avatar_list")
    fun avatarList(): GF2Call<AvatarInfo.P>

    /**
     * 查询备选的头像框列表
     */
    @GET("/community/avatar_frame_list")
    fun avatarFrameList(): GF2Call<List<AvatarFrame>>
}