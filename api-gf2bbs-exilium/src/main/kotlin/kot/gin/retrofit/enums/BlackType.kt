package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * @author Gin
 * @since 2026/5/28 22:22
 */
enum class BlackType (@JsonValue val value: Int, val description: String) : PValue {
    FALSE(0, "取消拉黑"),
    TRUE(1, "拉黑"),
    ;

    override fun parameterValue() = this.value.toString()
}