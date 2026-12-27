package kot.gin.retrofit.parameter.login

/**
 * 游戏账号快捷登录（跳过社区绑定引导）请求体
 * @param gameToken 游戏侧登录返回的 token
 */
data class GameSkipForm(
    val gameToken: String,
)