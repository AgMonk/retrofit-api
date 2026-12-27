package kot.gin.retrofit.parameter.topic

/**
 * 管理员重置主题关联的话题
 * @property topicId 主题ID
 * @property themeId 保留的话题ID列表，传空列表表示清空
 */
data class TopicResetThemeForm(
    val topicId: Int,
    val themeId: List<Int>,
)