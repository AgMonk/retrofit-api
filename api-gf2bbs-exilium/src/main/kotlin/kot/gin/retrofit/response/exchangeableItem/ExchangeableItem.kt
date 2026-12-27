package kot.gin.retrofit.response.exchangeableItem

import com.fasterxml.jackson.annotation.JsonValue

/**
 * 可兑换道具
 * @property exchangeId 可兑换道具ID
 * @property itemName 道具名称
 * @property itemCount 道具数量
 * @property itemPic 道具图标地址
 * @property itemContext 道具描述
 * @property useScore 使用所需分数
 * @property exchangeCount 已兑换数量
 * @property maxExchangeCount 最大兑换数量
 * @property cycle 兑换周期
 * @property soldOut 是否已售罄
 * @author hjg71
 * @since 2026/4/10 11:06
 */

class ExchangeableItem {
    var exchangeId: Int = 0
    var itemName: String = ""
    var itemCount: Int = 0
    var itemPic: String = ""
    var itemContext: String = ""
    var useScore: Int = 0
    var exchangeCount: Int = 0
    var maxExchangeCount: Int = 0
    var cycle: Cycle = Cycle.DAY
    /** 道具类型：0 普通道具，1 特殊道具（头像框等） */
    var itemType: Int = 0
    /** 兑换开始时间，Unix 秒级时间戳；0 表示不限 */
    var startTime: Long = 0
    /** 兑换结束时间，Unix 秒级时间戳；0 表示不限 */
    var endTime: Long = 0
    /** 奖励类型：1 道具，2 头像框 */
    var rewardType: Int = 0

    val soldOut: Boolean
        get() = exchangeCount == maxExchangeCount

    enum class Cycle(@JsonValue val value: String, val description: String) {
        DAY("day", "每天"),
        WEEK("week", "每周"),
        MONTH("month", "每月"),
        YEAR("year", "每年"),
        LIFE("life", "永久"),
        /** 限时/当期兑换，配合 start_time/end_time 使用 */
        PERIOD("period", "限时"),
    }
}

//结构范例
/*
* {
                "exchange_id": 1,
                "item_name": "情报拼图",
                "item_count": 10,
                "item_pic": "https://community.cdn.sunborngame.com/prod/item/Item_Icon_Stamina.png",
                "item_context": "",
                "use_score": 30,
                "exchange_count": 2,
                "max_exchange_count": 2,
                "cycle": "day"
            }
* */