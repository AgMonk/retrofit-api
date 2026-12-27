package kot.gin.retrofit.response.game

/**
 * 游戏数据-基础信息
 * @property achievementCount 成就数量
 * @property activeDays 活跃天数
 * @property heroCount 角色数量
 * @property mainStage 主线关卡
 * @property skinCount 皮肤数量
 * @property weaponCount 武器数量
 * @author Gin
 * @since 2026/4/12 01:57
 */

class BaseInfo {
    var achievementCount: Int = 0
    var activeDays: Int = 0
    var heroCount: Int = 0
    var mainStage: String = ""
    var skinCount: Int = 0
    var weaponCount: Int = 0
}

/*{
     "achievement_count": 515,
     "active_days": 842,
     "hero_count": 45,
     "main_stage": "8-10",
     "skin_count": 39,
     "weapon_count": 96
 }*/