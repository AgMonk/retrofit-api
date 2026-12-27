package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue
import kot.gin.retrofit.common.retrofit.converter.PValue

/**
 *
 * @author hjg71
 * @since 2026/4/13 09:24
 */
enum class TopicQueryType(@JsonValue val value: Int, val description: String) : PValue {
    DEFAULT(1, "默认"),
    USER_FAVOR(2, "用户收藏"),
    FOLLOWED_USER(3, "关注用户"),
    USER_TOPIC(4, "用户主题"),
    THEME(5, "话题主题"),

    ;

    override fun parameterValue() = this.value.toString()

}