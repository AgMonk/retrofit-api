package kot.gin.retrofit.pixiv.parameter

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 搜索模式
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/11/16 14:12
 */
enum class SearchMode : PValue {
    /**
     * 所有
     */
    ALL,

    /**
     * 全年龄
     */
    SAFE,

    /**
     * R-18
     */
    R18,
    ;

    override fun parameterValue() = name.lowercase()
}
