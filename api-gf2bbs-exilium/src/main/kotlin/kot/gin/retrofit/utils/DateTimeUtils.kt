package kot.gin.retrofit.utils

import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

/**
 * @author Gin
 * @since 2026/4/11 03:17
 */
class DateTimeUtils {
    companion object{
        const val DEFAULT_DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss"
        const val CHINESE_DATE_TIME_PATTERN = "yyyy年MM月dd日 HH:mm"
        const val DEFAULT_TIME_ZONE = "GMT+8"
        val DEFAULT_DATE_TIME_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern(DEFAULT_DATE_TIME_PATTERN)
        val CHINESE_DATE_TIME_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern(CHINESE_DATE_TIME_PATTERN)
    }
}

// 秒时间戳转ZonedDateTime
fun Long.secToZdt(): ZonedDateTime = ZonedDateTime.ofInstant(Instant.ofEpochSecond(this), ZoneId.systemDefault())
// 字符串时间戳转ZonedDateTime
fun String.dateTimeToZdt(
    formatter: DateTimeFormatter = DateTimeUtils.DEFAULT_DATE_TIME_FORMATTER,
    zoneId: ZoneId = ZoneId.of("Asia/Shanghai")
): ZonedDateTime? {
    if (this.isEmpty()) return null
    return LocalDateTime.parse(this, formatter).atZone(zoneId).withZoneSameInstant(ZoneId.systemDefault())
}