package kot.gin.retrofit.response.message

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.response.base.PageData
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * 消息信息
 * @property id 消息ID
 * @property logTime 消息时间
 * @property topicId 帖子ID
 * @property commentId 评论ID
 * @property commentFloor 评论楼层
 * @property title 标题
 * @property content 内容
 * @property read 是否已读
 * @property avatarUrl 头像
 * @property userId 用户ID(关注)
 * @author Gin
 * @since 2026/4/11 03:04
 */

class MessageInfo {
    var id: Int = 0
    var logTime: String = ""
    var topicId: Int? = null
    var commentId: Int? = null
    var commentFloor: Int? = null
    var title: String = ""
    var content: String? = null
    var userId : Int? = null
    @set: JsonAlias("is_read")
    var read: Boolean = false
    var avatarUrl: String = ""

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val logDateTime get() = logTime.dateTimeToZdt()


    class Body : PageData<MessageInfo>() {
        var unreadNum = 0
    }
}

// 响应范例
/*{
    "id": 57880,
    "log_time": "2026-03-03 01:47:39",
    "topic_id": 117809,
    "comment_id": 108015,
    "comment_floor": 0,
    "title": "李舜生 回复了你",
    "content": "精辟",
    "is_read": true,
    "avatar_url": "https://community-cdn.exiliumgf.com/prod/image/1775113851847.png"
}*/

// 响应范例 关注
/*
*  {
    "id": 3339,
    "log_time": "2026-04-11 03:08:08",
    "user_id": 26717,
    "title": "指挥官#iXhy9i 关注了你",
    "is_read": false,
    "avatar_url": "https://community-cdn.exiliumgf.com/prod/image/1714297366100.png"
}*/