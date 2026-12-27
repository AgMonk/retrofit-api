package kot.gin.retrofit.response.topic

import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.secToZdt

/**
 * 置顶主题
 * @author hjg71
 * @since 2026/4/13 08:28
 */

class TopicTopped {
    var createTime: Long = 0
    var title: String = ""
    var topicId: Int = 0
    var type: String = ""

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val createDateTime get() = createTime.secToZdt()
}

// 响应范例
/*
{
    "create_time": "1773729094",
    "title": "【镜像冗余】创作者激励活动开启，参与创作赢取现金大奖！",
    "topic_id": 119536,
    "type": "活动"
}*/
