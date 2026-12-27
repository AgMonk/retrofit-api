package kot.gin.retrofit.parameter.game

import kot.gin.retrofit.enums.HeroDuty
import kot.gin.retrofit.enums.HeroRank

/**
 * 角色列表参数
 * @property duty 角色职业
 * @property rank 角色品质
 * @author Gin
 * @since 2026/4/12 16:03
 */
data class HeroListForm(
    var duty: HeroDuty = HeroDuty.ALL,
    var rank: HeroRank = HeroRank.ALL,
)