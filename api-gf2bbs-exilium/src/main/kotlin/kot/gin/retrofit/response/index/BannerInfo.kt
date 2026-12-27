package kot.gin.retrofit.response.index

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.secToZdt

/**
 * 首页Banner信息
 * @property id bannerID
 * @property imgAddr banner图片地址
 * @property jumpType banner跳转类型
 * @property jumpAddr banner跳转地址
 * @property startTime banner开始时间
 * @property endTime banner结束时间
 * @property sort banner排序
 * @author hjg71
 * @since 2026/4/10 14:13
 */

class BannerInfo {
    var id: Int = 0
    var imgAddr: String = ""
    var jumpType: JumpType = JumpType.INNER_LINK
    var jumpAddr: String = ""
    var startTime: Long = 0
    var endTime: Long = 0
    var sort: Int = 0

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val startDateTime get() = startTime.secToZdt()

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val endDateTime get() = endTime.secToZdt()


    class P {
        var bannerList: List<BannerInfo> = listOf()
    }

    enum class JumpType(@JsonValue val value: Int, val description: String) {
        NONE(0, "无跳转"),
        OUT_LINK(1, "站外链接"),
        INNER_LINK(2, "站内链接"),
    }
}

// 响应范例
/*{
    "id": 0,
    "img_addr": "https://community-cdn.exiliumgf.com/prod/image/1771906127695.png",
    "jump_type": 2,
    "jump_addr": "https://gf2-bbs.exiliumgf.com/threadInfo?id=116931&hash_flag=5",
    "start_time": "1771906148",
    "end_time": "1772985600",
    "sort": 57
}*/