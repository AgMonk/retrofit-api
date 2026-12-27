package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue

/**
 * @author hjg71
 * @since 2026/4/15 16:20
 */
enum class ComplaintUserReason(@JsonValue val value: Int, val description: String) {
    NICKNAME(1, "昵称违规"),
    SIGNATURE(2, "签名违规"),
}