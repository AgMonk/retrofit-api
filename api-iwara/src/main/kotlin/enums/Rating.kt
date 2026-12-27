package kot.gin.retrofit.iwara.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 内容分级
 * @author BX-Gin
 * @since 2025/2/18 14:43
 */
enum class Rating : PValue {
    /**
     * R-18
     */
    ECCHI,

    /**
     * 全年龄
     */
    GENERAL,

    /**
     * 所有
     */
    ALL,

    ;

    @JsonValue
    fun jsonValue() = name.lowercase()
    override fun parameterValue() = jsonValue()

}