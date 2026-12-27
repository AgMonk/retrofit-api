package kot.gin.retrofit.response.task

import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.secToZdt

/**
 * 积分变动记录（2026/12 新协议），对应 POST /community/member/score_record
 * @property id 记录ID
 * @property date 记录日期，形如 "2026-12-22"
 * @property logTime 记录时间，Unix 秒级时间戳
 * @property changeType 变动类型：1 获取，2 消耗
 * @property before 变动前积分
 * @property score 变动积分（获取为正，消耗为负）
 * @property reason 变动原因代码，映射见 [reasonDescription]
 * @property logDateTime 记录时间
 * @property reasonDescription 原因中文描述
 */
class ScoreRecord {
    var id: Int = 0
    var date: String = ""
    var logTime: Long = 0
    var changeType: Int = 0
    var before: Int = 0
    var score: Int = 0
    var reason: Int = 0

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val logDateTime get() = logTime.secToZdt()

    val reasonDescription: String
        get() = when (reason) {
            101 -> "人工操作"
            102 -> "签到"
            103 -> "任务"
            104 -> "签到补签"
            201 -> "人工操作"
            202 -> "兑换道具"
            301 -> "任务（修改个性昵称）"
            302 -> "任务（关注3个官号）"
            else -> reason.toString()
        }

    /**
     * 分页响应。服务端返回 cursor 游标；同时兼容官方前端读取的 next_page/last_time/last_id 字段
     */
    class ListBody {
        var list: List<ScoreRecord>? = null
        var cursor: Cursor? = null
        var nextPage: Boolean? = null
        var lastTime: Long? = null
        var lastId: Int? = null

        /** 是否还有下一页，优先使用 cursor.next_page */
        val hasNextPage: Boolean
            get() = cursor?.nextPage ?: nextPage ?: false

        /** 下一页请求使用的游标时间 */
        val nextLastTime: Long
            get() = cursor?.logTime ?: lastTime ?: 0

        /** 下一页请求使用的游标ID */
        val nextLastId: Int
            get() = cursor?.id ?: lastId ?: 0
    }

    class Cursor {
        var id: Int = 0
        var logTime: Long = 0
        var nextPage: Boolean = false
    }
}

// 响应范例
/*
{
  "Code": 0,
  "Message": "OK",
  "data": {
    "list": [
      {
        "id": 1528,
        "date": "2026-12-22",
        "log_time": 1797874399,
        "change_type": 1,
        "before": 3614,
        "score": 40,
        "reason": 103
      }
    ],
    "cursor": {
      "id": 1528,
      "log_time": 1797874399,
      "next_page": false
    }
  }
}
*/