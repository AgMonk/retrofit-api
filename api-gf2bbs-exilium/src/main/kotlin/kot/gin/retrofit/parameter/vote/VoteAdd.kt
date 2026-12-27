package kot.gin.retrofit.parameter.vote

import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import java.time.ZonedDateTime

/**
 * @author Gin
 * @since 2026/5/28 22:55
 * @property title 投票标题
 * @property maxSelect 最大选择数量
 * @property expireAt 过期时间(北京时间)
 * @property options 投票选项列表
 */
class VoteAdd {
    var title = ""
    var maxSelect: Int = 1

    @JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN, timezone = "GMT+8")
    var expireAt: ZonedDateTime = ZonedDateTime.now()
    var options: List<String> = listOf()
}
