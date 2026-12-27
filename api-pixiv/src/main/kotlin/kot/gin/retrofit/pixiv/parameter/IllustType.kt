package kot.gin.retrofit.pixiv.parameter

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 绘画类型
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2023/3/28 17:32
 */
enum class IllustType : PValue {
    /**
     * 插画
     */
    ILLUST,

    /**
     * 漫画
     */
    MANGA,

    /**
     * 动图
     */
    UGOIRA,

    /**
     * 插画和动图
     */
    ILLUST_AND_UGOIRA;

    override fun parameterValue() = name.lowercase()

    @JsonValue
    fun jsonValue() = ordinal
}
