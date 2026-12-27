package kot.gin.retrofit.response.task

/**
 * 签到领取记录, 2026/12/01 新协议, 游标分页(无传统页码)
 * @property list 当前页记录, 服务端在无记录时返回 null
 * @property nextId 下一页游标, 前端以其为 last_id 继续请求; nextPage 为 false 时无效
 * @property nextPage 是否还有下一页
 * @property total 记录总数
 * @author hjg71
 * @since 2026/12/1 12:45
 */
class SignInHistory {
    var list: List<Item>? = null
    var nextId: Long = 0
    var nextPage: Boolean = false
    var total: Long = 0

    /**
     * @property id 记录id, 同时作为分页游标
     * @property createTime 领取时间, Unix 秒级时间戳(UTC+8 展示)
     * @property rewardItems 奖励内容描述
     */
    class Item {
        var id: Long = 0
        var createTime: Long = 0
        var rewardItems: String = ""
    }
}

// 响应范例
/* {
    "list": [{"id": 100, "create_time": 1764547200, "reward_items": "情报拼图x10"}],
    "next_id": 99,
    "next_page": true,
    "total": 15
}*/
