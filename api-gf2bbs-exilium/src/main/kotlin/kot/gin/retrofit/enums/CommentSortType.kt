package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * @author hjg71
 * @since 2026/4/13 09:19
 */
enum class CommentSortType(@JsonValue val value: Int, val description: String) : PValue {
    DEFAULT(0, "默认"),
    ASC(1, "时间升序"),
    DESC(2, "时间降序"),
    ;

    override fun parameterValue() = this.value.toString()
}