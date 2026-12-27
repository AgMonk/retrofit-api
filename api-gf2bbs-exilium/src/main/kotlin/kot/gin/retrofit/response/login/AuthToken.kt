package kot.gin.retrofit.response.login

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import kot.gin.retrofit.common.jackson.utils.JacksonUtils
import kot.gin.retrofit.utils.DateTimeUtils.Companion.DEFAULT_DATE_TIME_PATTERN
import kot.gin.retrofit.utils.secToZdt
import java.time.ZonedDateTime
import java.util.*

/**
 * 令牌
 * @property id 用户ID
 * @property expire 有效时长(秒)
 * @property exp 有效期截止，UNIX秒时间戳
 * @author hjg71
 * @since 2026/4/15 09:18
 */
class AuthToken {
    @set:JsonAlias("Id")
    var id: Int = 0

    @set:JsonAlias("ChannelId")
    var channelId: Int = 0

    @set:JsonAlias("ThirdPlatform")
    var thirdPlatform: String = ""

    @set:JsonAlias("OpenId")
    var openId: String = ""

    @set:JsonAlias("Expire")
    var expire: Int = 0

    @set:JsonAlias("PhoneNumber")
    var phoneNumber: String = ""

    @set:JsonAlias("IsGuest")
    var isGuest: Boolean = false
    var exp: Long = 0

    @get:JsonFormat(pattern = DEFAULT_DATE_TIME_PATTERN)
    val expireDateTime get() = exp.secToZdt()

    val isExpired: Boolean
        get() = expireDateTime.isBefore(ZonedDateTime.now())

    companion object {
        fun fromToken(token: String): AuthToken? {
            val part = token.split('.')
            if (part.size > 1) {
                val payloadByte = Base64.getUrlDecoder().decode(part[1])
                val payload = String(payloadByte)
                return JacksonUtils.defaultMapper().readValue(payload, AuthToken::class.java)
            }
            return null
        }
    }

    // 响应范例
    // {"Id":10545,"ChannelId":5,"ThirdPlatform":"h5","OpenId":"1229","Expire":259200,"PhoneNumber":"1229","IsGuest":false,"exp":1776302148}
}