package kot.gin.retrofit.pixiv.parameter

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 完整作品类型
 * @author BX-Gin
 * @since 2024/2/29 14:37
 */
enum class FullWorkType : PValue {
    /**
     * 绘画
     */
    ILLUSTS,

    /**
     * 小说
     */
    NOVELS,

    /**
     * 漫画
     */
    MANGA,

    ;

    override fun parameterValue() = name.lowercase()
}