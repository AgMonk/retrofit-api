package kot.gin.retrofit.pixiv.response.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 限制级别
 * @author BX-Gin
 * @since 2025/2/5 17:29
 */
enum class XRestrict : PValue {
    /**
     * 全年龄
     */
    SAFE,

    /**
     * R18
     */
    R_18,

    /**
     * 猎奇向
     */
    R_18G,
    ;

    override fun parameterValue() = this.ordinal.toString()

    @JsonValue
    fun jsonValue() = this.ordinal
}