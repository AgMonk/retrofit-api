package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue

/**
 * 用户反馈的问题类型
 * @author hjg71
 * @since 2026/12/1 15:00
 */
enum class FeedbackType(@JsonValue val value: Int, val description: String) {
    FUNCTION_EXCEPTION(1, "功能异常"),
    COMMUNITY_EXPERIENCE(2, "社区体验"),
    ACCOUNT_PROBLEM(3, "账号问题"),
    OTHER(4, "其他"),
}
