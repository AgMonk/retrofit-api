package kot.gin.retrofit.pixiv.response.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 是否公开
 * @author bx002
 * @since 2024/2/19 14:32
 */
enum class Restrict : PValue {
    /**
     * 公开的
     */
    PUBLIC,

    /**
     * 私有的
     */
    PRIVATE,
    ;

    override fun parameterValue() = this.ordinal.toString()

    @JsonValue
    fun jsonValue() = this.ordinal
}