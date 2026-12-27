package kot.gin.retrofit.iwara.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 排序方式
 * @author BX-Gin
 * @since 2025/2/18 14:43
 */
enum class Sort : PValue {
    /**
     * 最新
     */
    DATE,

    /**
     * 流行
     */
    TRENDING,

    /**
     * 人气
     */
    POPULARITY,

    /**
     * 观看数
     */
    VIEWS,

    /**
     * 赞数
     */
    LIKES,
    ;

    @JsonValue
    fun jsonValue() = name.lowercase()
    override fun parameterValue() = jsonValue()

}