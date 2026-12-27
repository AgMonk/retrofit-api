package kot.gin.retrofit.parameter.topic

/**
 * 主题点赞用户列表查询表单
 * @param topicId 主题id
 * @param pageNum 页码
 * @param pageSize 页大小, 前端默认 15
 * @author hjg71
 * @since 2026/12/1 13:05
 */
data class TopicLikesForm(
    val topicId: Int,
    val pageNum: Int = 1,
    val pageSize: Int = 15,
)
