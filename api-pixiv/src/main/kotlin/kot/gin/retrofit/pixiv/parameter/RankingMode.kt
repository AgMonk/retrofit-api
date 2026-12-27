package kot.gin.retrofit.pixiv.parameter

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 排行榜模式
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/11/17 16:31
 */
@Suppress("unused")
enum class RankingMode : PValue {
    /**
     * 每日
     */
    DAILY,

    /**
     * 每日（AI）
     */
    DAILY_AI,

    /**
     * 每周
     */
    WEEKLY,

    /**
     * 每月
     */
    MONTHLY,

    /**
     * 新人
     */
    ROOKIE,

    /**
     * 原创
     */
    ORIGINAL,

    /**
     * 男性向
     */
    MALE,

    /**
     * 女性向
     */
    FEMALE,

    /**
     * 每日 R18
     */
    DAILY_R18,

    /**
     * 每日 R18（AI）
     */
    DAILY_R18_AI,

    /**
     * 每周 R18
     */
    WEEKLY_R18,

    /**
     * 男性向 R18
     */
    MALE_R18,

    /**
     * 女性向 R18
     */
    FEMALE_R18,

    ;

    override fun parameterValue() = name.lowercase()

    @JsonValue
    fun jsonValue() = name.lowercase()
}
