package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * @author hjg71
 * @since 2026/4/13 09:19
 */
enum class StrategyModuleType(@JsonValue val value: Int, val description: String) : PValue {
    UNKNOWN(0, "未知"),
    /**
     * content字段为主题链接
     */
    SINGLE(1, "单主题"),

    /**
     * postList字段为主题列表，或可使用 [kot.gin.retrofit.api.StrategyApi.strategyCollection] 查询id字段获得主题列表
     */
    LIST(2, "主题列表"),
    ;

    override fun parameterValue() = this.value.toString()
}