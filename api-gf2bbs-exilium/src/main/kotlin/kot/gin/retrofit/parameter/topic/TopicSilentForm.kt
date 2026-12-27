package kot.gin.retrofit.parameter.topic

/**
 * 管理员设置主题显示状态
 * @property topicId 主题ID
 * @property status 显示状态（来自主题详情 show_type）
 */
data class TopicSilentForm(
    val topicId: Int,
    val status: Int,
)