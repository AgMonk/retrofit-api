package kot.gin.retrofit.parameter.topic

/**
 * 管理员设置主题是否为 AI 生成内容
 * @property topicId 主题ID
 * @property ai 是否 AI 内容
 */
data class TopicAiForm(
    val topicId: Int,
    val ai: Boolean,
)