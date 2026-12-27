package kot.gin.retrofit.pixiv.parameter

import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 搜索时的排序规则
 * @author : ginstone
 * @version : v1.0.0
 * @since : 2022/11/16 14:47
 */
enum class SearchOrder(private val value: String) : PValue {
    /**
     * 从新到旧
     */
    DESC("date_d"),

    /**
     * 从旧到新
     */
    ASC("date"),
    ;

    override fun parameterValue() = value
}
