package kot.gin.retrofit.api

import kot.gin.retrofit.parameter.login.FetchCodeForm
import kot.gin.retrofit.parameter.login.GameSkipForm
import kot.gin.retrofit.parameter.login.LoginCodeForm
import kot.gin.retrofit.parameter.login.LoginPwdForm
import kot.gin.retrofit.repository.GF2Call
import kot.gin.retrofit.response.login.LoginResult
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * 登录相关接口，包括账号密码登录，获取验证码，验证码登录; 登录成功后[kot.gin.retrofit.interceptor.AuthorizationInterceptor] 会自动保存授权令牌
 * @author hjg71
 * @since 2026/4/9 14:58
 */
interface LoginApi {
    /**
     * 账号密码登录
     */
    @POST("/login/account")
    fun loginPwd(@Body form: LoginPwdForm): GF2Call<LoginResult.P>

    /**
     * 发送验证码到手机
     */
    @POST("/login/send_msg")
    fun fetchCode(@Body form: FetchCodeForm): GF2Call<Void>

    /**
     * 使用验证码登录
     */
    @POST("/login/sms")
    fun loginCode(@Body form: LoginCodeForm): GF2Call<LoginResult.P>

    /**
     * 游戏账号快捷登录（使用游戏侧 game_token 换取社区 token）
     */
    @POST("/login/game_skip")
    fun gameSkip(@Body form: GameSkipForm): GF2Call<LoginResult.P>
}