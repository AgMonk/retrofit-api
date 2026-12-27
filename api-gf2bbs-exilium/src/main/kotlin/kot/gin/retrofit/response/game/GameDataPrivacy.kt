package kot.gin.retrofit.response.game

import kot.gin.retrofit.enums.GameDataShowType

/**
 * 游戏数据隐私设置
 * @author Gin
 * @since 2026/5/17 00:37
 */
class GameDataPrivacy (
    val title: String,
    val showType: GameDataShowType,
    val show: Boolean
)