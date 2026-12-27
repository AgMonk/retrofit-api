package kot.gin.retrofit.response.task

/**
 * 签到面板数据, 2026/12/01 新协议, 替代原 get_current_sign_in_status 与 get_month_sign_in_status
 * @property normal 普通签到月历; 兼容说明: 旧格式顶层即月历数据, 此时该字段为 null
 * @property limited 限定签到活动, 无活动时为 null
 * @property score 当前积分, 缺失时前端调 member/info 兜底
 * @property nowTime 服务器当前日期, 形如 "YYYY-MM-DD"; 签到/补签前前端校验其是否变更, 防跨天错签
 * @property recommend 签到面板推荐主题
 * @author hjg71
 * @since 2026/12/1 12:45
 */
class SignInRecord {
    var normal: SignInMonth? = null
    var limited: SignInLimited? = null
    var score: Long? = null
    var nowTime: String = ""
    var recommend: List<SignInRecommend> = listOf()
}

// 响应范例
/* {
    "normal": {
        "year": 2026, "month": 12, "today": 1,
        "total_days": 31, "signed_count": 1,
        "days": [{"day": 1, "item_id": 10001, "item_name": "情报拼图",
                  "item_pic": "https://community.cdn.sunborngame.com/prod/item/Item_Icon_Stamina.png",
                  "item_count": 10, "is_signed": true, "is_repair": false}],
        "today_signed": true, "today_repaired": false,
        "repair_remain": 3, "repair_count": 0, "can_repair": false,
        "next_sign_reward": {"day": 2, "item_id": 10002, "item_name": "数据链路",
                             "item_pic": null, "item_count": 50}
    },
    "limited": {
        "detail": { "...": "同 SignInMonth" },
        "start_time": "2026-12-01 00:00",
        "end_time": "2026-12-31 23:59"
    },
    "score": 150,
    "now_time": "2026-12-01",
    "recommend": [{"topic_id": 123, "title": "标题", "nick_name": "用户",
                   "publish_time": "2026-12-01T10:00:00", "cover_pic": null,
                   "link_url": "/threadInfo?id=123", "sort": 1}]
}*/
