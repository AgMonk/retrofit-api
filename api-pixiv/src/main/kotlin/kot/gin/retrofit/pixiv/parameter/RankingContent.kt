package kot.gin.retrofit.pixiv.parameter

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 排行榜正文类型
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/10/18 10:01
 */
@Suppress("unused")
enum class RankingContent : PValue {
    /**
     * 插画
     */
    ILLUST,

    /**
     * 动图
     */
    UGOIRA,

    /**
     * 漫画
     */
    MANGA,

    ;

    override fun parameterValue() = name.lowercase()

    @JsonValue
    fun jsonValue() = name.lowercase()
}
