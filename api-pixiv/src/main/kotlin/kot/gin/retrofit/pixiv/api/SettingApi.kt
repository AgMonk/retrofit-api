package kot.gin.retrofit.pixiv.api

import kot.gin.retrofit.pixiv.PixivCall
import kot.gin.retrofit.pixiv.parameter.HideAiWorksParam
import kot.gin.retrofit.pixiv.parameter.UserXRestrictParam
import kot.gin.retrofit.pixiv.repository.PixivApiRepository.Companion.AJAX_PREFIX
import kot.gin.retrofit.pixiv.response.setting.AccountSetting
import kot.gin.retrofit.pixiv.response.setting.PixivSettings
import kot.gin.retrofit.pixiv.response.setting.ToggleSettingItem
import kot.gin.retrofit.pixiv.response.setting.UserStatus
import retrofit2.Call
import retrofit2.http.*

/**
 * 当前用户的设置相关API
 * @author BX-Gin
 * @since 2025/2/6 14:24
 */
interface SettingApi {
    /**
     * 查询账号设置，暂仅用于获取token
     * @return Call<AccountSetting>
     */
    @GET("settings/account")
    fun account(): Call<AccountSetting>

    /**
     * 查询全局设置
     * @return PixivCall<PixivSettings>
     */
    @GET(PREFIX)
    fun setting(): PixivCall<PixivSettings>

    /**
     * 修改通知设置
     * @param key 来自 [ToggleSettingItem.settingKey]
     * @param value 0 = 关闭，1 = 开启
     * @return PixivCall<Void>
     */
    @FormUrlEncoded
    @POST("$AJAX_PREFIX/notification/update")
    fun notificationUpdate(@Field("key") key: String, @Field("value") value: Int): PixivCall<Void>

    /**
     * 查询自身设置
     * @return PixivCall<UserStatus.Body>
     */
    @GET("$PREFIX/self")
    fun self(): PixivCall<UserStatus.Body>

    /**
     * 隐藏AI作品
     * @param param 参数
     * @return PixivCall<Void>
     */
    @POST("$PREFIX/hide_ai_works")
    fun hideAiWorks(@Body param: HideAiWorksParam): PixivCall<Void>

    /**
     * 设置敏感内容浏览范围
     * @param param 参数
     * @return PixivCall<Void>
     */
    @POST("$PREFIX/user_x_restrict")
    fun xRestrict(@Body param: UserXRestrictParam): PixivCall<Void>


    companion object {
        const val PREFIX = "$AJAX_PREFIX/settings"
    }
}