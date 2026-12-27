package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 角色职业
 * @author Gin
 * @since 2026/4/12 02:00
 */
enum class HeroDuty(@JsonValue val value: Int, val description: String) : PValue {
    ALL(0, "全部"),
    BULWARK(1, "防卫"),
    VANGUARD(2, "尖兵"),
    SUPPORT(3, "支援"),
    SENTINEL(4, "火力"), ;

    override fun parameterValue() = value.toString()
}