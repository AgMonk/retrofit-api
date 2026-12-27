package kot.gin.retrofit.parameter.user

/**
 * 封禁/禁言用户（管理员）
 * @property uid 目标用户ID
 * @property days 封禁/禁言天数
 * @property lockType 操作类型：1 封禁，2 禁言
 */
data class LockUserForm(
    val uid: Int,
    val days: Int = 0,
    val lockType: Int = 1,
)