package kot.gin.retrofit.parameter.complaint

import kot.gin.retrofit.enums.ComplaintReason

/**
 * 举报表单
 * @param topicId 主题id
 * @param reason 投诉理由
 * @param commentId 评论id, 举报主题时置0
 * @author hjg71
 * @since 2026/4/13 15:49
 */
data class ComplaintForm(
    val topicId: Int,
    val reason: ComplaintReason,
    val commentId: Int = 0,
)