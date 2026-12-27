package kot.gin.retrofit.parameter.game

/**
 * 查询游戏数据参数，留空则查询当前用户
 * @author Gin
 * @since 2026/4/12 01:46
 */
data class GameDataForm(val uid: Int? = null)