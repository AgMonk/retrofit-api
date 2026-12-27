package kot.gin.retrofit.iwara.exception

import kot.gin.retrofit.iwara.enums.TokenType

/**
 * @author BX-Gin
 * @since 2025/2/17 17:33
 */
@Suppress("MemberVisibilityCanBePrivate")
class TokenExpiredException(val type: TokenType) : Exception("$type is expired")