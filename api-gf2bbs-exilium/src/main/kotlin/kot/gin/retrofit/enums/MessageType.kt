package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * @author Gin
 * @since 2026/4/11 02:58
 */
enum class MessageType(@JsonValue val value: Int, val description: String) : PValue {
    COMMENT(1, "回复"),
    LIKE(2, "获赞"),
    FOLLOW(3, "关注"),
    NOTICE(4, "通知"), ;

    override fun parameterValue() = this.value.toString()
}