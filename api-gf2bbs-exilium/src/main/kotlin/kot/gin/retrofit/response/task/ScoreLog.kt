package kot.gin.retrofit.response.task

import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * 积分变动记录
 * @property score 积分
 * @property reason 原因
 * @property logTime 时间
 * @property logDateTime 时间
 * @author hjg71
 * @since 2026/4/14 09:24
 */
class ScoreLog {
    var score: Int = 0
    var reason: String = ""
    var logTime: String = ""

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val logDateTime get() = logTime.dateTimeToZdt()

// 响应范例
//{
//    "score": -30,
//    "reason": "兑换道具",
//    "log_time": "2026-02-28 00:10:14"
//}
}

