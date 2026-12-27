package kot.gin.retrofit.exhentai.exception

import java.time.ZonedDateTime

/**
 * IP封禁异常
 * @author BX-Gin
 * @since 2025/2/14 09:32
 * @property expires 封禁过期时间
 */
@Suppress("MemberVisibilityCanBePrivate")
class IpBannedException(message: String) : Exception(message) {
    var expires: ZonedDateTime? = null

    init {
        message.split("The ban expires in ").getOrNull(1)?.also { text ->
            var zdt = ZonedDateTime.now()
            text.split(" and ").forEach {
                when {
                    it.contains("hour") -> zdt = zdt.plusHours(it.split(" ")[0].toLong())
                    it.contains("minute") -> zdt = zdt.plusMinutes(it.split(" ")[0].toLong())
                    it.contains("second") -> zdt = zdt.plusSeconds(it.split(" ")[0].toLong())
                }
            }
            expires = zdt
        }
    }

    companion object
}