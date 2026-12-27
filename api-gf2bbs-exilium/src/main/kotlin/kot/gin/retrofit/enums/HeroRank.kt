package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * 角色品质
 * @author Gin
 * @since 2026/4/12 02:08
 */
enum class HeroRank(@JsonValue val value: Int, val description: String) : PValue {
    ALL(0, "全部"),
    NORMAL(4, "标准"),
    ELITE(5, "精英"), ;

    override fun parameterValue() = value.toString()
}