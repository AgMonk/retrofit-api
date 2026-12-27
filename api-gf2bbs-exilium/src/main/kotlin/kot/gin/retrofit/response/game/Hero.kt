package kot.gin.retrofit.response.game

import kot.gin.retrofit.enums.HeroDuty
import kot.gin.retrofit.enums.HeroRank

/**
 * 游戏数据-持有的角色
 * @property duty 职业
 * @property grade 椎体(0~6)
 * @property id id
 * @property lv 等级
 * @property name 名称
 * @property rank 品质
 * @property serialId 序列id
 * @property showPic 显示图片
 * @property skin 皮肤
 * @author Gin
 * @since 2026/4/12 01:48
 */

class Hero {
    var duty: HeroDuty = HeroDuty.ALL
    var grade: Int = 0
    var id: Int = 0
    var lv: Int = 0
    var name: String = ""
    var rank: HeroRank = HeroRank.ALL
    var serialId: Int = 0
    var showPic: String = ""
    var skin: String = ""
}
/*{
    "duty": 4,
    "grade": 6,
    "id": 1057,
    "lv": 60,
    "name": "洛贝拉",
    "rank": 5,
    "serial_id": 1,
    "show_pic": "https://community-cdn.exiliumgf.com/prod/image/1744191374623.png",
    "skin": "https://community-cdn.exiliumgf.com/prod/image/1767951219137.png"
}*/
