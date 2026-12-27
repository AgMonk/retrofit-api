package kot.gin.retrofit.response.login

/**
 * @property token 登录令牌, 传入后续请求的Header中，Key： Authorization
 * @author hjg71
 * @since 2026/4/9 15:10
 */

class LoginResult {
    var channelId: Int = 0
    var platformId: Int = 0
    var token: String = ""
    var traceId: String = ""
    var uid: Int = 0

    val authToken: AuthToken?
        get() = AuthToken.fromToken(token)

    class P {
        var account: LoginResult = LoginResult()
    }
}