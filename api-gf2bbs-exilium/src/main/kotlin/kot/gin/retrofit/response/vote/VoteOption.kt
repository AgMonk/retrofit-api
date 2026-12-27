package kot.gin.retrofit.response.vote

import com.fasterxml.jackson.annotation.JsonAlias

/**
 * @author Gin
 * @since 2026/5/28 22:11
 * @property id 投票选项ID
 * @property name 投票选项名称
 * @property count 投票选项数量
 * @property percent 投票选项占比
 * @property isChecked 是否已选择
 */
class VoteOption {
    var id: Int = 0
    var name: String = ""
    var count: Int = 0
    var percent: Double = 0.0
    @set: JsonAlias("is_checked")
    var isChecked: Boolean = false
}

// 结构范例
/*{
    "id": 15,
    "name": "白闪电",
    "count": 0,
    "percent": 0,
    "is_checked": false
}*/