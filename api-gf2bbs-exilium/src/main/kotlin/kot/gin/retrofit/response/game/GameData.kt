package kot.gin.retrofit.response.game

/**
 * 游戏数据
 * @property baseInfo 基础信息
 * @property heroList 持有角色列表
 * @property stageInfo 战绩信息
 * @property themeInfo 主题活动参与情况
 * @property userInfo 玩家信息
 * @author Gin
 * @since 2026/4/12 01:48
 */

class GameData {
    var baseInfo: BaseInfo = BaseInfo()
    var heroList: List<Hero> = listOf()
    var stageInfo: StageInfo = StageInfo()
    var themeInfo: List<ThemeEvent> = listOf()
    var userInfo: UserInfo = UserInfo()
}