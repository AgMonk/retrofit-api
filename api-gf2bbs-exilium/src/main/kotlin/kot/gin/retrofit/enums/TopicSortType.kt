package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 * @author hjg71
 * @since 2026/4/13 09:19
 */
enum class TopicSortType(@JsonValue val value: Int, val description: String) : PValue {
    DEFAULT(1, "最新回复"),
    CREATED_DESC(2, "最新发布"),
    HOT(3, "热度"),
    ;

    override fun parameterValue() = this.value.toString()
}