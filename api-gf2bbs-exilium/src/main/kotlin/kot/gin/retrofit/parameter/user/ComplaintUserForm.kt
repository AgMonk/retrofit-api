package kot.gin.retrofit.parameter.user

import kot.gin.retrofit.enums.ComplaintUserReason

/**
 * 举报用户
 * @property userId 被举报用户ID
 * @property reason 举报理由，提交时为枚举数值
 * @author hjg71
 * @since 2026/4/15 16:20
 */
data class ComplaintUserForm(
    val userId: Int,
    val reason: ComplaintUserReason,
)
