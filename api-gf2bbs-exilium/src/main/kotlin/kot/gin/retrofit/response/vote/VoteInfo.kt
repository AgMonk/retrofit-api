package kot.gin.retrofit.response.vote

import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_FORMATTER
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * @author Gin
 * @since 2026/5/28 22:10
 * @property voteId 投票ID
 * @property title 投票标题
 * @property maxSelect 最大选择数量
 * @property expireAt 过期时间
 * @property options 投票选项列表
 * @property status 投票状态
 * @property totalVotes 总投票数
 * @property hasVoted 是否已投票
 */
class VoteInfo {
    var voteId: Int = 0
    var title: String = ""
    var maxSelect: Int = 0
    var expireAt: String = ""
    var options: List<VoteOption> = emptyList()
    var status: Int = 0
    var totalVotes: Int = 0
    var hasVoted: Boolean = false

    val expiredDateTime get() = expireAt.dateTimeToZdt(DEFAULT_DATE_TIME_FORMATTER)


}

// 结构范例

/*
* {
    "vote_id": 4,
    "title": "今晚牢指陪哪个？",
    "max_select": 1,
    "expire_at": "2026-05-29 06:00:00",
    "options": [
        {
            "id": 15,
            "name": "白闪电",
            "count": 0,
            "percent": 0,
            "is_checked": false
        },
        {
            "id": 16,
            "name": "黑闪电",
            "count": 0,
            "percent": 0,
            "is_checked": false
        }
    ],
    "status": 1,
    "total_votes": 39,
    "has_voted": false
}
* */