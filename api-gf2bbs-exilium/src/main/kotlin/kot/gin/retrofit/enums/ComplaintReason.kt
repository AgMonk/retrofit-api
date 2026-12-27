package kot.gin.retrofit.enums

import com.fasterxml.jackson.annotation.JsonValue

/**
 * @author hjg71
 * @since 2026/4/13 15:50
 */
enum class ComplaintReason(@JsonValue val value: Int, val description: String) {
    JUNK_AD(1, "广告垃圾"),
    PORN(2, "淫秽色情"),
    POLITICS(3, "政治敏感"),
    PERSONAL_ATTACK(4, "人身攻击"),
}