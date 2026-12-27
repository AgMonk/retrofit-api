package kot.gin.retrofit.response.draft

import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.utils.DateTimeUtils.Companion.CHINESE_DATE_TIME_FORMATTER
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.dateTimeToZdt

/**
 * @author hjg71
 * @since 2026/4/15 16:27
 */
class DraftInfo {
    var id: Int = 0
    var title: String = ""
    var editTime: String = ""

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val editTimeZdt get() = editTime.dateTimeToZdt(CHINESE_DATE_TIME_FORMATTER)

    class P {
        var list: List<DraftInfo> = listOf()
    }
    // 响应范例
    // {
    //                "edit_time": "2026年04月13日 16:22",
    //                "id": 11156,
    //                "title": "搬运"
    //            }
}