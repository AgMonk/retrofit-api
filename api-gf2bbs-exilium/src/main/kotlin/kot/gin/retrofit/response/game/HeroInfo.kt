package kot.gin.retrofit.response.game

import kot.gin.retrofit.enums.HeroDuty
import kot.gin.retrofit.enums.HeroRank

/**
 * 当前账号的角色信息
 * @property heroId  id
 * @property name 角色名称
 * @property showPic 显示头像
 * @property duty 职业
 * @property rank 品质
 * @property heroLevel 角色等级
 * @property heroSkinId 皮肤id
 * @property skin 皮肤头像
 * @property serialId 序列id
 * @author Gin
 * @since 2026/4/12 16:06
 */

class HeroInfo {
    var heroId: Int = 0
    var name: String = ""
    var showPic: String = ""
    var duty: HeroDuty = HeroDuty.ALL
    var rank: HeroRank = HeroRank.ALL
    var heroLevel: Int = 0
    var heroSkinId: Int = 0
    var skin: String = ""
    var serialId: Int = 0
    var heroGrade: Int = 0

    class P{
        var list: List<HeroInfo> = listOf()
    }
}

/*响应范例:{
                "hero_id": 1057,
                "name": "洛贝拉",
                "show_pic": "https://community-cdn.exiliumgf.com/prod/image/1744191374623.png",
                "duty": 4,
                "rank": 5,
                "hero_level": 60,
                "hero_skin_id": 1105702,
                "skin": "https://community-cdn.exiliumgf.com/prod/image/1767951219137.png",
                "serial_id": 1
            }*/