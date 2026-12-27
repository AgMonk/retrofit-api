package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue

/**
 * 创作声明 0=未经授权禁止转载， 1=允许规范转载
 * @author hjg71
 * @since 2026/4/15 16:41
 */
enum class TopicDeclare(@JsonValue val value: Int, val description: String) {
    FORBIDDEN(0, "未经授权禁止转载"),
    ALLOW(1, "允许规范转载")
}