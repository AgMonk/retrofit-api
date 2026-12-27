package kot.gin.retrofit.iwara.response

import com.auth0.jwt.JWT
import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonIgnore
import kot.gin.retrofit.iwara.enums.TokenType
import java.time.ZoneId
import java.time.ZonedDateTime

/**
 * Iwara令牌
 * @author BX-Gin
 * @since 2025/2/17 15:56
 * @property token JWT令牌
 * @property jwt 解码出的令牌信息
 * @property issuedAt 令牌获取时间
 * @property expiresAt 令牌过期时间
 * @property type 令牌类型
 * @property isExpired 令牌是否已过期
 * @constructor
 */
@Suppress("HasPlatformType", "MemberVisibilityCanBePrivate")
class IwaraToken() {
    @set: JsonAlias("accessToken")
    var token = ""

    @get:JsonIgnore
    val jwt
        get() = JWT.decode(this.token)

    @get: JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    val issuedAt
        get() = ZonedDateTime.ofInstant(jwt.issuedAtAsInstant, ZoneId.systemDefault())

    @get: JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    val expiresAt
        get() = ZonedDateTime.ofInstant(jwt.expiresAtAsInstant, ZoneId.systemDefault())

    val type
        get() = jwt.getClaim("type").asString().let { TokenType.find(it) }

    val isExpired
        get() = expiresAt.isBefore(ZonedDateTime.now())

    constructor(token: String) : this() {
        this.token = token
    }

    override fun toString(): String = token
}