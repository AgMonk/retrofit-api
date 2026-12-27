package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * @author Gin
 * @since 2026/5/28 22:22
 */
enum class ShowType (@JsonValue val value: Int, val description: String) : PValue {
    NORMAL(0, "正常"),
    DOWN(1, "无法顶贴"),
    AUTHOR_ONLY(2, "仅作者可见"),
    ;

    override fun parameterValue() = this.value.toString()
}