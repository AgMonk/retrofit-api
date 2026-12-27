package kot.gin.retrofit.response.task

import com.fasterxml.jackson.annotation.JsonProperty

/**
 * 签到每日奖励条目, 用于月历 days 数组及 next_sign_reward / repair_reward
 * @property day 日期(几号)
 * @property itemId 奖励道具id
 * @property itemName 奖励名称
 * @property itemPic 奖励图标
 * @property itemCount 奖励数量
 * @property isSigned 当日已正常签到
 * @property isRepair 当日已补签
 * @author hjg71
 * @since 2026/12/1 12:45
 */
class SignInRewardDay {
    var day: Int = 0
    var itemId: Long = 0
    var itemName: String = ""
    var itemPic: String? = null
    var itemCount: Int = 0
    // Kotlin 的 isXxx 布尔属性会生成 isXxx*/setXxx 访问器，Jackson 推导出的属性名为 xxx，
    // 无法匹配后端的 is_signed / is_repair，需显式指定 JSON 字段名
    @JsonProperty("is_signed")
    var isSigned: Boolean = false
    @JsonProperty("is_repair")
    var isRepair: Boolean = false
}

// 响应范例
/* {
    "day": 1,
    "item_id": 10001,
    "item_name": "情报拼图",
    "item_pic": "https://community.cdn.sunborngame.com/prod/item/Item_Icon_Stamina.png",
    "item_count": 10,
    "is_signed": true,
    "is_repair": false
}*/
