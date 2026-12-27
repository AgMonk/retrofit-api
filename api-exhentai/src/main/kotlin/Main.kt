package kot.gin.retrofit.exhentai

import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

/**
 * @author BX-Gin
 * @since 2025/2/12 14:45
 */
fun main() {
    println("Hello World!")
    IntRange(0, 9).forEach {
        println(it)
    }
}

fun String.parseExDate(
    formatter: DateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME,
    zoneId: ZoneId = ZoneId.of("GMT"),
): ZonedDateTime? =
    LocalDateTime.parse(this.trim().replace(" ", "T"), formatter).atZone(zoneId)