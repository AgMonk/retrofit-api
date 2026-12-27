package kot.gin.retrofit.response.comment

import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.utils.DateTimeUtils
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * 用户发布的回复
 * @author hjg71
 * @since 2026/4/13 17:27
 */
class UserComment {
    var commentId: Int = 0
    var content: String = ""
    var createTime: String = ""
    var title: String = ""
    var topicId: Int = 0

    @get:JsonFormat(pattern = DateTimeUtils.DEFAULT_DATE_TIME_PATTERN)
    val createDateTime get() = createTime.dateTimeToZdt()

    class Page {
        var lastTid = 0
        var createTime: Long = 0
        var nextPage: Boolean = false
        var list: List<UserComment> = listOf()
    }
}

// 响应范例
//{
//                "content": "<p>一般来说一个月左右吧</p>",
//                "create_time": "2026-04-13 14:43:18",
//                "title": "啊？这家吗 五一南京东路人数不要爆炸啊",
//                "topic_id": 123633
//            }